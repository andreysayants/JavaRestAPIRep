package tests;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import lib.ApiCoreRequests;
import lib.Assertions;
import lib.BaseTestCase;
import lib.DataGenerator;
import lib.Config;

@Epic("Авторизационные тесты")
@Feature("Редактирование")
public class UserEditTest extends BaseTestCase {
    private final ApiCoreRequests apiCoreRequests = new ApiCoreRequests();

    @Test 
    @Tag("smoke")
    @DisplayName ("Изменение пользователя")
    @Description ("Изменение имени пользователя на новое после создания пользователя")
    public void testEditJustCreatedUser(){
        //GENERATE USER
        Map<String, String> userData = DataGenerator.getRegistrationData();
  
        String userId = this.getStringFromJson(apiCoreRequests
            .makePostRequest(Config.BASE_URL, userData), "id"); 
            
        
        //LOGIN
        Map<String, String> authData = new HashMap<>();
        authData.put("email", userData.get("email"));
        authData.put("password", userData.get("password"));
         
        Response responseGetAuth = apiCoreRequests
            .makePostRequest(Config.BASE_URL + "login", authData);

        //EDIT
        String newName = "Changed Name";
        Map<String, String> editData = new HashMap<>();
        editData.put("firstName", newName);

        Response responseEditUser = apiCoreRequests
        .makePutRequest(
            Config.BASE_URL + userId,
            editData, 
            this.getHeader(responseGetAuth, "x-csrf-token"),
            this.getCookie(responseGetAuth, "auth_sid"));

        //GET 
        Response responseUserData = apiCoreRequests
            .makeGetRequest(Config.BASE_URL + userId,
             this.getHeader(responseGetAuth, "x-csrf-token"),
             this.getCookie(responseGetAuth, "auth_sid"));

        Assertions.assertJsonByName(responseUserData, "firstName", newName);

    }

}
