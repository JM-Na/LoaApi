package jmna.loaapi.feign.client.armories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class ArmoriesServiceTest {

    @Autowired
    private ArmoriesService armoriesService;

    @Test
    void getArmoriesProfiles() {
        ArmoryProfiles armoryProfiles = armoriesService.getArmoriesProfiles("레게머리뿌뿌뿡");

        System.out.println("armoriesProfiles = " + armoryProfiles);

        assertThat(armoryProfiles).isNotNull();
    }

    @Test
    void getArmoriesEquipment() {
        List<ArmoryEquipment> armoryEquipments = armoriesService.getArmoriesEquipment("레게머리뿌뿌뿡");

        System.out.println("armoriesEquipments = " + armoryEquipments);

        assertThat(armoryEquipments).isNotNull();
    }

    @Test
    void getArmoriesAvatar() {
        List<ArmoryAvatar> armoryAvatars = armoriesService.getArmoriesAvatars("레게머리뿌뿌뿡");

        System.out.println("armoriesAvatars = " + armoryAvatars);

        assertThat(armoryAvatars).isNotNull();
    }

    @Test
    void getArmoriesCombatSkills() {
        List<ArmoryCombatSkill> armoryCombatSkills = armoriesService.getArmoriesCombatSkills("레게머리뿌뿌뿡");

        System.out.println("armoriesCombatSkills = " + armoryCombatSkills);

        assertThat(armoryCombatSkills).isNotNull();
    }

    @Test
    void getArmoriesEngravings() {
        ArmoryEngravings armoryEngravings = armoriesService.getArmoriesEngravings("레게머리뿌뿌뿡");

        System.out.println("armoriesEngravings = " + armoryEngravings);

        assertThat(armoryEngravings).isNotNull();
    }

    @Test
    void getArmoriesCards() {
        ArmoryCards armoryCards = armoriesService.getArmoriesCards("레게머리뿌뿌뿡");

        System.out.println("armoriesCards = " + armoryCards);

        assertThat(armoryCards).isNotNull();
    }

    @Test
    void getArmoriesGems() {
        ArmoryGems armoryGems = armoriesService.getArmoriesGems("레게머리뿌뿌뿡");

        System.out.println("armoriesGems = " + armoryGems);

        assertThat(armoryGems).isNotNull();
    }

    @Test
    void getArmoriesColosseums() {
        ArmoryColosseums armoryColosseums = armoriesService.getArmoriesColosseums("레게머리뿌뿌뿡");

        System.out.println("armoriesColosseums = " + armoryColosseums);

        assertThat(armoryColosseums).isNotNull();
    }

    @Test
    void getArmoriesCollectibles() {
        List<ArmoryCollectible> armoryCollectibles = armoriesService.getArmoriesCollectibles("레게머리뿌뿌뿡");

        System.out.println("armoriesCollectibles = " + armoryCollectibles);

        assertThat(armoryCollectibles).isNotNull();
    }

    @Test
    void getArmoriesArkPassive() {
        ArmoryArkPassive armoryArkPassive = armoriesService.getArmoriesArkPassive("레게머리뿌뿌뿡");

        System.out.println("armoriesArkPassive = " + armoryArkPassive);

        assertThat(armoryArkPassive).isNotNull();
    }
}