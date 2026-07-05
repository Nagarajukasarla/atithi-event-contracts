package com.nag.avro;

import java.time.Instant;

public class UserCreatedEvent {
    String id;
    String name;
    String type;
    Instant createdAt;
}
