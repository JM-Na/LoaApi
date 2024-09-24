package jmna.loaapi.feign.client.characters;

import jmna.loaapi.feign.client.news.NewsClient;
import jmna.loaapi.feign.client.news.NewsNotices;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CharactersService {

    private final CharactersClient charactersClient;

    public CharactersService(CharactersClient charactersClient) {
        this.charactersClient = charactersClient;
    }

    public List<Characters> getCharacters(String characterName) {
        return charactersClient.getCharacters(characterName);
    }
}
