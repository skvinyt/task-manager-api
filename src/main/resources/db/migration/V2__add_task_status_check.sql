-- Допустимые статусы задачи на уровне БД
ALTER TABLE tasks
    ADD CONSTRAINT chk_tasks_status
    CHECK (status IN ('TODO', 'IN_PROGRESS', 'DONE'));
