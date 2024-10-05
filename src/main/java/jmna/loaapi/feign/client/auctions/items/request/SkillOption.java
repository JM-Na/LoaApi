package jmna.loaapi.feign.client.auctions.items.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SkillOption {

        @JsonProperty("FirstOption")
        private String firstOption;
        @JsonProperty("SecondOption")
        private String secondOption;
        @JsonProperty("MinValue")
        private Integer minValue;
        @JsonProperty("MaxValue")
        private Integer maxValue;
}
