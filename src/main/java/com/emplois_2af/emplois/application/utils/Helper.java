package com.emplois_2af.emplois.application.utils;

import com.emplois_2af.emplois.application.dtos.UserDto;

import java.math.BigDecimal;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Helper {
    private Helper() {
        throw new UnsupportedOperationException("Cette classe ne peut pas être instanciée");
    }
    public static void referMoney(UserDto user, String s, BigDecimal amount) {

    }

    public static int generateDigitNumber(int length) {
        if (length <= 0 || length > 9) {
            throw new IllegalArgumentException("Length must be between 1 and 9");
        }
        int min = (int) Math.pow(10, length - 1);
        int max = (int) Math.pow(10, length) - 1;
        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }
}
