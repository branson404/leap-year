package com.umesh.firstproject;

import java.util.Map;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LeapYearController {

    @PostMapping("/leapyear")
    public LeapYearResponse checkLeapYear(@RequestBody Map<String, Integer> requestBody) {
        int year = requestBody.get("year");
        LeapYearResponse response = new LeapYearResponse();
        response.setYear(year);
        response.setLeap(isLeapYear(year));
        return response;
    }

    private boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }
}
