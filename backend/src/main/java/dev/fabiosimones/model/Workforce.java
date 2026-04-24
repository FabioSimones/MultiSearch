package dev.fabiosimones.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Workforce {

    @JsonProperty("WorkforceID")
    private Integer workforceID;

    @JsonProperty("Name")
    private String name;

    @JsonProperty("Shift")
    private String shift;
}
