package com.yerke.petstore.endpoints;

import com.yerke.petstore.models.Order;
import com.yerke.petstore.utils.EnvConfig;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class StoreEndpoints {
    private final RequestSpecification baseSpec;
    private static final String INVENTORY = "/store/inventory";
    private static final String ORDER = "/store/order";
    private static final String ORDER_BY_ID = "/store/order/{orderId}";

    public StoreEndpoints() {
        this.baseSpec = given()
                .baseUri(EnvConfig.getBaseUrl())
                .basePath("/v2")
                .contentType("application/json")
                .log().ifValidationFails();
    }

    public Response getInventory() {
        return given(baseSpec)
                .when()
                .get(INVENTORY);
    }

    public Response placeOrder(Order order) {
        return given(baseSpec)
                .body(order)
                .when()
                .post(ORDER);
    }

    public Response getOrderById(long orderId) {
        return given(baseSpec)
                .pathParam("orderId", orderId)
                .when()
                .get(ORDER_BY_ID);
    }

    public Response deleteOrder(long orderId) {
        return given(baseSpec)
                .pathParam("orderId", orderId)
                .when()
                .delete(ORDER_BY_ID);
    }
}
