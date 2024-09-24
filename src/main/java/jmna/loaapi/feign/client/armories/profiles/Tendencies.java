package jmna.loaapi.feign.client.armories.profiles;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Tendencies {
    @JsonProperty("Type")
    private String type;

    @JsonProperty("Point")
    private String point;

    @JsonProperty("MaxPoint")
    private String maxPoint;
}
