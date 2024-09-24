package jmna.loaapi.feign.client.characters;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.lang.annotation.Retention;
import java.util.List;

@FeignClient(name = "CharactersClient" + "/characters", url = "${smilegate.url}")
public interface CharactersClient {

    @RequestMapping("{characterName}/siblings")
    List<Characters> getCharacters(@PathVariable("characterName") String characterName);
}
