package com.aula2.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestController
public class Atividade1Controller {

    // Saudação
    @GetMapping("/saudacao/{nome}")
    public String saudacao(@PathVariable String nome){
        return "Olá, " + nome + "! Bem-vindo(a)!";
    }

    // Soma
    @GetMapping("/soma/{numero1}/{numero2}")
    public Double soma(@PathVariable Double numero1, @PathVariable Double numero2){
        return numero1 + numero2;
    }

    // Info Sistema
    @GetMapping("/info")
    public String infoSistema() {
        String nomeAplicacao = "DemoApplication";
        String versaoJava = System.getProperty("java.version");
        String dataHoraAtual = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:sc"));

        return String.format("Aplicação: %s<br>Versão do Java: %s<br>Data e Hora: %s<br>Status: A aplicação está funcionando perfeitamente!", nomeAplicacao, versaoJava, dataHoraAtual);
    }

    @GetMapping("/contador/{palavra}")
    public String contarCaracteres(@PathVariable String palavra){
        return "A palavra '" + palavra + "' possui " + palavra.length() + " caracteres.";
    }
}
