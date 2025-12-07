package dev.glabay.midnight_list.repo;

import dev.glabay.midnight_list.model.ToDoItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.Optional;

public interface ToDoItemRepository extends JpaRepository<ToDoItem, Long> {
    Collection<ToDoItem> findAllByUser_IdOrderByCreatedDateDesc(Long userId);
    Collection<ToDoItem> findAllByUser_DiscordIdOrderByCreatedDateDesc(Long discordId);
    Optional<ToDoItem> findByIdAndUser_Id(Long id, Long userId);
}