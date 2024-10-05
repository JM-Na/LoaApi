package jmna.loaapi.feign.client.markets;

import jmna.loaapi.feign.client.markets.items.RequestMarketsItems;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "MarketsClient", url = "${smilegate.url}" + "/markets")
public interface MarketsClient {

    @GetMapping("/options")
    MarketsOptions getMarketsOptions();

    @GetMapping("/items/{itemId}")
    List<MarketsItemsByID> getMarketsItemsByID(@PathVariable Integer itemId);

    @PostMapping("/items")
    MarketsItems getMarketItems(@RequestBody RequestMarketsItems requestMarketsItems);
}
