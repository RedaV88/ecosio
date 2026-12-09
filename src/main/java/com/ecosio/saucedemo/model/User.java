package com.ecosio.saucedemo.model;

import com.ecosio.config.Configuration;
import lombok.experimental.Accessors;
import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

@Getter
@Accessors(fluent = true)
@Builder
public final class User {

    @NonNull
    private final String username;
    @NonNull
    private final String password;

    public static User standard() {
        return User.builder()
                .username(Configuration.standardUsername())
                .password(Configuration.standardPassword())
                .build();
    }

    public static User lockedOut() {
        return User.builder()
                .username(Configuration.lockedOutUsername())
                .password(Configuration.lockedOutPassword())
                .build();
    }
}
