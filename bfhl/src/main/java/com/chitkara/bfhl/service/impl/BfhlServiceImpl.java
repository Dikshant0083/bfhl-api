package com.chitkara.bfhl.service.impl;

import com.chitkara.bfhl.dto.BfhlRequest;
import com.chitkara.bfhl.dto.BfhlResponse;
import com.chitkara.bfhl.service.BfhlService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BfhlServiceImpl implements BfhlService {

    private static final String FULL_NAME = "dikshant_choudhary";
    private static final String EMAIL = "dikshant1733.be23@chitkara.edu.in";
    private static final String ROLL_NUMBER = "2310991733";

    @Override
    public BfhlResponse processData(BfhlRequest request) {
        List<String> data = request.getData();
        
        List<String> evenNumbers = new ArrayList<>();
        List<String> oddNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        List<String> allAlphabets = new ArrayList<>();
        int sum = 0;

        for (String item : data) {
            if (isNumeric(item)) {
                int num = Integer.parseInt(item);
                if (num % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
                sum += num;
            } else if (isAlphabetic(item)) {
                alphabets.add(item.toUpperCase());
                allAlphabets.add(item);
            } else {
                specialCharacters.add(item);
            }
        }

        String userId = generateUserId();
        String concatString = generateConcatString(allAlphabets);

        return BfhlResponse.builder()
                .is_success(true)
                .user_id(userId)
                .email(EMAIL)
                .roll_number(ROLL_NUMBER)
                .odd_numbers(oddNumbers)
                .even_numbers(evenNumbers)
                .alphabets(alphabets)
                .special_characters(specialCharacters)
                .sum(String.valueOf(sum))
                .concat_string(concatString)
                .build();
    }

    private boolean isNumeric(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isAlphabetic(String str) {
        return str.matches("[a-zA-Z]+");
    }

    private String generateUserId() {
        String currentDate = LocalDate.now().format(DateTimeFormatter.ofPattern("ddMMyyyy"));
        return FULL_NAME + "_" + currentDate;
    }

    private String generateConcatString(List<String> alphabets) {
        StringBuilder sb = new StringBuilder();
        String allChars = alphabets.stream()
                .collect(Collectors.joining());
        
        String reversed = new StringBuilder(allChars).reverse().toString();
        
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            if (i % 2 == 0) {
                sb.append(Character.toUpperCase(c));
            } else {
                sb.append(Character.toLowerCase(c));
            }
        }
        
        return sb.toString();
    }
}
