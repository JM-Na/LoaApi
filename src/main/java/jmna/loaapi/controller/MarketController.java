package jmna.loaapi.controller;

import jmna.loaapi.feign.client.markets.MarketItems;
import jmna.loaapi.feign.client.markets.MarketItemsById;
import jmna.loaapi.feign.client.markets.MarketOptions;
import jmna.loaapi.feign.client.markets.MarketService;
import jmna.loaapi.feign.client.markets.items.RequestMarketItems;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/markets")
@RequiredArgsConstructor
public class MarketController {

    private final MarketService marketService;

    @GetMapping("/options")
    public MarketOptions getMarketOptions() {
        return marketService.getMarketsOptions();
    }

    @GetMapping("/items/{itemId}")
    public List<MarketItemsById> getMarketItemsById(@PathVariable Integer itemId){
        return marketService.getMarketsItemsById(itemId);
    }

    @PostMapping("/items")
    public MarketItems getMarketItems(@RequestBody RequestMarketItems requestMarketItems){
        return marketService.getMarketsItems(requestMarketItems);
    }
}
