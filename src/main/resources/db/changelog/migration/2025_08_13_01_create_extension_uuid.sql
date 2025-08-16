--liquibase formatted sql

--changeset kdin:2025_08_13_01_create_extension_uuid.sql
CREATE EXTENSION IF NOT EXISTS "uuid-ossp"