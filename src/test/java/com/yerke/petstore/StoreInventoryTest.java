package com.yerke.petstore;

import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.Map;

import static org.testng.Assert.*;

public class StoreInventoryTest extends BaseTest {

    private Map<String, Integer> getInventoryMap() {
        return storeEndpoints.getInventory()
                .then()
                .statusCode(200)
                .extract()
                .as(new TypeRef<Map<String, Integer>>() {});
    }

    @Test(description = "Get inventory should return 200")
    public void givenStoreEndpoint_whenGetInventory_thenStatusIs200() {
        Response response = storeEndpoints.getInventory();
        assertEquals(response.statusCode(), 200);
    }

    @Test(description = "Get inventory should return non-empty map")
    public void givenStoreEndpoint_whenGetInventory_thenResponseIsNotEmpty() {
        assertFalse(getInventoryMap().isEmpty(), "Expected at least one status in inventory");
    }

    @Test(description = "Get inventory should have non-negative counts")
    public void givenStoreEndpoint_whenGetInventory_thenCountsAreNonNegative() {
        getInventoryMap().forEach((status, count) ->
                assertTrue(count >= 0, "Negatiev count for status: " + status)
        );
    }
}