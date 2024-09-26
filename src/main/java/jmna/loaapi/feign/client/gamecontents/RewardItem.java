package jmna.loaapi.feign.client.gamecontents;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class RewardItem {
    @JsonProperty("ItemLevel")
    private Integer itemLevel;
    @JsonProperty("Items")
    private List<Item> items;
}
