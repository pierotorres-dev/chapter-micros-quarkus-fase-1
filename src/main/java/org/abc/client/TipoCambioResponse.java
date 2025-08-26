package org.abc.client;

public record TipoCambioResponse(
        Double compra,
        Double venta,
        Double sunat,
        String fecha
) {}
