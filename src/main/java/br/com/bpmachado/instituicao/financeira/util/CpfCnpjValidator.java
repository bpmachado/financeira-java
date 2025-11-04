package br.com.bpmachado.instituicao.financeira.util;

import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

@Component
public class CpfCnpjValidator {

    public boolean isValidCpfCnpj(String value) {
        if (value == null || value.trim().isEmpty()) return false;

        String digits = value.replaceAll("\\D", "");

        if (digits.length() == 11) {
            return isValidCpf(digits);
        } else if (digits.length() == 14) {
            return isValidCnpj(digits);
        }

        return false;
    }

    private boolean isValidCpf(String cpf) {
        if (cpf.matches("(\\d)\\1{10}")) return false;

        int sum1 = 0, sum2 = 0;
        for (int i = 0; i < 9; i++) {
            int digit = cpf.charAt(i) - '0';
            sum1 += digit * (10 - i);
            sum2 += digit * (11 - i);
        }

        int check1 = (sum1 * 10) % 11;
        check1 = (check1 == 10) ? 0 : check1;
        sum2 += check1 * 2;
        int check2 = (sum2 * 10) % 11;
        check2 = (check2 == 10) ? 0 : check2;

        return check1 == (cpf.charAt(9) - '0') && check2 == (cpf.charAt(10) - '0');
    }

    private boolean isValidCnpj(String cnpj) {
        if (cnpj.matches("(\\d)\\1{13}")) return false;

        int[] weights1 = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
        int[] weights2 = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

        int sum1 = 0, sum2 = 0;
        for (int i = 0; i < 12; i++) {
            int digit = cnpj.charAt(i) - '0';
            sum1 += digit * weights1[i];
            sum2 += digit * weights2[i];
        }

        int check1 = sum1 % 11;
        check1 = (check1 < 2) ? 0 : 11 - check1;
        sum2 += check1 * weights2[12];
        int check2 = sum2 % 11;
        check2 = (check2 < 2) ? 0 : 11 - check2;

        return check1 == (cnpj.charAt(12) - '0') && check2 == (cnpj.charAt(13) - '0');
    }

}
