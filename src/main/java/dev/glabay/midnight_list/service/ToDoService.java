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
    private final UserService userService;

    public Collection<ToDoItemDto> findAllByDiscordId(Long discordId) {
        var user = userService.findByDiscordId(discordId);
        return toDoItemRepository.findAllByUser_DiscordIdOrderByCreatedDateDesc(discordId)
            .stream()
            .map(this::convertToDto)
            .toList();
    }

    public Collection<ToDoItemDto> getAllToDoItems() {
        var user = userService.requireCurrentUser();
        return toDoItemRepository.findAllByUser_IdOrderByCreatedDateDesc(user.getId())
            .stream()
            .map(this::convertToDto)
            .toList();
    }

    public ToDoItemDto getToDoItemById(Long id) {
        var user = userService.requireCurrentUser();
        var optionalItem = toDoItemRepository.findByIdAndUser_Id(id, user.getId());
        return optionalItem
            .map(this::convertToDto)
            .orElseThrow();
    }

    public void deleteToDoItem(Long id) {
        var user = userService.requireCurrentUser();
        var optionalItem = toDoItemRepository.findByIdAndUser_Id(id, user.getId());
        optionalItem.ifPresent(toDoItemRepository::delete);
    }

    public ToDoItemDto createToDoItem(String description) {
        var user = userService.requireCurrentUser();
        var item = new ToDoItem();
            item.setDescription(description);
            item.setCompleted(false);
            item.setCreatedDate(LocalDateTime.now());
            item.setCompletedDate(null);
            item.setLastModifiedDate(LocalDateTime.now());
            item.setUser(user);
        var cached = toDoItemRepository.save(item);
        return convertToDto(cached);
    }

    public boolean updateToDoDescription(Long id, String description) {
        var user = userService.requireCurrentUser();
        var optionalItem = toDoItemRepository.findByIdAndUser_Id(id, user.getId());
        if (optionalItem.isPresent()) {
            var item = optionalItem.get();
                item.setDescription(description);
                item.setLastModifiedDate(LocalDateTime.now());
            toDoItemRepository.save(item);
            return true;
        }
        return false;
    }

    public boolean toggleCompletion(Long id, boolean bool) {
        var user = userService.requireCurrentUser();
        var optionalItem = toDoItemRepository.findByIdAndUser_Id(id, user.getId());
        if (optionalItem.isPresent()) {
            var item = optionalItem.get();
            item.setCompleted(bool);
            item.setCompletedDate(LocalDateTime.now());
            item.setLastModifiedDate(LocalDateTime.now());
            toDoItemRepository.save(item);
            return true;
        }
        return false;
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
