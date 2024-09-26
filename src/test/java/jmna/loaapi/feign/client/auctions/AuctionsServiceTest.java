package jmna.loaapi.feign.client.auctions;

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

}