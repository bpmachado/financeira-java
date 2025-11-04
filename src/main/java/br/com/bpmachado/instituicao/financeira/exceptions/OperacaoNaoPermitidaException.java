package br.com.bpmachado.instituicao.financeira.exceptions;

public class OperacaoNaoPermitidaException extends RuntimeException{
    public OperacaoNaoPermitidaException(String mensage){
        super(mensage);
    }
}
