package com.yerke.petstore;
import com.yerke.petstore.endpoints.StoreEndpoints;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    protected StoreEndpoints storeEndpoints;
    @BeforeClass
    public void setup(){
        storeEndpoints = new StoreEndpoints();
    }
}
