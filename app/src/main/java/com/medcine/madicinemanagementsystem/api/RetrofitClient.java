package com.medcine.madicinemanagementsystem.api;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    private static Retrofit retrofit = null;
    private static String currentBaseUrl = "https://65a01234567890abcdef.mockapi.io/api/";

    public static MedicineApiService getApiService(String baseUrl) {
        if (baseUrl == null || baseUrl.isEmpty()) {
            baseUrl = currentBaseUrl;
        }
        if (retrofit == null || !currentBaseUrl.equals(baseUrl)) {
            currentBaseUrl = baseUrl;
            if (!currentBaseUrl.endsWith("/")) {
                currentBaseUrl += "/";
            }
            retrofit = new Retrofit.Builder()
                    .baseUrl(currentBaseUrl)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit.create(MedicineApiService.class);
    }
}
