package com.example.taskmanager.service;

import com.example.taskmanager.dto.CreateTaskRequest;
import com.example.taskmanager.dto.UpdateStatusRequest;
import com.example.taskmanager.dto.UpdateTaskRequest;
import com.example.taskmanager.entity.Task;
import com.example.taskmanager.exception.TaskNotFoundException;
import com.example.taskmanager.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void create_shouldCopyFieldsAndSave() {
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> {
            Task task = invocation.getArgument(0);
            task.setId(1L);
            return task;
        });

        Task result = taskService.create(new CreateTaskRequest("Title", "Description", "IN_PROGRESS"));

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getTitle()).isEqualTo("Title");
        assertThat(result.getDescription()).isEqualTo("Description");
        assertThat(result.getStatus()).isEqualTo("IN_PROGRESS");
        verify(taskRepository).save(any(Task.class));
    }

    @Test
    void create_withoutStatus_shouldKeepNullUntilPersistCallback() {
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Task result = taskService.create(new CreateTaskRequest("Title", null, null));

        assertThat(result.getStatus()).isNull();
    }

    @Test
    void findAll_shouldReturnTasks() {
        Task task = task();
        when(taskRepository.findAll()).thenReturn(List.of(task));

        assertThat(taskService.findAll()).containsExactly(task);
    }

    @Test
    void findById_shouldReturnTask() {
        Task task = task();
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        assertThat(taskService.findById(1L)).isSameAs(task);
    }

    @Test
    void findById_missing_shouldThrow() {
        when(taskRepository.findById(42L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> taskService.findById(42L))
                .isInstanceOf(TaskNotFoundException.class)
                .hasMessageContaining("42");
    }

    @Test
    void update_shouldOverwriteAllFields() {
        Task task = task();
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(taskRepository.save(task)).thenReturn(task);

        Task result = taskService.update(1L, new UpdateTaskRequest("New title", "New description", "DONE"));

        assertThat(result.getTitle()).isEqualTo("New title");
        assertThat(result.getDescription()).isEqualTo("New description");
        assertThat(result.getStatus()).isEqualTo("DONE");
        verify(taskRepository).save(task);
    }

    @Test
    void update_missing_shouldThrow() {
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> taskService.update(99L, new UpdateTaskRequest("Title", null, "TODO")))
                .isInstanceOf(TaskNotFoundException.class);
    }

    @Test
    void updateStatus_shouldChangeStatus() {
        Task task = task();
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(taskRepository.save(task)).thenReturn(task);

        Task result = taskService.updateStatus(1L, new UpdateStatusRequest("DONE"));

        assertThat(result.getStatus()).isEqualTo("DONE");
    }

    @Test
    void delete_shouldDeleteFoundTask() {
        Task task = task();
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        taskService.delete(1L);

        verify(taskRepository).delete(task);
        verify(taskRepository, never()).deleteById(any());
    }

    @Test
    void delete_missing_shouldThrow() {
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> taskService.delete(99L))
                .isInstanceOf(TaskNotFoundException.class);
    }

    private Task task() {
        Task task = new Task();
        task.setId(1L);
        task.setTitle("Title");
        task.setDescription("Description");
        task.setStatus("TODO");
        return task;
    }
}
