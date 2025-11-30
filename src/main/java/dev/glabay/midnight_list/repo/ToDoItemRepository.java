package dev.glabay.midnight_list.repo;

import dev.glabay.midnight_list.model.ToDoItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ToDoItemRepository extends JpaRepository<ToDoItem, Long> {}