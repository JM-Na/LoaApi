package jmna.loaapi.feign.client.markets;

import jmna.loaapi.feign.client.markets.items.RequestMarketsItems;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarketsService {

    private final  MarketsClient marketsClient;

    public MarketsService(MarketsClient marketsClient) {
        this.marketsClient = marketsClient;
    }

    public MarketsOptions getMarketsOptions() {
        return marketsClient.getMarketsOptions();
    }

    public List<MarketsItemsByID> getMarketsItemsByID(Integer id) {
        return marketsClient.getMarketsItemsByID(id);
    }

    public MarketsItems getMarketsItems(RequestMarketsItems requestMarketsItems) {
        return marketsClient.getMarketItems(requestMarketsItems);
    }
}
