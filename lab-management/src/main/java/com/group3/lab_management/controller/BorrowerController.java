package com.group3.lab_management.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


import com.group3.lab_management.model.Borrower;
import com.group3.lab_management.repository.BorrowerRepository;
import com.group3.lab_management.service.BorrowerService;
import com.group3.lab_management.exception.BusinessException;

@Controller
@RequestMapping("/borrower")
public class BorrowerController {
    
    private final BorrowerRepository borrowerRepository;
    private final BorrowerService borrowerService;
    
    public BorrowerController(BorrowerRepository borrowerRepository, BorrowerService borrowerService) {
        this.borrowerRepository = borrowerRepository;
        this.borrowerService = borrowerService;
    }
    
    @GetMapping
    public String listBorrower(Model model) {
        model.addAttribute("borrowers", borrowerRepository.findAll());
        return "borrower-list";
    }

    @PostMapping
    public String createBorrower(
            @RequestParam String nim,
            @RequestParam String nama,
            Model model) {
        try {
            Borrower borrower = new Borrower();
            borrower.setNim(nim);
            borrower.setNama(nama);
            borrowerService.save(borrower);
            return "redirect:/borrower";
        } catch (BusinessException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("borrowers", borrowerRepository.findAll());
            return "borrower-list";
        } catch (Exception e) {
            model.addAttribute("error", "Error: " + e.getMessage());
            model.addAttribute("borrowers", borrowerRepository.findAll());
            return "borrower-list";
        }
    }
}
