package jmna.loaapi.controller;

import jmna.loaapi.feign.client.armories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/armories/characters")
@RequiredArgsConstructor
public class ArmoryController {

    private final ArmoryService armoryService;

    @GetMapping("/{characterName}/profiles")
    public ArmoryProfiles getArmoryProfiles(@PathVariable String characterName) {
        return armoryService.getArmoryProfiles(characterName);
    }

    @GetMapping("/{characterName}/equipment")
    public List<ArmoryEquipment> getArmoryEquipment(@PathVariable String characterName) {
        return armoryService.getArmoryEquipment(characterName);
    }

    @GetMapping("/{characterName}/avatars")
    public List<ArmoryAvatar> getArmoryAvatar(@PathVariable String characterName) {
        return armoryService.getArmoryAvatars(characterName);
    }

    @GetMapping("/{characterName}/combat-skills")
    public List<ArmoryCombatSkill> getArmoryCombatSkills(@PathVariable String characterName) {
        return armoryService.getArmoryCombatSkills(characterName);
    }

    @GetMapping("/{characterName}/engravings")
    public ArmoryEngravings getArmoryEngravings(@PathVariable String characterName) {
        return armoryService.getArmoryEngravings(characterName);
    }

    @GetMapping("/{characterName}/cards")
    public ArmoryCards getArmoryCards(@PathVariable String characterName) {
        return armoryService.getArmoryCards(characterName);
    }

    @GetMapping("/{characterName}/gems")
    public ArmoryGems getArmoryGems(@PathVariable String characterName) {
        return armoryService.getArmoryGems(characterName);
    }

    @GetMapping("/{characterName}/colosseums")
    public ArmoryColosseums getArmoryColosseums(@PathVariable String characterName) {
        return armoryService.getArmoryColosseums(characterName);
    }

    @GetMapping("/{characterName}/collectibles")
    public List<ArmoryCollectible> getArmoryCollectibles(@PathVariable String characterName) {
        return armoryService.getArmoryCollectibles(characterName);
    }

    @GetMapping("/{characterName}//arkpassive")
    public ArmoryArkPassive getArmoryArkPassive(@PathVariable String characterName) {
        return armoryService.getArmoryArkPassive(characterName);
    }
}
