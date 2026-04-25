package dev.fabiosimones.service;

import dev.fabiosimones.dto.SearchGroupDto;
import dev.fabiosimones.dto.SearchItemDto;
import dev.fabiosimones.dto.SearchResponseDto;
import dev.fabiosimones.repository.JsonDataReader;
import dev.fabiosimones.utils.TextUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SearchService {

    private final JsonDataReader jsonDataReader;

    public SearchService(JsonDataReader jsonDataReader) {
        this.jsonDataReader = jsonDataReader;
    }

    public SearchResponseDto search(String term) {
        String normalizedTerm = TextUtils.normalize(term);

        List<SearchGroupDto> groups = new ArrayList<>();

        groups.add(searchSalesOrders(normalizedTerm));
        groups.add(searchPurchaseOrders(normalizedTerm));
        groups.add(searchMaterials(normalizedTerm));
        groups.add(searchEquipments(normalizedTerm));
        groups.add(searchWorkforce(normalizedTerm));

        int total = groups.stream()
                .mapToInt(SearchGroupDto::count)
                .sum();

        return new SearchResponseDto(term, total, groups);
    }

    private SearchGroupDto searchSalesOrders(String term) {
        List<SearchItemDto> items = jsonDataReader.getSalesOrders().stream()
                .filter(order ->
                        contains(String.valueOf(order.getSalesOrderID()), term) ||
                                contains(order.getCustomer(), term) ||
                                contains(order.getMaterialID(), term) ||
                                contains(order.getMaterialName(), term) ||
                                contains(order.getDeliveryDate(), term)
                )
                .map(order -> new SearchItemDto(
                        String.valueOf(order.getSalesOrderID()),
                        order.getMaterialName(),
                        "Qtd: " + order.getQuantity() + " pç",
                        "SALES_ORDER"
                ))
                .toList();

        return new SearchGroupDto(
                "SALES_ORDER",
                "Pedidos de Venda",
                items.size(),
                items
        );
    }

    private SearchGroupDto searchPurchaseOrders(String term) {
        List<SearchItemDto> items = jsonDataReader.getPurchaseOrders().stream()
                .filter(order ->
                        contains(String.valueOf(order.getPurchaseOrderID()), term) ||
                                contains(order.getSupplier(), term) ||
                                contains(order.getMaterialID(), term) ||
                                contains(order.getMaterialName(), term) ||
                                contains(order.getDeliveryDate(), term)
                )
                .map(order -> new SearchItemDto(
                        String.valueOf(order.getPurchaseOrderID()),
                        order.getMaterialName(),
                        "Qtd: " + order.getQuantity() + " pç" ,
                        "PURCHASE_ORDER"
                ))
                .toList();

        return new SearchGroupDto(
                "PURCHASE_ORDER",
                "Pedidos de Compra",
                items.size(),
                items
        );
    }

    private SearchGroupDto searchMaterials(String term) {
        List<SearchItemDto> items = jsonDataReader.getMaterials().stream()
                .filter(material ->
                        contains(material.getMaterialID(), term) ||
                                TextUtils.normalize(material.getMaterialName()).startsWith(term)
                )
                .map(material -> new SearchItemDto(
                        material.getMaterialID(),
                        material.getMaterialName(),
                        "",
                        "MATERIAL"
                ))
                .toList();

        return new SearchGroupDto(
                "MATERIAL",
                "Produtos",
                items.size(),
                items
        );
    }

    private SearchGroupDto searchEquipments(String term) {
        List<SearchItemDto> items = jsonDataReader.getEquipments().stream()
                .filter(equipment ->
                        contains(equipment.getEquipmentID(), term) ||
                                contains(equipment.getEquipmentName(), term)
                )
                .map(equipment -> new SearchItemDto(
                        equipment.getEquipmentID(),
                        equipment.getEquipmentName(),
                        "",
                        "EQUIPMENT"
                ))
                .toList();

        return new SearchGroupDto(
                "EQUIPMENT",
                "Equipamentos",
                items.size(),
                items
        );
    }

    private SearchGroupDto searchWorkforce(String term) {
        List<SearchItemDto> items = jsonDataReader.getWorkforce().stream()
                .filter(worker ->
                        contains(String.valueOf(worker.getWorkforceID()), term) ||
                                contains(worker.getName(), term) ||
                                contains(worker.getShift(), term)
                )
                .map(worker -> new SearchItemDto(
                        String.valueOf(worker.getWorkforceID()),
                        worker.getName(),
                        "",
                        "WORKFORCE"
                ))
                .toList();

        return new SearchGroupDto(
                "WORKFORCE",
                "Mão de obra",
                items.size(),
                items
        );
    }

    private boolean contains(String value, String term) {
        return TextUtils.normalize(value).contains(term);
    }
}