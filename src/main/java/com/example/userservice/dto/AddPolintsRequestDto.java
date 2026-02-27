package com.example.userservice.dto;

public class AddPolintsRequestDto {
    private Long userId;
    private int amount;

    public AddPolintsRequestDto(Long userId, int amount) {
        this.userId = userId;
        this.amount = amount;
    }

    public Long getUserId() {
        return userId;
    }

    public int getAmount() {
        return amount;
    }
}
