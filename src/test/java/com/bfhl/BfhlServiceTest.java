package com.bfhl;

import com.bfhl.dto.BfhlRequest;
import com.bfhl.dto.BfhlResponse;
import com.bfhl.service.BfhlServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link BfhlServiceImpl} covering all provided examples
 * and edge cases.
 */
class BfhlServiceTest {

    private BfhlServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new BfhlServiceImpl();
        // Inject values that @Value would normally inject
        ReflectionTestUtils.setField(service, "userId", "john_doe_17091999");
        ReflectionTestUtils.setField(service, "email", "john@xyz.com");
        ReflectionTestUtils.setField(service, "rollNumber", "ABCD123");
    }

    // ------------------------------------------------------------------
    // Helper
    // ------------------------------------------------------------------
    private BfhlResponse process(String... items) {
        BfhlRequest req = new BfhlRequest();
        req.setData(Arrays.asList(items));
        return service.processData(req);
    }

    // ------------------------------------------------------------------
    // Example A
    // ------------------------------------------------------------------
    @Test
    @DisplayName("Example A: mixed array")
    void exampleA() {
        BfhlResponse r = process("a", "1", "334", "4", "R", "$");

        assertTrue(r.isSuccess());
        assertEquals("john_doe_17091999", r.getUserId());
        assertEquals("john@xyz.com", r.getEmail());
        assertEquals("ABCD123", r.getRollNumber());

        assertEquals(List.of("1"), r.getOddNumbers());
        assertEquals(List.of("334", "4"), r.getEvenNumbers());
        assertEquals(List.of("A", "R"), r.getAlphabets());
        assertEquals(List.of("$"), r.getSpecialCharacters());
        assertEquals("339", r.getSum());
        assertEquals("Ra", r.getConcatString());
    }

    // ------------------------------------------------------------------
    // Example B
    // ------------------------------------------------------------------
    @Test
    @DisplayName("Example B: multiple specials and alphabets")
    void exampleB() {
        BfhlResponse r = process("2", "a", "y", "4", "&", "-", "*", "5", "92", "b");

        assertEquals(List.of("5"), r.getOddNumbers());
        assertEquals(List.of("2", "4", "92"), r.getEvenNumbers());
        assertEquals(List.of("A", "Y", "B"), r.getAlphabets());
        assertEquals(List.of("&", "-", "*"), r.getSpecialCharacters());
        assertEquals("103", r.getSum());
        assertEquals("ByA", r.getConcatString());
    }

    // ------------------------------------------------------------------
    // Example C
    // ------------------------------------------------------------------
    @Test
    @DisplayName("Example C: only multi-char alphabets")
    void exampleC() {
        BfhlResponse r = process("A", "ABCD", "DOE");

        assertTrue(r.getOddNumbers().isEmpty());
        assertTrue(r.getEvenNumbers().isEmpty());
        assertEquals(List.of("A", "ABCD", "DOE"), r.getAlphabets());
        assertTrue(r.getSpecialCharacters().isEmpty());
        assertEquals("0", r.getSum());
        assertEquals("EoDdCbAa", r.getConcatString());
    }

    // ------------------------------------------------------------------
    // Edge cases
    // ------------------------------------------------------------------
    @Test
    @DisplayName("Empty data array returns zero sum and empty lists")
    void emptyArray() {
        BfhlResponse r = process();

        assertTrue(r.isSuccess());
        assertTrue(r.getOddNumbers().isEmpty());
        assertTrue(r.getEvenNumbers().isEmpty());
        assertTrue(r.getAlphabets().isEmpty());
        assertTrue(r.getSpecialCharacters().isEmpty());
        assertEquals("0", r.getSum());
        assertEquals("", r.getConcatString());
    }

    @Test
    @DisplayName("Single even number")
    void singleEvenNumber() {
        BfhlResponse r = process("42");
        assertEquals(List.of("42"), r.getEvenNumbers());
        assertTrue(r.getOddNumbers().isEmpty());
        assertEquals("42", r.getSum());
    }

    @Test
    @DisplayName("Single odd number")
    void singleOddNumber() {
        BfhlResponse r = process("7");
        assertEquals(List.of("7"), r.getOddNumbers());
        assertTrue(r.getEvenNumbers().isEmpty());
        assertEquals("7", r.getSum());
    }

    @Test
    @DisplayName("Single alphabet uppercased in response")
    void singleAlphabet() {
        BfhlResponse r = process("z");
        assertEquals(List.of("Z"), r.getAlphabets());
        assertEquals("Z", r.getConcatString());
    }

    @Test
    @DisplayName("concat_string alternating caps is correct for single char")
    void concatStringSingleChar() {
        BfhlResponse r = process("b");
        // reversed "b" = "b"; index 0 → uppercase → "B"
        assertEquals("B", r.getConcatString());
    }

    @Test
    @DisplayName("Numbers returned as strings, not modified")
    void numbersReturnedAsStrings() {
        BfhlResponse r = process("007");
        // 007 parsed as 7, which is odd
        assertEquals(List.of("007"), r.getOddNumbers());
        assertEquals("7", r.getSum());
    }
}
