package web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import web.model.User;
import web.service.UserService;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping(value = "/")
    public String hello() {
        return "index";
    }


    @GetMapping(value = "/users")
    public String users(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users";
    }

    @GetMapping(value = "/users/new")
    public String usersPage(Model model) {
        model.addAttribute("users", new User());
        return "showAllUsers";
    }

    @PostMapping(value = "/users")
    public String addUser(@ModelAttribute ("user") User user) {
        userService.addUser(user);
        return "redirect:/users";
    }

    @GetMapping(value = "/users/{id}/edit")
    public String userEdit(Model model, @PathVariable("id") long id) {
        model.addAttribute("users", userService.findUserById(id));
        return "editUser";
    }

    @DeleteMapping(value = "/users/{id}")
    public String deleteUser(@PathVariable("id") Long id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }

    @GetMapping(value = "/users/{id}/delete")
    public String deleteUserById(Model model, @PathVariable("id") long id) {
        model.addAttribute("user", userService.findUserById(id));
        return "deleteUser";
    }

    @PutMapping("/{id}")
    public String updateUser(@ModelAttribute("user") User user, @PathVariable Long id) {
        user.setId(id);
        userService.updateUser(user);
        return "redirect:/users";
    }






}
