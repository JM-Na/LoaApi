package jmna.loaapi.feign.client.characters;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class CharactersServiceTest {

    @Autowired
    private CharactersService charactersService;


    @Test
    void characters() {
        Characters characters = charactersService.getCharacters("레게머리뿌뿌뿡")
                .get(0);

        System.out.println("characters = " + characters);

        assertThat(characters).isNotNull();
    }
}