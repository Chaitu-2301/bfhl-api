package com.dypatil.bfhl.service;

import com.dypatil.bfhl.dto.BfhlRequest;
import com.dypatil.bfhl.dto.BfhlResponse;
import com.dypatil.bfhl.dto.Summary;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public BfhlResponse processData(BfhlRequest request, String requestId) {

        BfhlResponse response = new BfhlResponse();

        long startTime = System.currentTimeMillis();

// Lists to store categorized data
List<String> oddNumbers = new ArrayList<>();
List<String> evenNumbers = new ArrayList<>();
List<String> alphabets = new ArrayList<>();
List<String> specialCharacters = new ArrayList<>();

// For calculations
List<Double> numbers = new ArrayList<>();
Map<String, Integer> alphabetFrequency = new HashMap<>();

double sum = 0;
int vowelCount = 0;
int numberCount = 0;
int alphabetCount = 0;
int specialCharacterCount = 0;

// Duplicate handling
Set<String> uniqueValues = new HashSet<>();
boolean containsDuplicates = false;
for (String value : request.getData()) {

    // Ignore null, empty and whitespace
    if (value == null || value.trim().isEmpty()) {
        continue;
    }

    value = value.trim();

    // Check duplicates
    if (!uniqueValues.add(value)) {
        containsDuplicates = true;
        continue;
    }

   // Check if complete value is a number (including decimal and negative)
// Number (negative and decimal supported)
if (value.matches("-?\\d+(\\.\\d+)?")) {

    double num = Double.parseDouble(value);

    numbers.add(num);
    sum += num;
    numberCount++;

    if (num % 1 == 0) {
        if ((int) num % 2 == 0) {
            evenNumbers.add(value);
        } else {
            oddNumbers.add(value);
        }
    }
}

// Only alphabets
else if (value.matches("[a-zA-Z]+")) {

    String text = value.toUpperCase();

    alphabets.add(text);
    alphabetCount += text.length();

    for (char ch : text.toCharArray()) {

        String letter = String.valueOf(ch);

        alphabetFrequency.put(
            letter,
            alphabetFrequency.getOrDefault(letter, 0) + 1
        );

        if ("AEIOU".contains(letter)) {
            vowelCount++;
        }
    }
}

// Alphanumeric like A1B2, Test123
else if (value.matches(".*[a-zA-Z].*") && value.matches(".*\\d.*")) {

    String letters = value.replaceAll("[^a-zA-Z]", "").toUpperCase();

    if (!letters.isEmpty()) {

        alphabets.add(letters);
        alphabetCount += letters.length();

        for (char ch : letters.toCharArray()) {

            String letter = String.valueOf(ch);

            alphabetFrequency.put(
                letter,
                alphabetFrequency.getOrDefault(letter, 0) + 1
            );

            if ("AEIOU".contains(letter)) {
                vowelCount++;
            }
        }
    }

    String digits = value.replaceAll("[^0-9]", "");

    if (!digits.isEmpty()) {

        double num = Double.parseDouble(digits);

        numbers.add(num);
        sum += num;
        numberCount++;

        if ((int) num % 2 == 0) {
            evenNumbers.add(digits);
        } else {
            oddNumbers.add(digits);
        }
    }
}

// Special characters
else {

    specialCharacters.add(value);
    specialCharacterCount++;

}
}
// Sort numbers
Collections.sort(numbers);

List<String> sortedNumbers = new ArrayList<>();

for (Double num : numbers) {
    if (num % 1 == 0) {
        sortedNumbers.add(String.valueOf(num.intValue()));
    } else {
        sortedNumbers.add(String.valueOf(num));
    }
}

// Largest and smallest numbers
String largestNumber = "";
String smallestNumber = "";

if (!numbers.isEmpty()) {

    Double min = numbers.get(0);
    Double max = numbers.get(numbers.size() - 1);

    smallestNumber = min % 1 == 0 ?
            String.valueOf(min.intValue()) :
            String.valueOf(min);

    largestNumber = max % 1 == 0 ?
            String.valueOf(max.intValue()) :
            String.valueOf(max);
}

// Processing time
long processingTime = System.currentTimeMillis() - startTime;

// Summary object
Summary summary = new Summary(
        request.getData().size(),
        uniqueValues.size(),
        request.getData().size() - uniqueValues.size()
);

// Set all response fields
response.setOddNumbers(oddNumbers);
response.setEvenNumbers(evenNumbers);
response.setAlphabets(alphabets);
response.setSpecialCharacters(specialCharacters);

response.setSum(String.valueOf(sum));
response.setLargestNumber(largestNumber);
response.setSmallestNumber(smallestNumber);

response.setAlphabetCount(alphabetCount);
response.setNumberCount(numberCount);
response.setSpecialCharacterCount(specialCharacterCount);

response.setContainsDuplicates(containsDuplicates);
response.setUniqueElementCount(uniqueValues.size());

response.setSortedNumbers(sortedNumbers);
response.setVowelCount(vowelCount);
response.setAlphabetFrequency(alphabetFrequency);

response.setProcessingTimeMs(processingTime);
response.setSummary(summary);
        response.setSuccess(true);
        response.setRequestId(requestId);

        return response;
    }
}