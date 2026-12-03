package br.com.amapadigital.gerenciador.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

/** Privilegios explicitos, sem depender do nivel ambiguo do sistema PHP. */
@Component
public class AccessPolicy {
    private final Set<String> admins;
    private final Set<String> editors;
    public AccessPolicy(@Value("${app.security.admin-logins:}") String admins,
                        @Value("${app.security.editor-logins:}") String editors) {
        this.admins = parse(admins); this.editors = parse(editors);
    }
    private Set<String> parse(String values) {
        return Arrays.stream(values.split(",")).map(String::trim).filter(v -> !v.isEmpty()).collect(Collectors.toUnmodifiableSet());
    }
    public String role(String login) {
        if (admins.contains(login)) return "ADMIN";
        if (editors.contains(login)) return "EDITOR";
        return "READER";
    }
}
