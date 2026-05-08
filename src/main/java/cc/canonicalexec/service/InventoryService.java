package cc.canonicalexec.service;

import cc.canonicalexec.dto.CanonicalProductDTO;
import cc.canonicalexec.dto.ProvidersDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class InventoryService {
    private static final Logger auditLog = LoggerFactory.getLogger("AUDIT_LOG");
    private final RestTemplate restTemplate = new RestTemplate();

    private static final String URL_A = "https://fakestoreapi.com/products";
    private static final String URL_B = "https://dummyjson.com/products";

    public List<CanonicalProductDTO> getUnifiedInventory() {
        List<CanonicalProductDTO> canonicalList = new ArrayList<>();

        canonicalList.addAll(fetchProviderA());
        canonicalList.addAll(fetchProviderB());

        return canonicalList;
    }

    private List<CanonicalProductDTO> fetchProviderA() {
        try {

            ProvidersDTO.FakeStoreProduct[] products = restTemplate.getForObject(URL_A, ProvidersDTO.FakeStoreProduct[].class);
            if (products == null) return List.of();

            return Arrays.stream(products).map(p -> {
                auditLog.warn("ProviderA: Product ID {} has no stock data. Setting default to 0.", p.id());

                return new CanonicalProductDTO(
                        "P1_" + p.id(),
                        p.title(),
                        p.price(),
                        p.rating() != null ? p.rating().rate() : 0.0,
                        0,
                        "ProviderA"
                );
            }).toList();
        } catch (Exception e) {
            auditLog.error("Error fetching data from Provider A: {}", e.getMessage());
            return List.of();
        }
    }

    private List<CanonicalProductDTO> fetchProviderB() {
        try{

            ProvidersDTO.DummyJsonResponse response = restTemplate.getForObject(URL_B, ProvidersDTO.DummyJsonResponse.class);
            if (response == null || response.products() == null) return List.of();

            return response.products().stream().map(p ->
                    new CanonicalProductDTO(
                            "P2_" + p.id(),
                            p.title(),
                            p.price(),
                            p.rating(),
                            p.stock(),
                            "ProviderB"
                    )
            ).toList();
        } catch (Exception e) {
            auditLog.error("Error fetching data from Provider B: {}", e.getMessage());
            return List.of();
        }
    }
}