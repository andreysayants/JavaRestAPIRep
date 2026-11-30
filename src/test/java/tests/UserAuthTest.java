package tests;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import lib.ApiCoreRequests;
import lib.Assertions;
import lib.BaseTestCase;
import lib.Config;


@Epic("Авторизационные тесты")
@Feature("Логин")
public class UserAuthTest extends BaseTestCase {

    String cookie;
    String header;
    int userIdOnAuth;
    private final ApiCoreRequests apiCoreRequests = new ApiCoreRequests();

    @BeforeEach 
    public void loginUser(){
        Map<String, String> authData = new HashMap<>();
        authData.put("email", Config.USER_EMAIL);
        authData.put("password", Config.USER_PASSWORD);

        Response responseGetAuth = apiCoreRequests.makePostRequest(Config.BASE_URL + "login", authData);

        this.cookie = this.getCookie(responseGetAuth, "auth_sid");
        this.header = this.getHeader(responseGetAuth, "x-csrf-token");
        this.userIdOnAuth = this.getIntFromJson(responseGetAuth, "user_id");
    }

    @Test 
    @Tag("smoke")
    @DisplayName ("Логин успешный")
    @Description ("Успешный логин пользователя с email и password")
    public void testPositiveAuthUser(){

        Response responseCheckAuth = apiCoreRequests
            .makeGetRequest(
                Config.BASE_URL + "auth", 
                this.header, 
                this.cookie);

        Assertions.assertJsonByName(responseCheckAuth, "user_id", this.userIdOnAuth);
    }

    
    @Tag("smoke")
    @DisplayName ("Логин не успешный")
    @Description ("Не успешный логин пользователя без cookie или headers")
    @ParameterizedTest 
    @ValueSource (strings = {"cookie", "headers"})
    public void testNegativeAuthUser(String condition){
        
        if (condition.equals("cookie")) {
            Response responseForCheck = apiCoreRequests.makeGetRequestWithCookie(
                Config.BASE_URL + "auth", 
                this.cookie);
            Assertions.assertJsonByName(responseForCheck, "user_id", 0);
        } else if (condition.equals("headers")){
            Response responseForCheck = apiCoreRequests.makeGetRequestWithToken(
                Config.BASE_URL + "auth",
                this.header);
            Assertions.assertJsonByName(responseForCheck, "user_id", 0);    
        } else {
            throw new IllegalArgumentException("Condition value is unknown: " + condition);
        }
    }
}
