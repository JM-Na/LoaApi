package jmna.loaapi.feign.client.armories;

import com.fasterxml.jackson.annotation.JsonProperty;
import jmna.loaapi.feign.client.armories.profiles.Stats;
import jmna.loaapi.feign.client.armories.profiles.Tendencies;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ArmoriesProfiles {

    @JsonProperty("CharacterImage")
    private String characterImage;

    @JsonProperty("ExpeditionLevel")
    private Integer expeditionLevel;

    @JsonProperty("PvpGradeName")
    private String pvpGradeName;

    @JsonProperty("TownLevel")
    private String townLevel;

    @JsonProperty("TownName")
    private String townName;

    @JsonProperty("Title")
    private String title;

    @JsonProperty("GuildMemberGrade")
    private String guildMemberGrade;

    @JsonProperty("GuildName")
    private String guildName;

    @JsonProperty("UsingSkillPoint")
    private Integer usingSkillPoint;

    @JsonProperty("TotalSkillPoint")
    private Integer totalSkillPoint;

    @JsonProperty("Stats")
    private List<Stats> stats;

    @JsonProperty("Tendencies")
    private List<Tendencies> tendencies;

    @JsonProperty("ServerName")
    private String serverName;

    @JsonProperty("CharacterName")
    private String characterName;

    @JsonProperty("CharacterLevel")
    private String characterLevel;

    @JsonProperty("CharacterClassName")
    private String characterClassName;

    @JsonProperty("ItemAvgLevel")
    private String itemAvgLevel;

    @JsonProperty("ItemMaxLevel")
    private String itemMaxLevel;
}
