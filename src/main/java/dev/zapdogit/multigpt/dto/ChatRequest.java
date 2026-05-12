package dev.zapdogit.multigpt.dto;

public record ChatRequest(
        String model,
        String message
) {
}