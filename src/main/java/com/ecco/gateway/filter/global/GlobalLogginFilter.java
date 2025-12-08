package com.ecco.gateway.filter.global;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class GlobalLogginFilter implements GlobalFilter, Ordered {
    private static final Logger log = LoggerFactory.getLogger(GlobalLogginFilter.class);

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        long startTime = System.currentTimeMillis();

        log.info(">>>>> [Global Filter] Request: ID={}, URI={}, Path={}",
                request.getId(), request.getURI(), request.getPath());

        return chain.filter(exchange)
            .then(Mono.fromRunnable(() -> {

                ServerHttpResponse response = exchange.getResponse();
                long latency = System.currentTimeMillis() - startTime;

                log.info("<<<<< [Global Filter] Response: Status={}, latency={}ms",
                        response.getStatusCode(), latency);
            }));
    }

    @Override
    public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE;
    }
}
