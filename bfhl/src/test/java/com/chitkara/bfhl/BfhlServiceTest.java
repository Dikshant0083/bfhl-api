package com.chitkara.bfhl;

import com.chitkara.bfhl.dto.BfhlRequest;
import com.chitkara.bfhl.dto.BfhlResponse;
import com.chitkara.bfhl.service.BfhlService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class BfhlServiceTest {

    @Autowired
    private BfhlService bfhlService;

    @Test
    public void testProcessRequest_ExampleA() {
        BfhlRequest request = new BfhlRequest();
        request.setData(Arrays.asList("a", "1", "334", "4", "R", "$"));

        BfhlResponse response = bfhlService.processData(request);

        assertTrue(response.is_success());
        assertEquals(Arrays.asList("1"), response.getOdd_numbers());
        assertEquals(Arrays.asList("334", "4"), response.getEven_numbers());
        assertEquals(Arrays.asList("A", "R"), response.getAlphabets());
        assertEquals(Arrays.asList("$"), response.getSpecial_characters());
        assertEquals("339", response.getSum());
        assertEquals("Ra", response.getConcat_string());
    }

    @Test
    public void testProcessRequest_ExampleB() {
        BfhlRequest request = new BfhlRequest();
        request.setData(Arrays.asList("2", "a", "y", "4", "&", "-", "*", "5", "92", "b"));

        BfhlResponse response = bfhlService.processData(request);

        assertTrue(response.is_success());
        assertEquals(Arrays.asList("5"), response.getOdd_numbers());
        assertEquals(Arrays.asList("2", "4", "92"), response.getEven_numbers());
        assertEquals(Arrays.asList("A", "Y", "B"), response.getAlphabets());
        assertEquals(Arrays.asList("&", "-", "*"), response.getSpecial_characters());
        assertEquals("103", response.getSum());
        assertEquals("ByA", response.getConcat_string());
    }

    @Test
    public void testProcessRequest_ExampleC() {
        BfhlRequest request = new BfhlRequest();
        request.setData(Arrays.asList("A", "ABCD", "DOE"));

        BfhlResponse response = bfhlService.processData(request);

        assertTrue(response.is_success());
        assertTrue(response.getOdd_numbers().isEmpty());
        assertTrue(response.getEven_numbers().isEmpty());
        assertEquals(Arrays.asList("A", "ABCD", "DOE"), response.getAlphabets());
        assertTrue(response.getSpecial_characters().isEmpty());
        assertEquals("0", response.getSum());
        assertEquals("EoDdCbAa", response.getConcat_string());
    }

    @Test
    public void testProcessRequest_EmptyData() {
        BfhlRequest request = new BfhlRequest();
        request.setData(List.of());

        BfhlResponse response = bfhlService.processData(request);

        assertTrue(response.is_success());
        assertTrue(response.getOdd_numbers().isEmpty());
        assertTrue(response.getEven_numbers().isEmpty());
        assertTrue(response.getAlphabets().isEmpty());
        assertTrue(response.getSpecial_characters().isEmpty());
        assertEquals("0", response.getSum());
        assertEquals("", response.getConcat_string());
    }

    @Test
    public void testProcessRequest_OnlyNumbers() {
        BfhlRequest request = new BfhlRequest();
        request.setData(Arrays.asList("1", "2", "3", "4", "5"));

        BfhlResponse response = bfhlService.processData(request);

        assertTrue(response.is_success());
        assertEquals(Arrays.asList("1", "3", "5"), response.getOdd_numbers());
        assertEquals(Arrays.asList("2", "4"), response.getEven_numbers());
        assertTrue(response.getAlphabets().isEmpty());
        assertTrue(response.getSpecial_characters().isEmpty());
        assertEquals("15", response.getSum());
        assertEquals("", response.getConcat_string());
    }

    @Test
    public void testProcessRequest_OnlySpecialCharacters() {
        BfhlRequest request = new BfhlRequest();
        request.setData(Arrays.asList("@", "#", "$", "%"));

        BfhlResponse response = bfhlService.processData(request);

        assertTrue(response.is_success());
        assertTrue(response.getOdd_numbers().isEmpty());
        assertTrue(response.getEven_numbers().isEmpty());
        assertTrue(response.getAlphabets().isEmpty());
        assertEquals(Arrays.asList("@", "#", "$", "%"), response.getSpecial_characters());
        assertEquals("0", response.getSum());
        assertEquals("", response.getConcat_string());
    }

    @Test
    void testProcessData() {
        BfhlRequest request = new BfhlRequest();
        request.setData(Arrays.asList("2","a","y","4","&","5"));
        BfhlResponse response = bfhlService.processData(request);
        assertEquals("11", response.getSum());
        assertTrue(response.is_success());
    }
}
