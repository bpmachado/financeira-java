package br.com.bpmachado.instituicao.financeira.exceptions;

public class RegistroDuplicadoException extends RuntimeException {
    public RegistroDuplicadoException(String mensage) {
        super(mensage);
    }
}
