package jmna.loaapi.feign.client.auctions;

import org.springframework.stereotype.Service;

@Service
public class AuctionsService {

    private final AuctionsClient auctionsClient;


    public AuctionsService(AuctionsClient auctionsClient) {
        this.auctionsClient = auctionsClient;
    }

    public AuctionOptions getAuctionOptions() {
        return auctionsClient.getAuctionOptions();
    }
}
