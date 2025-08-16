--liquibase formatted sql

--changeset kdin:2025_08_13_02_create_chat_memory_table
CREATE TABLE IF NOT EXISTS chat_memory (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    chat_id UUID NOT NULL,
    message JSONB NOT NULL
);
--rollback drop table chat_memory;