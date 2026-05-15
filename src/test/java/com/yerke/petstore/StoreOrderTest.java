package com.yerke.petstore;

import com.yerke.petstore.models.Order;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class StoreOrderTest extends BaseTest {
    private static final long PET_ID = 1001L;

    private Order buildOrder() {
        return Order.builder()
                .petId(PET_ID)
                .quantity(1)
                .status("placed")
                .complete(false)
                .build();
    }

    @Test(description = "Place order with valid data should return 200")
    public void givenValidOrder_whenPlaceOrder_thenStatusIs200() {
        Response response = storeEndpoints.placeOrder(buildOrder());
        assertEquals(response.statusCode(), 200);
    }

    @Test(description = "Place order with valid data should return correct fields")
    public void givenValidOrder_whenPlaceOrder_thenResponseMatchesInput() {
        Order created = storeEndpoints.placeOrder(buildOrder())
                .then()
                .statusCode(200)
                .extract()
                .as(Order.class);

        assertEquals(created.getPetId(), PET_ID);
        assertEquals(created.getStatus(), "placed");
        assertFalse(created.isComplete());

    }

    @Test(description = "Get order by valid id should return same order")
    public void givenPlacedOrder_whenGetById_thenReturnCorrectOrder() {
        Order placed = storeEndpoints.placeOrder(buildOrder())
                .then()
                .statusCode(200)
                .extract()
                .as(Order.class);

        Order fetched = storeEndpoints.getOrderById(placed.getId())
                .then()
                .statusCode(200)
                .extract()
                .as(Order.class);

        assertEquals(fetched.getId(), placed.getId());
        assertEquals(fetched.getPetId(), PET_ID);
    }


    @Test(description = "Delete order by valid id should return 200")
    public void givenPlacedOrder_whenDelete_thenStatusIs200() {
        Order placed = storeEndpoints.placeOrder(buildOrder())
                .then()
                .statusCode(200)
                .extract()
                .as(Order.class);

        Response response = storeEndpoints.deleteOrder(placed.getId());
        assertEquals(response.statusCode(), 200);
    }
}
