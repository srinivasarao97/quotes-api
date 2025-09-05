// package com.example.quotes.controller;

// import java.util.HashMap;
// import java.util.Map;

// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.example.quotes.service.QuoteService;

// @RestController
// public class QuoteController {

//     private final QuoteService quoteService;

//     public QuoteController(QuoteService quoteService) {
//         this.quoteService = quoteService;
//     }

//     @GetMapping("/api/quote")
//     public Map<String, String> getQuote() {
//         String quote = quoteService.getRandomQuote();

//         Map<String, String> response = new HashMap<>();
//         response.put("quote", quote);
//         return response;
//     }
// }

package com.example.quotes.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.quotes.service.QuoteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "Quotes API", description = "Provides inspirational quotes")
public class QuoteController {

    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @Operation(
        summary = "Get a random inspirational quote",
        description = "Returns a JSON object with a random quote."
    )
    @GetMapping("/api/quote")
    public Map<String, String> getQuote() {
        String quote = quoteService.getRandomQuote();

        Map<String, String> response = new HashMap<>();
        response.put("quote", quote);
        return response;
    }
}
