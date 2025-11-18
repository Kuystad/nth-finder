package com.example.nthfinder.service;

import com.example.nthfinder.algorithm.NthSmallestFinder;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class NumberService {

    public int findNthSmallestNumber(String filePath, int n) throws Exception {
        List<Integer> numbers;

        if (filePath.toLowerCase().endsWith(".csv")) {
            numbers = readNumbersFromCSV(filePath);
        } else if (filePath.toLowerCase().endsWith(".xlsx")) {
            numbers = readNumbersFromExcel(filePath);
        } else {
            throw new IllegalArgumentException("Unsupported file format. Use .csv or .xlsx");
        }

        if (n <= 0 || n > numbers.size()) {
            throw new IllegalArgumentException("N должно быть между 1 и " + numbers.size());
        }

        return NthSmallestFinder.findNthSmallest(numbers, n);
    }

    private List<Integer> readNumbersFromExcel(String filePath) throws Exception {
        List<Integer> numbers = new ArrayList<>();

        try (FileInputStream file = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(file)) {
            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {
                Cell cell = row.getCell(0);
                if (cell != null && cell.getCellType() == CellType.NUMERIC) {
                    numbers.add((int) cell.getNumericCellValue());
                }
            }
        }

        if(numbers.isEmpty()) {
            throw new IllegalArgumentException("Числа в файле не найдены");
        }

        return numbers;
    }

    private List<Integer> readNumbersFromCSV(String filePath) throws Exception {
        List<Integer> numbers = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    try {
                        numbers.add(Integer.parseInt(line));
                    } catch (NumberFormatException e) {
                        // Пропускаем нечисловые строки
                    }
                }
            }
        }

        if (numbers.isEmpty()) {
            throw new IllegalArgumentException("No numbers found in CSV file");
        }

        return numbers;
    }

    public void createTestFile() throws Exception {
        List<Integer> testNumbers = Arrays.asList(45, 12, 89, 3, 67, 34, 21, 56, 78, 90, 2, 47, 23, 61, 14);

//        String homeDir = System.getProperty("user.home");
//        String filePath = homeDir + "/test_numbers.csv";
//
//        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
//            for (Integer number : testNumbers) {
//                writer.println(number);
//            }
//        }

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Numbers");
        for(int i = 0; i < testNumbers.size(); i++) {
            Row row = sheet.createRow(i);
            Cell cell = row.createCell(0);
            cell.setCellValue(testNumbers.get(i));
        }

        String filePath = System.getProperty("user.home") + "/test_numbers.xlsx";

        try (FileOutputStream outputStream = new FileOutputStream(filePath)) {
            workbook.write(outputStream);
        }
        workbook.close();

        System.out.println("✅ Тестовый файл создан: " + filePath);
        System.out.println("📊 Числа: " + testNumbers);
    }
}