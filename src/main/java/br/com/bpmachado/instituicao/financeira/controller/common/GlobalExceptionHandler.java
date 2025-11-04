package br.com.bpmachado.instituicao.financeira.controller.common;

import br.com.bpmachado.instituicao.financeira.controller.dto.ErroCampo;
import br.com.bpmachado.instituicao.financeira.controller.dto.ErroRespota;
import br.com.bpmachado.instituicao.financeira.exceptions.CampoInvalidoException;
import br.com.bpmachado.instituicao.financeira.exceptions.OperacaoNaoPermitidaException;
import br.com.bpmachado.instituicao.financeira.exceptions.RegistroDuplicadoException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public ErroRespota handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        log.warn("Erro de validação: {}", e.getMessage());

        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();

        List<ErroCampo> erroCampo = fieldErrors
                .stream()
                .map(fe -> new ErroCampo(fe.getField(), fe.getDefaultMessage()))
                .toList();

        return new ErroRespota(HttpStatus.UNPROCESSABLE_ENTITY.value(), "Erro de validação", erroCampo);
    }

    @ExceptionHandler(RegistroDuplicadoException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErroRespota handleRegistroDuplicadoException(RegistroDuplicadoException e) {
        log.warn("Registro duplicado: {}", e.getMessage());
        return ErroRespota.conflito(e.getMessage());
    }

    @ExceptionHandler(OperacaoNaoPermitidaException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroRespota handleOperacaoNaoPermitida(OperacaoNaoPermitidaException e) {
        log.warn("Operação não permitida: {}", e.getMessage());
        return ErroRespota.respotaPadrao(e.getMessage());
    }

    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ErroRespota handleAccessDeniedException(AccessDeniedException e) {
        log.warn("Acesso negado: {}", e.getMessage());
        return new ErroRespota(HttpStatus.FORBIDDEN.value(),
                "Acesso negado",
                List.of());
    }

    @ExceptionHandler(CampoInvalidoException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public ErroRespota handleCampoInvalidoException(CampoInvalidoException e) {
        log.warn("Campo inválido: {} - campo: {}", e.getMessage(), e.getCampo());
        return new ErroRespota(HttpStatus.UNPROCESSABLE_ENTITY.value(),
                "Erro de validação",
                List.of(new ErroCampo(e.getCampo(), e.getMessage())));
    }

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErroRespota handleErrosNaoTratados(RuntimeException e) {
        log.error("Erro inesperado: {}", e.getMessage(), e);
        return new ErroRespota(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Ocorreu um erro inesperado, entre em contato com o administrador!",
                List.of());
    }

    @ExceptionHandler(ChangeSetPersister.NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErroRespota handleNotFoundException(ChangeSetPersister.NotFoundException e) {
        log.warn("O recurso não foi encontrado");

        return new ErroRespota(HttpStatus.NOT_FOUND.value(),
                "O recurso não foi encontrado",
                List.of());
    }

}