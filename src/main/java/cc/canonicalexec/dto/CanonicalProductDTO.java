package cc.canonicalexec.dto;

public record CanonicalProductDTO(
        String internalId,
        String title,
        Double price,
        Double rating,
        Integer stock,
        String provider
) {}


