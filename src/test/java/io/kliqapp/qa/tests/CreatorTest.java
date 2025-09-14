package io.kliqapp.qa.tests;

import io.kliqapp.qa.config.ConfigManager;
import io.kliqapp.qa.core.ApiClient;
import io.kliqapp.qa.utils.RandomData;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.Assert;

import java.util.HashMap;
import java.util.Map;

public class CreatorTest {
    
    private ApiClient apiClient;
    //need to make baseUrl from properties file
    private String baseUrl = ConfigManager.get("baseUrl");
   // private String baseUrl = "https://sandboxbackend.kliqapp.io";
    
    @BeforeClass
    public void setUp() {
        apiClient = new ApiClient(baseUrl);
        System.out.println("🚀 Starting Creator Registration Test");
        System.out.println("=====================================");
    }
    
    @Test(description = "Register Creator Account with Random Data")
    public void testCreatorRegistration() {
        // Generate random data for creator
        String name = RandomData.generateCreatorName();
        String email = RandomData.generateCreatorEmail();
        String phone = RandomData.generatePhoneNumber();
        String password = RandomData.getDefaultPassword();
        String socialAccountType = RandomData.generateSocialAccountType();
        String socialAccountUrl = RandomData.generateSocialAccountUrl(socialAccountType);
        
        // Prepare request payload
        Map<String, Object> payload = new HashMap<>();
        payload.put("name", name);
        payload.put("email", email);
        payload.put("phone", phone);
        payload.put("password", password);
        payload.put("social_account_type", socialAccountType);
        payload.put("social_account_url", socialAccountUrl);
        payload.put("type", "creator");
        
        // Print test data
        System.out.println("📝 Test Data Generated:");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Social Type: " + socialAccountType);
        System.out.println("Social URL: " + socialAccountUrl);
        System.out.println("Type: creator");
        System.out.println("");
        
        // Make API call
        System.out.println("🌐 Making API Call to: " + baseUrl + "/api/v1/auth/register/");
        Response response = apiClient.post("/api/v1/auth/register/", payload);
        
        // Print response details
        System.out.println("📊 Response Details:");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody().asString());
        System.out.println("");
        
        // Verify response
        if (response.getStatusCode() == 201) {
            System.out.println("✅ Creator registration successful!");
            Assert.assertEquals(response.getStatusCode(), 201, "Registration should be successful");
        } else {
            System.out.println("❌ Creator registration failed!");
            System.out.println("Error details: " + response.getBody().asString());
            Assert.fail("Creator registration failed with status: " + response.getStatusCode());
        }
        
        Assert.assertNotNull(response.getBody().asString(), "Response body should not be null");
    }
    
    @Test(description = "Test Creator Registration with Invalid Email")
    public void testCreatorRegistrationWithInvalidEmail() {
        System.out.println("🧪 Testing Creator Registration with Invalid Email");
        System.out.println("=================================================");
        
        // Test with invalid email format
        Map<String, Object> payload = new HashMap<>();
        payload.put("name", RandomData.generateCreatorName());
        payload.put("email", "invalid-email-format");
        payload.put("phone", RandomData.generatePhoneNumber());
        payload.put("password", RandomData.getDefaultPassword());
        payload.put("social_account_type", RandomData.generateSocialAccountType());
        payload.put("social_account_url", RandomData.generateSocialAccountUrl("facebook"));
        payload.put("type", "creator");
        
        Response response = apiClient.post("/api/v1/auth/register/", payload);
        
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response: " + response.getBody().asString());
        
        // Should return error status for invalid data
        Assert.assertTrue(response.getStatusCode() >= 400, "Should return error for invalid email");
        System.out.println("✅ Invalid email test passed - API correctly rejected invalid data");
    }
}
