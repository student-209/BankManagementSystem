package util;


import java.util.Random;


public class AccountGenerator {


    public static long generateAccountNumber() {


        Random random =
                new Random();


        long number =
                1000000000L +
                        random.nextInt(900000000);


        return number;


    }


}