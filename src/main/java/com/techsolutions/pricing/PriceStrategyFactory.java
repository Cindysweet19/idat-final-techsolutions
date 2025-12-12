
package com.techsolutions.pricing;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class PriceStrategyFactory {
    private final Map<String,PriceStrategy> map;
    private final String active;

    public PriceStrategyFactory(List<PriceStrategy> list,@Value("${pricing.active}") String active){
        this.map = list.stream().collect(Collectors.toMap(PriceStrategy::code,s->s));
        this.active = active;
    }

    public PriceStrategy current(){ return map.get(active); }
}
