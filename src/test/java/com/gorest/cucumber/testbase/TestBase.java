package com.gorest.cucumber.testbase;

import com.gorest.Constants.Path;
import io.restassured.RestAssured;
import org.junit.BeforeClass;


/**
     * Created by Jay
     */
    public class TestBase {
        @BeforeClass
        public static void setUp() {
            RestAssured.baseURI="https://gorest.co.in";
            RestAssured.basePath= Path.USER;
        }
    }



