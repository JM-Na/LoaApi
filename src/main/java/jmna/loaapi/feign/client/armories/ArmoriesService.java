package jmna.loaapi.feign.client.armories;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArmoriesService {
    private final ArmoryClient armoryClient;

    public ArmoriesService(ArmoryClient armoryClient) {
        this.armoryClient = armoryClient;
    }

    public ArmoryProfiles getArmoriesProfiles(String characterName) {
        return armoryClient.getArmoryProfiles(characterName);
    }

    public List<ArmoryEquipment> getArmoriesEquipment(String characterName) {
        return armoryClient.getArmoryEquipment(characterName);
    }

    public List<ArmoryAvatar> getArmoriesAvatars(String characterName) {
        return armoryClient.getArmoryAvatar(characterName);
    }

    public List<ArmoryCombatSkill> getArmoriesCombatSkills(String characterName) {
        return armoryClient.getArmoryCombatSkills(characterName);
    }

    public ArmoryEngravings getArmoriesEngravings(String characterName) {
        return armoryClient.getArmoryEngravings(characterName);
    }

    public ArmoryCards getArmoriesCards(String characterName) {
        return armoryClient.getArmoryCards(characterName);
    }

    public ArmoryGems getArmoriesGems(String characterName) {
        return armoryClient.getArmoryGems(characterName);
    }

    public ArmoryColosseums getArmoriesColosseums(String characterName) {
        return armoryClient.getArmoryColosseums(characterName);
    }

    public List<ArmoryCollectible> getArmoriesCollectibles(String characterName) {
        return armoryClient.getArmoryCollectibles(characterName);
    }

    public ArmoryArkPassive getArmoriesArkPassive(String characterName) {
        return armoryClient.getArmoryArkPassive(characterName);
    }
}
