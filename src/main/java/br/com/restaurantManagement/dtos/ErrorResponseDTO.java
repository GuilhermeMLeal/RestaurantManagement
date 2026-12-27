package br.com.restaurantManagement.dtos;

public record ErrorResponseDTO(int status, String error, String message) {
}