package dev.glabay.midnight_list.controller;

import dev.glabay.midnight_list.service.ToDoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Glabay | Glabay-Studios
 * @project midnight_list
 * @social Discord: Glabay
 * @since 2025-11-30
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/todos")
public class ToDoController {
    private final ToDoService toDoService;

    @GetMapping()
    public String getAllToDoItems(Model model) {
        var items = toDoService.getAllToDoItems();
        model.addAttribute("toDoTasks", items);
        return "todo-list";
    }
}
