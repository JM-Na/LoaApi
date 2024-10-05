package jmna.loaapi.feign.client.auctions;

import jmna.loaapi.feign.client.auctions.items.request.RequestAuctionItems;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AuctionsServiceTest {

    @Autowired
    private AuctionsService auctionsService;

    @Test
    void getAuctionOptions() {
        AuctionOptions auctionOptions = auctionsService.getAuctionOptions();

        System.out.println("auctionOptions = " + auctionOptions);

        Assertions.assertThat(auctionOptions).isNotNull();
    }

    @Test
    void getAuctionItems() {
        RequestAuctionItems requestAuctionItems = new RequestAuctionItems();
        requestAuctionItems.setCategoryCode(200000);
        requestAuctionItems.setItemTier(4);
        requestAuctionItems.setItemLevelMax(1800);

        AuctionItems auctionItems = auctionsService.getAuctionItems(requestAuctionItems);

        System.out.println("auctionItems = " + auctionItems);

        Assertions.assertThat(auctionItems).isNotNull();
    }
}