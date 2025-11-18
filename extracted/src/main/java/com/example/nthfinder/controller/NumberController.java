package com.example.nthfinder.controller;

import com.example.nthfinder.service.NumberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/numbers")
public class NumberController {

    @Autowired
    private NumberService numberService;

    // POST версия для поиска
    @PostMapping("/find-nth-smallest")
    public ResponseEntity<String> findNthSmallest(
            @RequestParam String filePath,
            @RequestParam int n) {
        try {
            int result = numberService.findNthSmallestNumber(filePath, n);
            return ResponseEntity.ok("The " + n + "th smallest number is: " + result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // GET версия для поиска (для браузера)
    @GetMapping("/find-nth-smallest")
    public ResponseEntity<String> findNthSmallestGet(
            @RequestParam String filePath,
            @RequestParam int n) {
        try {
            int result = numberService.findNthSmallestNumber(filePath, n);
            return ResponseEntity.ok("The " + n + "th smallest number is: " + result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // POST версия для создания тестового файла
    @PostMapping("/create-test-file")
    public String createTestFile() {
        try {
            numberService.createTestFile();
            return "Тестовый файл создан в домашней директории: ~/test_numbers.xlsx";
        } catch (Exception e) {
            return "Ошибка: " + e.getMessage();
        }
    }

    // GET версия для создания тестового файла (для браузера)
    @GetMapping("/create-test-file")
    public String createTestFileGet() {
        try {
            numberService.createTestFile();
            return "Тестовый файл создан в домашней директории: ~/test_numbers.xlsx";
        } catch (Exception e) {
            return "Ошибка: " + e.getMessage();
        }
    }

    @GetMapping("/test")
    public String test() {
        return "API is working!";
    }
}