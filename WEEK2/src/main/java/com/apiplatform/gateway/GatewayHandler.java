package com.apiplatform.gateway;

public abstract class GatewayHandler {

    private GatewayHandler next;

    public GatewayHandler setNext(GatewayHandler next) {
        this.next = next;
        return next;
    }

    public final GatewayResponse handle(GatewayRequest request) {
        GatewayResponse response = process(request);
        if (response != null) {
            return response;
        }
        if (next != null) {
            return next.handle(request);
        }
        return GatewayResponse.error(500, "No handler could process the request");
    }

    /**
     * Process the request at this handler's responsibility.
     *
     * @return a GatewayResponse to short-circuit the chain, or null to pass to the next handler
     */
    protected abstract GatewayResponse process(GatewayRequest request);
}
