package jmna.loaapi.feign.client.auctions;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "AuctionsClient", url = "${smilegate.url}" + "/auctions")
public interface AuctionsClient {

    @GetMapping("/options")
    AuctionOptions getAuctionOptions();
}
