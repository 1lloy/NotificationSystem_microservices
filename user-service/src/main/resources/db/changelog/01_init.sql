--liquibase formatted sql

--changeset 1lloy:1
CREATE TABLE users
(
    id          BIGSERIAL PRIMARY KEY,
    email       VARCHAR(255) UNIQUE NOT NULL,
    phone       VARCHAR(20) UNIQUE NOT NULL,
    preferences JSONB     DEFAULT '{}',
    created_at  TIMESTAMP DEFAULT NOW()
);

--changeset 1lloy:2
CREATE TABLE notifications_log
(
    id         BIGSERIAL PRIMARY KEY,
    user_id    BIGINT REFERENCES users (id),
    event_type VARCHAR(50),
    sent_at    TIMESTAMP DEFAULT NOW()
);