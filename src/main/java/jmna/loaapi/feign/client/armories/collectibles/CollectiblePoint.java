package jmna.loaapi.feign.client.armories.collectibles;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CollectiblePoint {

    @JsonProperty("PointName")
    private String pointName;
    @JsonProperty("Point")
    private Integer point;
    @JsonProperty("MaxPoint")
    private Integer maxPoint;
}
