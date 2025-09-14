//import org.springframework.cloud.gateway.filter.GatewayFilterChain;
//import org.springframework.cloud.gateway.filter.GlobalFilter;
//import org.springframework.core.Ordered;
//import org.springframework.http.server.reactive.ServerHttpRequest;
//import org.springframework.security.core.context.ReactiveSecurityContextHolder;
//import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
//import org.springframework.stereotype.Component;
//import reactor.core.publisher.Mono;
//
//@Component
//public class AddUserHeadersGlobalFilter implements GlobalFilter, Ordered {
//
//    @Override
//    public Mono<Void> filter(org.springframework.web.server.ServerWebExchange exchange, GatewayFilterChain chain) {
//        return ReactiveSecurityContextHolder.getContext()
//                .map(ctx -> ctx.getAuthentication())
//                .cast(JwtAuthenticationToken.class)
//                .defaultIfEmpty(null)
//                .flatMap(jwtAuth -> {
//                    if (jwtAuth != null) {
//                        String username = jwtAuth.getToken().getClaimAsString("preferred_username");
//                        String email = jwtAuth.getToken().getClaimAsString("email");
//
//                        ServerHttpRequest request = exchange.getRequest().mutate()
//                                .header("X-User", username)
//                                .header("X-Email", email)
//                                .build();
//
//                        return chain.filter(exchange.mutate().request(request).build());
//                    }
//                    return chain.filter(exchange);
//                });
//    }
//
//    @Override
//    public int getOrder() {
//        return -1; // high precedence
//    }
//}
