package com.example.LocatorApp.dto;

import java.util.Map;

public record ValidationErrorResponse(String error, Map<String, String> details) {
}
