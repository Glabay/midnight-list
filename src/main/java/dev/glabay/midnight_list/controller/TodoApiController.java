package dev.glabay.midnight_list.controller;

import dev.glabay.midnight_list.dto.ToDoItemDto;
import dev.glabay.midnight_list.dto.TodoDescription;
import dev.glabay.midnight_list.service.ToDoService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

/**
 * @author Glabay | Glabay-Studios
 * @project midnight_list
 * @social Discord: Glabay
 * @since 2025-12-06
 */
@NullMarked
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/todos")
public class TodoApiController {
    private final ToDoService toDoService;

    @GetMapping()
    public ResponseEntity<Collection<ToDoItemDto>> getAllToDoItemsForUser(@RequestParam("discordId") Long discordId) {
        var userTodos = toDoService.findAllByDiscordId(discordId);
        return ResponseEntity.ok(userTodos);
    }

    @PostMapping()
    public ResponseEntity<ToDoItemDto> createToDoItem(@RequestBody TodoDescription description) {
        var dto = toDoService.createToDoItem(description.description());
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<ToDoItemDto> updateTodoDescription(@PathVariable("taskId") Long taskId,
                                                             @RequestBody TodoDescription description) {
        if (toDoService.updateToDoDescription(taskId, description.description()))
            return ResponseEntity.ok().build();
        else
            return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{taskId}/toggle")
    public ResponseEntity<ToDoItemDto> toggleTaskCompletion(@PathVariable("taskId") Long id,
                                                            @RequestParam("completed") Boolean completed) {
        if (toDoService.toggleCompletion(id, completed))
            return ResponseEntity.ok().build();
        else
            return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable("taskId") Long id) {
        toDoService.deleteToDoItem(id);
        return ResponseEntity.ok().build();
    }
}
