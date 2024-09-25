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
        ArmoriesProfiles armoriesProfiles = armoriesService.getArmoriesProfiles("레게머리뿌뿌뿡");

        System.out.println("armoriesProfiles = " + armoriesProfiles);

        assertThat(armoriesProfiles).isNotNull();
    }

    @Test
    void getArmoriesEquipment() {
        List<ArmoriesEquipment> armoriesEquipments = armoriesService.getArmoriesEquipment("레게머리뿌뿌뿡");

        System.out.println("armoriesEquipments = " + armoriesEquipments);

        assertThat(armoriesEquipments).isNotNull();
    }

    @Test
    void getArmoriesAvatar() {
        List<ArmoriesAvatars> armoriesAvatars = armoriesService.getArmoriesAvatars("레게머리뿌뿌뿡");

        System.out.println("armoriesAvatars = " + armoriesAvatars);

        assertThat(armoriesAvatars).isNotNull();
    }

    @Test
    void getArmoriesCombatSkills() {
        List<ArmoriesCombatSkills> armoriesCombatSkills = armoriesService.getArmoriesCombatSkills("레게머리뿌뿌뿡");

        System.out.println("armoriesCombatSkills = " + armoriesCombatSkills);

        assertThat(armoriesCombatSkills).isNotNull();
    }

    @Test
    void getArmoriesEngravings() {
        ArmoriesEngravings armoriesEngravings = armoriesService.getArmoriesEngravings("레게머리뿌뿌뿡");

        System.out.println("armoriesEngravings = " + armoriesEngravings);

        assertThat(armoriesEngravings).isNotNull();
    }

    @Test
    void getArmoriesCards() {
        ArmoriesCards armoriesCards = armoriesService.getArmoriesCards("레게머리뿌뿌뿡");

        System.out.println("armoriesCards = " + armoriesCards);

        assertThat(armoriesCards).isNotNull();
    }

    @Test
    void getArmoriesGems() {
        ArmoriesGems armoriesGems = armoriesService.getArmoriesGems("레게머리뿌뿌뿡");

        System.out.println("armoriesGems = " + armoriesGems);

        assertThat(armoriesGems).isNotNull();
    }

    @Test
    void getArmoriesColosseums() {
        ArmoriesColosseums armoriesColosseums = armoriesService.getArmoriesColosseums("레게머리뿌뿌뿡");

        System.out.println("armoriesColosseums = " + armoriesColosseums);

        assertThat(armoriesColosseums).isNotNull();
    }

    @Test
    void getArmoriesCollectibles() {
        List<ArmoriesCollectibles> armoriesCollectibles = armoriesService.getArmoriesCollectibles("레게머리뿌뿌뿡");

        System.out.println("armoriesCollectibles = " + armoriesCollectibles);

        assertThat(armoriesCollectibles).isNotNull();
    }

    @Test
    void getArmoriesArkPassive() {
        ArmoriesArkPassive armoriesArkPassive = armoriesService.getArmoriesArkPassive("레게머리뿌뿌뿡");

        System.out.println("armoriesArkPassive = " + armoriesArkPassive);

        assertThat(armoriesArkPassive).isNotNull();
    }
}