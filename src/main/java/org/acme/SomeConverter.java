package org.acme;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class SomeConverter {

    public String convertName(String name) {
        return name.toUpperCase();
    }

    public String convertLastname(String v) {
        return v.toUpperCase();
    }
    public String convertAddress(String i) {
        return i.toUpperCase();
    }
}
