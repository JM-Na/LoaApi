package jmna.loaapi.feign.client.characters;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@FeignClient(name = "CharacterClient" + "/characters", url = "${smilegate.url}")
public interface CharacterClient {

    @RequestMapping("{characterName}/siblings")
    List<Character> getCharacter(@PathVariable("characterName") String characterName);
}
