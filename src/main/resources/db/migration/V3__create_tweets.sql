-- V3__create_tweets.sql
CREATE TABLE
    tweets (
        id BIGSERIAL PRIMARY KEY,
        sender_id BIGINT NOT NULL REFERENCES users (id),
        text TEXT NOT NULL,
        created_at TIMESTAMPTZ NOT NULL DEFAULT now ()
    );

CREATE INDEX idx_tweets_sender_created ON tweets (sender_id, created_at DESC);