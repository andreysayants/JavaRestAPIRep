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
import lib.Config;

@Epic("Авторизационные тесты")
@Feature("Доступы")
public class UserGetTest extends BaseTestCase {
    ApiCoreRequests apiCoreRequests = new ApiCoreRequests();

    @Test 
    @DisplayName ("Проверка полей для не авторизованного пользователя")
    @Description ("Проверяем, что для не авторизованного пользователя выводится только username и не выводится firstname, lastname и email")
    public void testGetUserDataNotAuth(){

        Response responseUserData = apiCoreRequests
            .makeGetRequestWithoutTokenCookie(Config.BASE_URL + "2");

        Assertions.assertJsonHasField(responseUserData, "username");
        Assertions.assertJsonHasNotField(responseUserData, "firstname");
        Assertions.assertJsonHasNotField(responseUserData, "lastname");
        Assertions.assertJsonHasNotField(responseUserData, "email");
    }

    @Test 
    @Tag("smoke")
    @DisplayName ("Проверка полей для авторизированного пользователя")
    @Description ("Проверяем, что для авторизованного пользователя выводится username, firstname, lastname и email")
    public void testGetUserDetailsAuthAsSameUser(){
        Map<String, String> authData = new HashMap<>();
        authData.put("email", Config.USER_EMAIL);
        authData.put("password", Config.USER_PASSWORD);

        Response responseGetAuth = apiCoreRequests
            .makePostRequest(Config.BASE_URL + "login", authData);

        String header = this.getHeader(responseGetAuth, "x-csrf-token");    
        String cookie = this.getCookie(responseGetAuth, "auth_sid");    

        Response responseUserData = apiCoreRequests
            .makeGetRequest(
                Config.BASE_URL + "2",
                header, cookie);

        String[] expectedFields = {"username", "firstName", "lastName", "email"};
        Assertions.assertJsonHasFields(responseUserData, expectedFields);
    }
}
