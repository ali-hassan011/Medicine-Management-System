package com.medcine.madicinemanagementsystem.api;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface MedicineApiService {
    @GET("medicines")
    Call<List<MedicineApiModel>> getMedicines();

    @POST("medicines")
    Call<MedicineApiModel> addMedicine(@Body MedicineApiModel medicine);

    @PUT("medicines/{id}")
    Call<MedicineApiModel> updateMedicine(@Path("id") String id, @Body MedicineApiModel medicine);

    @DELETE("medicines/{id}")
    Call<Void> deleteMedicine(@Path("id") String id);
}
