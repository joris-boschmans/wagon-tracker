package dev.joris;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.is;
import static org.jboss.resteasy.reactive.RestResponse.StatusCode.BAD_REQUEST;
import static org.jboss.resteasy.reactive.RestResponse.StatusCode.CREATED;
import static org.jboss.resteasy.reactive.RestResponse.StatusCode.OK;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
class WagonPositionResourceTest {

    @Test
    void reportedPositionCanBeReadBack() {
        given()
                .contentType(JSON)
                .body("""
                        {
                          "wagonId": "W-1",
                          "latitude": 61.78,
                          "longitude": 28.37,
                          "recordedAt": "2026-12-22T08:00:00Z"
                        }""")
                .when().post("/positions")
                .then().statusCode(CREATED);

        given()
                .when().get("/positions/W-1")
                .then()
                .statusCode(OK)
                .body("wagonId", is("W-1"))
                .body("latitude", is(61.78f));
    }

    @Test
    void newerReportReplacesOlderOne() {
        given()
                .contentType(JSON)
                .body("""
                        {
                          "wagonId": "W-2",
                          "latitude": 61.78,
                          "longitude": 28.37,
                          "recordedAt": "2026-12-22T08:00:00Z"
                        }""")
                .when().post("/positions")
                .then().statusCode(CREATED);

        given()
                .contentType(JSON)
                .body("""
                        {
                          "wagonId": "W-2",
                          "latitude": 62.5,
                          "longitude": 28.37,
                          "recordedAt": "2026-12-22T09:00:00Z"
                        }""")
                .when().post("/positions")
                .then().statusCode(CREATED);

        given()
                .when().get("/positions/W-2")
                .then()
                .statusCode(OK)
                .body("latitude", is(62.5f));
    }

    @Test
    void lateReportDoesNotReplaceNewerOne() {
        given()
                .contentType(JSON)
                .body("""
                        {
                          "wagonId": "W-3",
                          "latitude": 62.5,
                          "longitude": 28.37,
                          "recordedAt": "2026-12-22T09:00:00Z"
                        }""")
                .when().post("/positions")
                .then().statusCode(CREATED);

        given()
                .contentType(JSON)
                .body("""
                        {
                          "wagonId": "W-3",
                          "latitude": 61.78,
                          "longitude": 28.37,
                          "recordedAt": "2026-12-22T08:00:00Z"
                        }""")
                .when().post("/positions")
                .then().statusCode(CREATED);

        given()
                .when().get("/positions/W-3")
                .then()
                .statusCode(OK)
                .body("latitude", is(62.5f));
    }

    @Test
    void unknownWagonGivesNotFound() {
        given()
                .when().get("/positions/W-99")
                .then().statusCode(404);
    }

    @Test
    void missingWagonIdIsRejected() {
        given()
                .contentType(JSON)
                .body("""
                        {
                          "latitude": 61.78,
                          "longitude": 28.37,
                          "recordedAt": "2026-12-22T08:00:00Z"
                        }""")
                .when().post("/positions")
                .then().statusCode(BAD_REQUEST);
    }

    @Test
    void missingBodyIsRejected() {
        given()
                .contentType(JSON)
                .when().post("/positions")
                .then().statusCode(BAD_REQUEST);
    }
}