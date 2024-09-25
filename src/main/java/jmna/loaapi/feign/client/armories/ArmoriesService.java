package jmna.loaapi.feign.client.armories;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArmoriesService {
    private final ArmoriesClient armoriesClient;

    public ArmoriesService(ArmoriesClient armoriesClient) {
        this.armoriesClient = armoriesClient;
    }

    public ArmoriesProfiles getArmoriesProfiles(String characterName) {
        return armoriesClient.getArmoriesProfiles(characterName);
    }

    public List<ArmoriesEquipment> getArmoriesEquipment(String characterName) {
        return armoriesClient.getArmoriesEquipment(characterName);
    }

    public List<ArmoriesAvatars> getArmoriesAvatars(String characterName) {
        return armoriesClient.getArmoriesAvatar(characterName);
    }

    public List<ArmoriesCombatSkills> getArmoriesCombatSkills(String characterName) {
        return armoriesClient.getArmoriesCombatSkills(characterName);
    }

    public ArmoriesEngravings getArmoriesEngravings(String characterName) {
        return armoriesClient.getArmoriesEngravings(characterName);
    }

    public ArmoriesCards getArmoriesCards(String characterName) {
        return armoriesClient.getArmoriesCards(characterName);
    }

    public ArmoriesGems getArmoriesGems(String characterName) {
        return armoriesClient.getArmorGems(characterName);
    }

    public ArmoriesColosseums getArmoriesColosseums(String characterName) {
        return armoriesClient.getArmoriesColosseums(characterName);
    }

    public List<ArmoriesCollectibles> getArmoriesCollectibles(String characterName) {
        return armoriesClient.getArmoriesCollectibles(characterName);
    }

    public ArmoriesArkPassive getArmoriesArkPassive(String characterName) {
        return armoriesClient.getArmoriesArkPassive(characterName);
    }
}
