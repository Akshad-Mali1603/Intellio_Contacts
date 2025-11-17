package com.IntellioContacts.Intellio_Contacts.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PageController {

    @RequestMapping("/home")
    public String home(Model model) {
        System.out.println("Home Page Requested");
        model.addAttribute("title", "Welcome Intellio Contacts");
        model.addAttribute("message", "Welcome to Intellio Contacts!");
        return "home";
    }

}
