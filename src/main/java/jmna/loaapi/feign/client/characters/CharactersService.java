package jmna.loaapi.feign.client.characters;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CharactersService {

    private final CharacterClient characterClient;

    public CharactersService(CharacterClient characterClient) {
        this.characterClient = characterClient;
    }

    public List<Character> getCharacters(String characterName) {
        return characterClient.getCharacter(characterName);
    }
}
