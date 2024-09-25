package jmna.loaapi.feign.client.armories.arkpassives;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Point {
    @JsonProperty("Name")
    private String name;
    @JsonProperty("Value")
    private Integer value;
    @JsonProperty("Tooltip")
    private String tooltip;
}
