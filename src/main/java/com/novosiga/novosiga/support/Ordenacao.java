package com.novosiga.novosiga.support;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Set;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Predicate;

import org.springframework.data.domain.Sort;

public final class Ordenacao {

    private Ordenacao() {
    }

    public static String texto(String valor) {
        return valor == null ? "" : valor.trim();
    }

    public static String textoBusca(String valor) {
        return texto(valor).toLowerCase()
                .replace("\\", "\\\\")
                .replace("%", "\\%")
                .replace("_", "\\_");
    }

    public static Integer inteiro(String valor) {
        String texto = texto(valor);
        if (texto.isEmpty()) {
            return null;
        }
        try {
            return Integer.valueOf(texto);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    public static LocalDate data(String valor) {
        String texto = texto(valor);
        if (texto.isEmpty()) {
            return null;
        }
        try {
            return LocalDate.parse(texto);
        } catch (DateTimeParseException ex) {
            return null;
        }
    }

    public static String campo(String campo, String padrao, Set<String> permitidos) {
        if (campo != null && permitidos.contains(campo)) {
            return campo;
        }
        return padrao;
    }

    public static String direcao(String dir, String padrao) {
        if (dir == null || dir.isBlank()) {
            return "desc".equalsIgnoreCase(padrao) ? "desc" : "asc";
        }
        return "desc".equalsIgnoreCase(dir) ? "desc" : "asc";
    }

    public static Sort sort(String campo, String dir, Set<String> camposTexto) {
        Sort.Order ordem = "desc".equals(dir) ? Sort.Order.desc(campo) : Sort.Order.asc(campo);
        if (camposTexto.contains(campo)) {
            ordem = ordem.ignoreCase();
        }
        return Sort.by(ordem);
    }

    public static Predicate contem(CriteriaBuilder cb, Expression<String> campo, String termo) {
        return cb.like(cb.lower(cb.coalesce(campo, "")), "%" + termo + "%", '\\');
    }
}
