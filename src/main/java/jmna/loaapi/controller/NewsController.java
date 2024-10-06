package jmna.loaapi.controller;

import jmna.loaapi.feign.client.news.NewsEvents;
import jmna.loaapi.feign.client.news.NewsNotices;
import jmna.loaapi.feign.client.news.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/news")
@RequiredArgsConstructor
public class NewsController {

    private final NewsService newsService;

    @GetMapping(value = "/notices")
    public List<NewsNotices> getNewsNotices(@RequestParam(name = "searchText", required = false) String searchText,
                                            @RequestParam(name = "type", required = false) String type) {
        return newsService.getNewsNotices(searchText, type);
    }

    @GetMapping(value = "/events")
    public List<NewsEvents> getNewsEvents() {
        return newsService.getNewsEvents();
    }
}
