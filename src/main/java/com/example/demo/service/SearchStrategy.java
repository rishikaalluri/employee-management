package com.example.demo.service;

public enum SearchStrategy {
    JPA_SPEC,
    HQL,
    NATIVE_SQL;

    public static SearchStrategy fromString(String value) {
        if (value == null) {
            return JPA_SPEC;
        }
        switch (value.toLowerCase()) {
            case "jpa":
            case "jpa_spec":
            case "spec":
                return JPA_SPEC;
            case "hql":
                return HQL;
            case "native":
            case "sql":
            case "native_sql":
                return NATIVE_SQL;
            default:
                return JPA_SPEC;
        }
    }
}
