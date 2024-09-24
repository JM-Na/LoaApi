package jmna.loaapi.feign.client.armories;

import com.fasterxml.jackson.annotation.JsonProperty;
import jmna.loaapi.feign.client.armories.gems.Effects;
import jmna.loaapi.feign.client.armories.gems.Gem;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ArmoriesGems {
    @JsonProperty("Gems")
    private List<Gem> gems;

    @JsonProperty("Effects")
    private Effects effects;
}
