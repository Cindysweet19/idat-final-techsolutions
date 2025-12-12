
package com.techsolutions.payments;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class PaymentGatewayFactory {

    private final Map<String,PaymentGateway> map;
    private final Set<String> enabled;

    public PaymentGatewayFactory(List<PaymentGateway> list,
        @Value("${payments.enabled}") String enabledCsv){

        this.map = list.stream().collect(Collectors.toMap(PaymentGateway::code,g->g));
        this.enabled = Set.of(enabledCsv.split(","));
    }

    public PaymentGateway get(String code){
        if(!enabled.contains(code)) throw new RuntimeException("Gateway disabled");
        return map.get(code);
    }
}
