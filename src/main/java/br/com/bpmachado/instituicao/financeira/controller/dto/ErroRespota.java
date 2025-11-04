package br.com.bpmachado.instituicao.financeira.controller.dto;

import org.springframework.http.HttpStatus;

import java.util.List;

public record ErroRespota(int status, String mensagem, List<ErroCampo> error) {

    public static ErroRespota respotaPadrao(String mensagem){
        return new ErroRespota(HttpStatus.BAD_REQUEST.value(), mensagem, List.of());
    }

    public static ErroRespota conflito(String mensagem){
        return new ErroRespota(HttpStatus.CONFLICT.value(), mensagem, List.of());
    }
}
