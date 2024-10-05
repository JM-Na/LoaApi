package jmna.loaapi.feign.client.markets;

import jmna.loaapi.feign.client.markets.items.RequestMarketsItems;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class MarketsServicesTest {

    @Autowired
    private MarketsService marketsService;

    @Test
    void getMarketsOptions() {
        MarketsOptions marketsOptions = marketsService.getMarketsOptions();

        System.out.println("marketsOptions = " + marketsOptions);

        Assertions.assertThat(marketsOptions).isNotNull();
    }

    @Test
    void getMarketsItemsByID() {
        List<MarketsItemsByID> marketsItemByIDS = marketsService.getMarketsItemsByID(101061);
        //101061 회복약
        //101062 고급회복약
        //101063 정령의회복약
        //101917 빛나는정령의회복약
        System.out.println("marketsItems = " + marketsItemByIDS);

        Assertions.assertThat(marketsItemByIDS).isNotNull();
    }

    @Test
    void getMarketItems() {
        RequestMarketsItems requestMarketsItems = new RequestMarketsItems();
        requestMarketsItems.setSort("GRADE");
        requestMarketsItems.setCategoryCode(60200);
        requestMarketsItems.setCharacterClass(null);
        requestMarketsItems.setItemTier(null);
        requestMarketsItems.setItemGrade(null);
        requestMarketsItems.setItemName(null);
        requestMarketsItems.setSortCondition("ASC");

        MarketsItems marketsItems = marketsService.getMarketsItems(requestMarketsItems);

        System.out.println("marketsItems = " + marketsItems);

        Assertions.assertThat(marketsItems).isNotNull();
    }
}