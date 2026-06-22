package com.streamscollectorsoptional.mastery.domain;

import java.util.Optional;

public record User(
        int id,
        String username,
        Optional<Address> address
) {
}
