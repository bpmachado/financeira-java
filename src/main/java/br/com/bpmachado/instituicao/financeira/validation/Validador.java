package br.com.bpmachado.instituicao.financeira.validation;

import br.com.bpmachado.instituicao.financeira.exceptions.CampoInvalidoException;
import br.com.bpmachado.instituicao.financeira.util.CpfCnpjValidator;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Validador {

    private static final CpfCnpjValidator validator = new CpfCnpjValidator();

    public static void validarCpfCnpj(String cpfCnpj) {
        if (!validator.isValidCpfCnpj(cpfCnpj)) {
            log.warn("CpfCnpj inválido");
            throw new CampoInvalidoException("CpfCnpj", "CPF ou CNPJ inválido");
        }
    }
}