package com.chitkara.bfhl.controller;

import com.chitkara.bfhl.dto.BfhlRequest;
import com.chitkara.bfhl.dto.BfhlResponse;
import com.chitkara.bfhl.service.BfhlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    @Autowired
    private BfhlService bfhlService;

    @PostMapping
    public ResponseEntity<BfhlResponse> processBfhl(@RequestBody BfhlRequest request) {
        try {
            BfhlResponse responseDto = bfhlService.processData(request);
            return ResponseEntity.ok(responseDto);
        } catch (Exception e) {
            BfhlResponse errorResponse = BfhlResponse.builder()
                    .is_success(false)
                    .user_id("")
                    .email("")
                    .roll_number("")
                    .odd_numbers(List.of())
                    .even_numbers(List.of())
                    .alphabets(List.of())
                    .special_characters(List.of())
                    .sum("0")
                    .concat_string("")
                    .build();
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @GetMapping
    public ResponseEntity<BfhlResponse> getOperationCode() {
        BfhlRequest sampleRequest = new BfhlRequest();
        sampleRequest.setData(Arrays.asList("A", "1", "b", "2", "!", "C", "3"));
        BfhlResponse response = bfhlService.processData(sampleRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/test")
    public ResponseEntity<BfhlResponse> testWithSampleData() {
        BfhlRequest sampleRequest = new BfhlRequest();
        sampleRequest.setData(Arrays.asList("A", "1", "b", "2", "!", "C", "3"));
        BfhlResponse response = bfhlService.processData(sampleRequest);
        return ResponseEntity.ok(response);
    }
}
