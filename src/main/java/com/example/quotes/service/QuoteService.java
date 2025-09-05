package com.example.quotes.service;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

@Service
public class QuoteService {

    private final List<String> quotes = Arrays.asList(
            "The only way to do great work is to love what you do. - Steve Jobs",
            "Success is not final, failure is not fatal: It is the courage to continue that counts. - Winston Churchill",
            "Don’t watch the clock; do what it does. Keep going. - Sam Levenson",
            "Your time is limited, so don’t waste it living someone else’s life. - Steve Jobs",
            "Hardships often prepare ordinary people for an extraordinary destiny. - C.S. Lewis"
    );

    private final Random random = new Random();

    public String getRandomQuote() {
        int index = random.nextInt(quotes.size());
        return quotes.get(index);
    }
}
