package com.example.twitter_lab.user;

import java.time.Instant;

record User(long id, String handle, Instant createdAt) {
}
