package dev.fabiosimones.repository;

import dev.fabiosimones.model.*;
import org.springframework.stereotype.Component;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;

@Component
public class JsonDataReader {

    private final ObjectMapper objectMapper;

    public JsonDataReader(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    private <T> List<T> readList(String path, TypeReference<List<T>> typeRef) {
        try {
            InputStream is = getClass().getResourceAsStream(path);

            if (is == null) {
                throw new RuntimeException("Arquivo não encontrado: " + path);
            }

            return objectMapper.readValue(is, typeRef);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao ler arquivo: " + path, e);
        }
    }

    public List<Material> getMaterials() {
        return readList("/data/materials.json", new TypeReference<>() {});
    }

    public List<SalesOrder> getSalesOrders() {
        return readList("/data/sales_orders.json", new TypeReference<>() {});
    }

    public List<PurchaseOrder> getPurchaseOrders() {
        return readList("/data/purchase_orders.json", new TypeReference<>() {});
    }

    public List<Equipment> getEquipments() {
        return readList("/data/equipments.json", new TypeReference<>() {});
    }

    public List<Workforce> getWorkforce() {
        return readList("/data/workforce.json", new TypeReference<>() {});
    }
}