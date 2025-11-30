package dev.glabay.midnight_list.service;

import dev.glabay.midnight_list.dto.ToDoItemDto;
import dev.glabay.midnight_list.model.ToDoItem;
import dev.glabay.midnight_list.repo.ToDoItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collection;

/**
 * @author Glabay | Glabay-Studios
 * @project midnight_list
 * @social Discord: Glabay
 * @since 2025-11-30
 */
@Service
@RequiredArgsConstructor
public class ToDoService {
    private final ToDoItemRepository toDoItemRepository;

    public Collection<ToDoItemDto> getAllToDoItems() {
        return toDoItemRepository.findAll()
            .stream()
            .map(this::convertToDto)
            .toList();
    }

    public ToDoItemDto getToDoItemById(Long id) {
        var optionalItem = toDoItemRepository.findById(id);
        return optionalItem
            .map(this::convertToDto)
            .orElseThrow();
    }

    public void deleteToDoItem(Long id) {
        toDoItemRepository.deleteById(id);
    }

    public ToDoItemDto createToDoItem(String description) {
        var item = new ToDoItem();
            item.setDescription(description);
            item.setCompleted(false);
            item.setCreatedDate(LocalDateTime.now());
            item.setCompletedDate(null);
            item.setLastModifiedDate(LocalDateTime.now());
        var cached = toDoItemRepository.save(item);
        return convertToDto(cached);
    }

    public void updateToDoDescription(Long id, String description) {
        var optionalItem = toDoItemRepository.findById(id);
        if (optionalItem.isPresent()) {
            var item = optionalItem.get();
                item.setDescription(description);
                item.setLastModifiedDate(LocalDateTime.now());
            toDoItemRepository.save(item);
        }
    }

    public void markToDoItemAsCompleted(Long id) {
        var optionalItem = toDoItemRepository.findById(id);
        if (optionalItem.isPresent()) {
            var item = optionalItem.get();
                item.setCompleted(true);
                item.setCompletedDate(LocalDateTime.now());
                item.setLastModifiedDate(LocalDateTime.now());
            toDoItemRepository.save(item);
        }
    }

    private ToDoItemDto convertToDto(ToDoItem item) {
        return new ToDoItemDto(
            item.getId(),
            item.getDescription(),
            item.isCompleted(),
            item.getCreatedDate(),
            item.getCompletedDate(),
            item.getLastModifiedDate()
        );
    }
}
