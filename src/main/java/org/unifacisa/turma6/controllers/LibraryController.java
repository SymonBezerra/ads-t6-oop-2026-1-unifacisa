package org.unifacisa.turma6.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.unifacisa.turma6.dto.BookFormDto;
import org.unifacisa.turma6.dto.LoanFormDto;
import org.unifacisa.turma6.dto.UserFormDto;
import org.unifacisa.turma6.services.LibraryService;

@Controller
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/books";
    }

    @GetMapping("/books")
    public String books(Model model) {
        model.addAttribute("books", libraryService.findAllBooks());
        model.addAttribute("bookForm", new BookFormDto());
        return "books";
    }

    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", libraryService.findAllUsers());
        model.addAttribute("userForm", new UserFormDto());
        return "users";
    }

    @GetMapping("/loans")
    public String loans(Model model) {
        model.addAttribute("books", libraryService.findAllBooks());
        model.addAttribute("users", libraryService.findAllUsers());
        model.addAttribute("loans", libraryService.findAllLoans());
        model.addAttribute("loanForm", new LoanFormDto());
        return "loans";
    }

    @PostMapping("/books")
    public String createBook(BookFormDto bookForm, RedirectAttributes redirectAttributes) {
        if (bookForm.getName() == null || bookForm.getName().isBlank() || bookForm.getIsbn() == null) {
            redirectAttributes.addFlashAttribute("error", "Book name and ISBN are required");
            return "redirect:/books";
        }

        libraryService.createBook(bookForm.getName().trim(), bookForm.getIsbn());
        redirectAttributes.addFlashAttribute("success", "Book created successfully");
        return "redirect:/books";
    }

    @PostMapping("/users")
    public String createUser(UserFormDto userForm, RedirectAttributes redirectAttributes) {
        if (userForm.getName() == null || userForm.getName().isBlank()) {
            redirectAttributes.addFlashAttribute("error", "User name is required");
            return "redirect:/users";
        }

        libraryService.createUser(userForm.getName().trim());
        redirectAttributes.addFlashAttribute("success", "User created successfully");
        return "redirect:/users";
    }

    @PostMapping("/loans")
    public String createLoan(LoanFormDto loanForm, RedirectAttributes redirectAttributes) {
        try {
            libraryService.loanBook(loanForm.getUserId(), loanForm.getBookId());
            redirectAttributes.addFlashAttribute("success", "Loan created successfully");
        } catch (RuntimeException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/loans";
    }

    @PostMapping("/loans/{loanId}/return")
    public String returnLoan(@PathVariable Long loanId, RedirectAttributes redirectAttributes) {
        try {
            libraryService.returnBook(loanId);
            redirectAttributes.addFlashAttribute("success", "Book returned successfully");
        } catch (RuntimeException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/loans";
    }

    @PostMapping("/loans/{loanId}/checkin")
    public String checkIn(@PathVariable Long loanId, RedirectAttributes redirectAttributes) {
        try {
            libraryService.checkIn(loanId);
            redirectAttributes.addFlashAttribute("success", "Loan renewed for 30 more days");
        } catch (RuntimeException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/loans";
    }
}
