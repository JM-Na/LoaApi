package jmna.loaapi.feign.client.armories;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "ArmoriesClient", url = "{smilegate.url}" + "/armories/characters")
public interface ArmoriesClient {

    //TODO 장비 관련 API 용 FeignClient 개발

//    @GetMapping("/{characterName}")
//    @GetMapping("/{characterName}/profiles")
//    @GetMapping("/{characterName}/equipments")
//    @GetMapping("/{characterName}/avatars")
//    @GetMapping("/{characterName}/combat-skills")
//    @GetMapping("/{characterName}/engravings")
//    @GetMapping("/{characterName}/cards")
//    @GetMapping("/{characterName}/gems")
//    @GetMapping("/{characterName}/colosseums")
//    @GetMapping("/{characterName}/collectibles")
//    @GetMapping("/{characterName}//arkpassive")
}
