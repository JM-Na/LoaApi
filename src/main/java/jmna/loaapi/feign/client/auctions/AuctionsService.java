package jmna.loaapi.feign.client.auctions;

import jmna.loaapi.feign.client.auctions.items.request.RequestAuctionItems;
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

    public AuctionItems getAuctionItems(RequestAuctionItems requestAuctionItems) {
        return auctionsClient.getAuctionItems(requestAuctionItems);
    }
}
