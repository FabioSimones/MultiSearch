package dev.fabiosimones.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class PurchaseOrder {

    @JsonProperty("PurchaseOrderID")
    private Integer purchaseOrderID;

    @JsonProperty("DeliveryDate")
    private String deliveryDate;

    @JsonProperty("Supplier")
    private String supplier;

    @JsonProperty("MaterialID")
    private String materialID;

    @JsonProperty("MaterialName")
    private String materialName;

    @JsonProperty("Quantity")
    private Integer quantity;

    @JsonProperty("TotalCost")
    private Double totalCost;
}
