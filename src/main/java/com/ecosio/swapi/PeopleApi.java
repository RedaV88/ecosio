package com.ecosio.swapi;

import com.ecosio.swapi.model.PeopleResponse;
import com.ecosio.swapi.model.Person;

public final class PeopleApi {

    private static final String PEOPLE_PATH = "people/";

    private final SwapiClient client;

    public PeopleApi() {
        this(new SwapiClient());
    }

    public PeopleApi(SwapiClient client) {
        this.client = client;
    }

    public PeopleResponse getPeople() {
        return client.get(PEOPLE_PATH, PeopleResponse.class);
    }

    public Person getPerson(int id) {
        if (id < 1) {
            throw new IllegalArgumentException("Person id must be positive");
        }
        return client.get(PEOPLE_PATH + id + "/", Person.class);
    }
}
