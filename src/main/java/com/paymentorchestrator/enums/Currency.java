package com.paymentorchestrator.enums;

public enum Currency {
    USD("USD", "$", 2),
    EUR("EUR", "€", 2),
    GBP("GBP", "£", 2),
    JPY("JPY", "¥", 0),
    CAD("CAD", "C$", 2),
    AUD("AUD", "A$", 2);

    private final String code;
    private final String symbol;
    private final int decimalPlaces;

    Currency(String code, String symbol, int decimalPlaces) {
        this.code = code;
        this.symbol = symbol;
        this.decimalPlaces = decimalPlaces;
    }

    public String getCode() { return code; }
    public String getSymbol() { return symbol; }
    public int getDecimalPlaces() { return decimalPlaces; }
}
