package dev.fabiosimones.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class SalesOrder {

    @JsonProperty("SalesOrderID")
    private Integer salesOrderID;

    @JsonProperty("DeliveryDate")
    private String deliveryDate;

    @JsonProperty("Customer")
    private String customer;

    @JsonProperty("MaterialID")
    private String materialID;

    @JsonProperty("MaterialName")
    private String materialName;

    @JsonProperty("Quantity")
    private Integer quantity;

    @JsonProperty("TotalValue")
    private Double totalValue;
}
