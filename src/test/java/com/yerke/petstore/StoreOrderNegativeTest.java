package com.yerke.petstore;

import com.yerke.petstore.models.ApiErrorResponse;
import com.yerke.petstore.models.Order;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class StoreOrderNegativeTest extends BaseTest {

    private static final long PET_ID = 1001L;
    private static final long INVALID_PET_ID = 999999999;


    @Test(description = "Get order with non-existent id should return 404")
    public void givenNonExistentId_whenGetOrder_thenReturn404() {
        ApiErrorResponse response = storeEndpoints.getOrderById(INVALID_PET_ID)
                        .then().statusCode(404).extract().as(ApiErrorResponse.class);

        assertNotNull(response.getMessage());
    }

    @Test(description = "Get order after deletion should return 404")
    public void givenDeletedOrder_whenGetById_thenReturn404() {
        Order placed = storeEndpoints.placeOrder(Order.builder()
                        .petId(PET_ID)
                        .quantity(1)
                        .status("placed")
                        .complete(false)
                        .build())
                .then()
                .statusCode(200)
                .extract()
                .as(Order.class);

        storeEndpoints.deleteOrder(placed.getId());

        ApiErrorResponse error = storeEndpoints.getOrderById(placed.getId())
                .then()
                .statusCode(404)
                .extract()
                .as(ApiErrorResponse.class);

        assertNotNull(error.getMessage());
    }

    @Test(description = "Get order with negatiev id should return 404")
    public void givenNegativeId_whenGetOrder_thenReturn404() {
        ApiErrorResponse error = storeEndpoints.getOrderById(-1)
                .then()
                .statusCode(404)
                .extract()
                .as(ApiErrorResponse.class);
        assertNotNull(error.getMessage());
    }
}
