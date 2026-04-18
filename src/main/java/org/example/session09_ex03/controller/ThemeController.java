package org.example.session09_ex03.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ThemeController {


    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme,
                              HttpServletResponse response) {

        String validTheme = "dark".equalsIgnoreCase(theme) ? "dark" : "light";

        Cookie cookie = new Cookie("theme", validTheme);
        cookie.setMaxAge(30 * 24 * 60 * 60);
        cookie.setHttpOnly(true);
        cookie.setPath("/");

        response.addCookie(cookie);

        return "redirect:/";
    }

    @GetMapping("/")
    public String homePage(
            @CookieValue(
                    name = "theme",
                    required = false,
                    defaultValue = "light"
            ) String theme,
            Model model) {

        model.addAttribute("currentTheme", theme);

        return "home-page";
    }
}
