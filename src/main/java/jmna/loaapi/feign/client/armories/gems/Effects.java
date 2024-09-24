package jmna.loaapi.feign.client.armories.gems;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class Effects {
    @JsonProperty("Description")
    private String description;

    @JsonProperty("Skills")
    private List<Skill> skills;
}
