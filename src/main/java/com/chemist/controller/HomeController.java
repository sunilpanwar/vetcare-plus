package com.chemist.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Home Controller to redirect root URL to medicines list
 */
@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "redirect:/medicines";
    }
}