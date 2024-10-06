package jmna.loaapi.controller;

import jmna.loaapi.feign.client.auctions.AuctionItems;
import jmna.loaapi.feign.client.auctions.AuctionOptions;
import jmna.loaapi.feign.client.auctions.AuctionService;
import jmna.loaapi.feign.client.auctions.items.request.RequestAuctionItems;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auctions")
@RequiredArgsConstructor
public class AuctionController {

    private final AuctionService auctionService;

    @GetMapping("/options")
    public AuctionOptions getAuctionOptions(){
        return auctionService.getAuctionOptions();
    }

    @PostMapping(value = "/items", consumes = "application/json")
    public AuctionItems getAuctionItems(@RequestBody RequestAuctionItems requestAuctionItems) {
        return auctionService.getAuctionItems(requestAuctionItems);
    }
}
