package jmna.loaapi.feign.client.armories;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "ArmoriesClient", url = "${smilegate.url}" + "/armories/characters")
public interface ArmoriesClient {

    //    @GetMapping("/{characterName}")
    @GetMapping("/{characterName}/profiles")
    ArmoriesProfiles getArmoriesProfiles(@PathVariable String characterName);

    @GetMapping("/{characterName}/equipment")
    List<ArmoriesEquipment> getArmoriesEquipment(@PathVariable String characterName);

    @GetMapping("/{characterName}/avatars")
    List<ArmoriesAvatars> getArmoriesAvatar(@PathVariable String characterName);

    @GetMapping("/{characterName}/combat-skills")
    List<ArmoriesCombatSkills> getArmoriesCombatSkills(@PathVariable String characterName);

    @GetMapping("/{characterName}/engravings")
    ArmoriesEngravings getArmoriesEngravings(@PathVariable String characterName);

    @GetMapping("/{characterName}/cards")
    ArmoriesCards getArmoriesCards(@PathVariable String characterName);

    @GetMapping("/{characterName}/gems")
    ArmoriesGems getArmorGems(@PathVariable String characterName);

    @GetMapping("/{characterName}/colosseums")
    ArmoriesColosseums getArmoriesColosseums(@PathVariable String characterName);

    @GetMapping("/{characterName}/collectibles")
    List<ArmoriesCollectibles> getArmoriesCollectibles(@PathVariable String characterName);

    @GetMapping("/{characterName}//arkpassive")
    ArmoriesArkPassive getArmoriesArkPassive(@PathVariable String characterName);
}
