package br.com.restaurantManagement.application.utils;

import br.com.restaurantManagement.exceptions.base.BusinessValidationException;

public final class PaginationUtils {

    private static final int MAX_PAGE_SIZE = 100;

    private PaginationUtils() {
    }

    public static int calculateOffset(int page, int size) {

        if (page < 0 || size <= 0 || size > MAX_PAGE_SIZE) {
            throw new BusinessValidationException("Invalid pagination parameters.");
        }

        long offset = (long) page * size;

        if (offset > Integer.MAX_VALUE) {
            throw new BusinessValidationException("Page number exceeds the allowed limit.");
        }
        return (int) offset;
    }
}