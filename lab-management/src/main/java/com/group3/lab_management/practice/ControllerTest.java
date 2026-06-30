package com.group3.lab_management.practice;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
@RequestMapping("/dashboard")
public class ControllerTest {
    
    private final RepositoryTest repositoryTest;
    
    public ControllerTest(RepositoryTest repositoryTest) {
        this.repositoryTest = repositoryTest;
    }

    @GetMapping
    public String getUser(Model model) {
        model.addAttribute("value", repositoryTest.findAll());

        return "index2";
    }
}
