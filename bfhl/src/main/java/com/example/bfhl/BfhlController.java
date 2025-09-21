package com.example.bfhl;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.math.BigInteger;

@RestController
@RequestMapping("/bfhl")
@CrossOrigin(origins = "*")
public class BfhlController {

    @GetMapping
    public Map<String, Object> getOperationCode() {
        return Collections.singletonMap("operation_code", 1);
    }

    @PostMapping
    public Map<String, Object> handlePost(@RequestBody RequestData req) {
        // default response identity values (follow sample in problem)
        String userId = req.getUserId() != null ? req.getUserId() : "john_doe_17091999";
        String email = req.getEmail() != null ? req.getEmail() : "john@xyz.com";
        String rollNumber = req.getRollNumber() != null ? req.getRollNumber() : "ABCD123";

        List<Object> rawData = req.getData() == null ? Collections.emptyList() : req.getData();

        List<String> evenNumbers = new ArrayList<>();
        List<String> oddNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>(); // uppercase tokens
        List<String> specialCharacters = new ArrayList<>();

        // For concat_string: we need a list of individual letters in order
        List<Character> lettersFlatten = new ArrayList<>();

        BigInteger sum = BigInteger.ZERO;

        for (Object itemObj : rawData) {
            String s = String.valueOf(itemObj).trim();

            if (s.matches("^-?\\d+$")) {
                // integer number
                try {
                    BigInteger n = new BigInteger(s);
                    sum = sum.add(n);
                    if (n.mod(BigInteger.TWO).equals(BigInteger.ZERO)) {
                        evenNumbers.add(s); // keep original string form
                    } else {
                        oddNumbers.add(s);
                    }
                } catch (Exception e) {
                    // ignore parse errors
                }
            } else if (s.matches("^[A-Za-z]+$")) {
                // pure alphabet token (one or many letters)
                alphabets.add(s.toUpperCase());
                for (char ch : s.toCharArray()) {
                    if (Character.isLetter(ch)) {
                        lettersFlatten.add(ch);
                    }
                }
            } else {
                // mixed or special - extract special characters
                for (char ch : s.toCharArray()) {
                    if (!Character.isLetterOrDigit(ch)) {
                        specialCharacters.add(String.valueOf(ch));
                    } else if (Character.isLetter(ch)) {
                        // if letters are mixed inside, also treat as alphabets tokens? (we already handled pure alpha above)
                        lettersFlatten.add(ch);
                    } else if (Character.isDigit(ch)) {
                        // digits inside mixed token: treat them as numbers? We will keep them as found but not split.
                        // Spec doesn't require handling mixed tokens; we focus on tokens that are pure digits or pure letters.
                    }
                }
            }
        }

        // build concat_string: reverse lettersFlatten and alternate caps (start with UPPER)
        Collections.reverse(lettersFlatten);
        StringBuilder concat = new StringBuilder();
        for (int i = 0; i < lettersFlatten.size(); i++) {
            char ch = lettersFlatten.get(i);
            if (i % 2 == 0) concat.append(Character.toUpperCase(ch));
            else concat.append(Character.toLowerCase(ch));
        }

        Map<String, Object> resp = new LinkedHashMap<>();
        resp.put("is_success", true);
        resp.put("user_id", userId);
        resp.put("email", email);
        resp.put("roll_number", rollNumber);
        resp.put("odd_numbers", oddNumbers);
        resp.put("even_numbers", evenNumbers);
        resp.put("alphabets", alphabets);
        resp.put("special_characters", specialCharacters);
        resp.put("sum", sum.toString());        // sum as string
        resp.put("concat_string", concat.toString());

        return resp;
    }
}
