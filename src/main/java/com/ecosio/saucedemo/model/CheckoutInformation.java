package com.ecosio.saucedemo.model;

import lombok.experimental.Accessors;
import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

@Getter
@Accessors(fluent = true)
@Builder
public final class CheckoutInformation {

    @NonNull
    private final String firstName;
    @NonNull
    private final String lastName;
    @NonNull
    private final String postalCode;
}
