package com.nttdata.retotecnico.model;

import java.util.List;

public record RandomUserResponse(List<Result> results) {
    public record Result(Name name, String gender, Location location, String email, Dob dob, Picture picture) {}
    public record Name(String title, String first, String last) {}
    public record Location(String country) {}
    public record Dob(String date) {}
    public record Picture(String large) {}
}
