package dev.glabay.midnight_list.controller;

import dev.glabay.midnight_list.service.ToDoService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;

/**
 * @author Glabay | Glabay-Studios
 * @project midnight_list
 * @social Discord: Glabay
 * @since 2025-11-30
 */
@Controller
@RequiredArgsConstructor
public class ToDoController {
    private final ToDoService toDoService;

    @GetMapping("/my-lists")
    public String getAllToDoItems(HttpServletRequest request, Model model, Authentication authentication) {
        var remoteUser = request.getRemoteUser();
        IO.println(remoteUser);
        if (authentication != null && authentication.isAuthenticated() && !(authentication instanceof AnonymousAuthenticationToken)) {
            var items = toDoService.getAllToDoItems();
            model.addAttribute("toDoTasks", items);
        } else {
            model.addAttribute("toDoTasks", java.util.List.of());
        }
        return "todo-list";
    }
}
