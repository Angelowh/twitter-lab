-- V1__create_users.sql
CREATE TABLE
    users (
        id BIGSERIAL PRIMARY KEY,
        handle TEXT NOT NULL UNIQUE,
        created_at TIMESTAMPTZ NOT NULL DEFAULT now ()
    );