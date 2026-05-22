package com.example.bai3.controller;

import com.example.bai3.service.TransactionService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class TransactionController {
    private TransactionService transactionService;

    @GetMapping("/withdraw")
    public String withdraw() {
        return transactionService.withdraw(100000, "123456");
    }

    @GetMapping("/transfer")
    public String transfer() {
        return transactionService.transfer("user2", 100000, "12345");
    }
}
