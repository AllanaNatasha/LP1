package org.example;

public class ConfigBD {

    private final String usuario = "a.n4tasha";
    private final String senha = "strawberry";

    public String getUrl() {
        return "jdbc:mysql://localhost:3306/bd_atv_final?user=" + usuario + "&password=" + senha
                + "&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    }
}
