package jmna.loaapi.controller;

import jmna.loaapi.feign.client.characters.Character;
import jmna.loaapi.feign.client.characters.CharacterService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/characters")
@RequiredArgsConstructor
public class CharacterController {

    private final CharacterService characterService;

    @RequestMapping("{characterName}/siblings")
    public List<Character> getCharacter(@PathVariable("characterName") String characterName) {
        return characterService.getCharacters(characterName);
    }
}
