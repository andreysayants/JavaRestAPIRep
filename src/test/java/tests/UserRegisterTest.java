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
@Feature("Регистрация")
public class UserRegisterTest extends BaseTestCase {
    ApiCoreRequests apiCoreRequests = new ApiCoreRequests();

    @Test 
    @DisplayName ("Регистрация пользователя с уже зарегестрированным email")
    @Description ("Проверяем, что приходит сообщение об ошибке с кодом 400 при попытке регистрации пользователя с существующим email")
    public void testCreateUserWithExistinEmail(){
        String email = Config.USER_EMAIL;

        Map<String, String> userData = new HashMap<>();
        userData.put("email", email);
        userData = DataGenerator.getRegistrationData(userData);

        Response responseCreateAuth = apiCoreRequests
            .makePostRequest(Config.BASE_URL,
            userData);

        Assertions.assertResponseCodeEquals(responseCreateAuth, 400);
        Assertions.assertResponseTextEquals(responseCreateAuth, "Users with email '" + email + "' already exists");

    }

    @Test 
    @Tag("smoke")
    @DisplayName ("Успешная регистрация пользователя")
    @Description ("Проверяем, что приходит код 200 и поле id в Json при успешной регистрации пользователя")
    public void testCreateUserSuccessfully(){
        Map<String, String> userData = DataGenerator.getRegistrationData();

        Response responseCreateAuth = apiCoreRequests
            .makePostRequest(Config.BASE_URL,
            userData);

        Assertions.assertResponseCodeEquals(responseCreateAuth, 200);    
        Assertions.assertJsonHasField(responseCreateAuth, "id");
    }
}
