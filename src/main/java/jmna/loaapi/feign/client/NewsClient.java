package jmna.loaapi.feign.client;


import jmna.loaapi.feign.config.FeignClientConfiguration;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "NewsClient", url = "", configuration = FeignClientConfiguration.class)
public interface NewsClient {
}
