package com.egitim.softdelete.dto;

public record PostResponse(
        Long id,
        String title,
        String content
) {
}
