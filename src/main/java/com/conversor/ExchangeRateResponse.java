package com.conversor;

import com.google.gson.annotations.SerializedName;

/**
 * Modelo para desserialização da resposta da ExchangeRate API com GSON.
 *
 * Exemplo de resposta JSON da API:
 * {
 *   "result": "success",
 *   "documentation": "https://www.exchangerate-api.com/docs",
 *   "terms_of_use": "https://www.exchangerate-api.com/terms",
 *   "time_last_update_unix": 1585267200,
 *   "time_last_update_utc": "Fri, 27 Mar 2020 00:00:00 +0000",
 *   "time_next_update_unix": 1585353700,
 *   "time_next_update_utc": "Sat, 28 Mar 2020 00:00:00 +0000",
 *   "base_code": "USD",
 *   "target_code": "BRL",
 *   "conversion_rate": 5.21
 * }
 */
public class ExchangeRateResponse {

    @SerializedName("result")
    private String result;

    @SerializedName("base_code")
    private String baseCode;

    @SerializedName("target_code")
    private String targetCode;

    @SerializedName("conversion_rate")
    private double conversionRate;

    @SerializedName("time_last_update_utc")
    private String timeLastUpdateUtc;

    // Getters
    public String getResult() {
        return result;
    }

    public String getBaseCode() {
        return baseCode;
    }

    public String getTargetCode() {
        return targetCode;
    }

    public double getConversionRate() {
        return conversionRate;
    }

    public String getTimeLastUpdateUtc() {
        return timeLastUpdateUtc;
    }

    @Override
    public String toString() {
        return "ExchangeRateResponse{" +
                "result='" + result + '\'' +
                ", baseCode='" + baseCode + '\'' +
                ", targetCode='" + targetCode + '\'' +
                ", conversionRate=" + conversionRate +
                '}';
    }
}
