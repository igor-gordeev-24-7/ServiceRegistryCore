package model.entity;

import java.time.LocalDateTime;
import java.util.UUID;

public abstract class AbstractEntity {
    protected UUID id;
    protected LocalDateTime creationDate;

    public AbstractEntity() {
        this.id = UUID.randomUUID();
        this.creationDate = LocalDateTime.now();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public abstract String getInfo();
}


