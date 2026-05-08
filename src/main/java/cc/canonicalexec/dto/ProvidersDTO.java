package cc.canonicalexec.dto;
import java.util.List;

public class ProvidersDTO {
    public record FakeStoreProduct(Long id, String title, Double price, FakeStoreRating rating) {}
    public record FakeStoreRating(Double rate, Integer count) {}

    public record DummyJsonResponse(List<DummyJsonProduct> products) {}
    public record DummyJsonProduct(Long id, String title, Double price, Double rating, Integer stock) {}
}

