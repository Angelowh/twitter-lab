-- V2__create_follows.sql
CREATE TABLE
    follows (
        follower_id BIGINT NOT NULL REFERENCES users (id),
        followee_id BIGINT NOT NULL REFERENCES users (id),
        PRIMARY KEY (follower_id, followee_id)
    );

CREATE INDEX idx_follows_followee ON follows (followee_id);