package com.ecosio.swapi;

import com.ecosio.swapi.model.PeopleResponse;
import com.ecosio.swapi.model.Person;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

@Tag("api")
@DisplayName("Star Wars people API")
public final class PeopleApiTest {

    private final PeopleApi peopleApi = new PeopleApi();

    private static Stream<ExpectedPage> firstPageCases() {
        return Stream.of(new ExpectedPage(82, 10, "/api/people/",
                "Luke Skywalker", "https://swapi.dev/api/people/1/"));
    }

    private static Stream<Arguments> personCases() {
        return Stream.of(
                Arguments.of(1, new ExpectedPerson("Luke Skywalker", "172", "77", "blond", "fair", "blue",
                        "19BBY", "male", "https://swapi.dev/api/planets/1/", 4, 2, "https://swapi.dev/api/people/1/")),
                Arguments.of(4, new ExpectedPerson("Darth Vader", "202", "136", "none", "white", "yellow",
                        "41.9BBY", "male", "https://swapi.dev/api/planets/1/", 4, 1, "https://swapi.dev/api/people/4/"))
        );
    }

    private record ExpectedPage(int totalPeople, int pageSize, String peoplePath,
                                String firstPersonName, String firstPersonUrl) {}

    private record ExpectedPerson(String name, String height, String mass, String hairColor, String skinColor,
                                  String eyeColor, String birthYear, String gender, String homeworldUrl,
                                  int filmCount, int starshipCount, String personUrl) {}

    @ParameterizedTest(name = "GET /api/people/")
    @MethodSource("firstPageCases")
    @DisplayName("The people list returns the first page of characters")
    void listsPeople(ExpectedPage expected) {
        PeopleResponse page = peopleApi.getPeople();

        assertSoftly(softly -> {
            softly.assertThat(page.getCount())
                    .as("people count")
                    .isEqualTo(expected.totalPeople());
            softly.assertThat(page.getPrevious())
                    .as("no previous page")
                    .isNull();
            softly.assertThat(page.getNext())
                    .as("next page link")
                    .contains(expected.peoplePath());
            softly.assertThat(page.getResults())
                    .as("page size")
                    .hasSize(expected.pageSize());
            softly.assertThat(page.getResults())
                    .as("people on the page")
                    .allSatisfy(person -> {
                        softly.assertThat(person.getName())
                                .as("person name")
                                .isNotBlank();
                        softly.assertThat(person.getUrl())
                                .as("person url")
                                .contains(expected.peoplePath());
                    });
            softly.assertThat(page.getResults())
                    .as("results present")
                    .isNotEmpty();
            if (!page.getResults().isEmpty()) {
                softly.assertThat(page.getResults().get(0).getName())
                        .as("first person")
                        .isEqualTo(expected.firstPersonName());
                softly.assertThat(page.getResults().get(0).getUrl())
                        .as("first person url")
                        .isEqualTo(expected.firstPersonUrl());
            }
        });
    }

    @ParameterizedTest(name = "GET /api/people/{0}/")
    @MethodSource("personCases")
    @DisplayName("A single person can be loaded by id")
    void returnsPersonById(int personId, ExpectedPerson expected) {
        Person person = peopleApi.getPerson(personId);

        assertSoftly(softly -> {
            softly.assertThat(person.getName())
                    .as("name")
                    .isEqualTo(expected.name());
            softly.assertThat(person.getHeight())
                    .as("height")
                    .isEqualTo(expected.height());
            softly.assertThat(person.getMass())
                    .as("mass")
                    .isEqualTo(expected.mass());
            softly.assertThat(person.getHairColor())
                    .as("hair color")
                    .isEqualTo(expected.hairColor());
            softly.assertThat(person.getSkinColor())
                    .as("skin color")
                    .isEqualTo(expected.skinColor());
            softly.assertThat(person.getEyeColor())
                    .as("eye color")
                    .isEqualTo(expected.eyeColor());
            softly.assertThat(person.getBirthYear())
                    .as("birth year")
                    .isEqualTo(expected.birthYear());
            softly.assertThat(person.getGender())
                    .as("gender")
                    .isEqualTo(expected.gender());
            softly.assertThat(person.getHomeworld())
                    .as("homeworld")
                    .isEqualTo(expected.homeworldUrl());
            softly.assertThat(person.getFilms())
                    .as("films")
                    .hasSize(expected.filmCount());
            softly.assertThat(person.getStarships())
                    .as("starships")
                    .hasSize(expected.starshipCount());
            softly.assertThat(person.getUrl())
                    .as("url")
                    .isEqualTo(expected.personUrl());
        });
    }
}
