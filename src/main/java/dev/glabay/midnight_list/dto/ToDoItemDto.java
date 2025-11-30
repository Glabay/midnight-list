package dev.glabay.midnight_list.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

public record ToDoItemDto(
    Long id,
    String description,
    boolean completed,
    LocalDateTime createdDate,
    LocalDateTime completedDate,
    LocalDateTime lastModifiedDate
) implements Serializable {}