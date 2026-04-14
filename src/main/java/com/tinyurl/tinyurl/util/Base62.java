package com.tinyurl.tinyurl.util;
//Encoder Class
public class Base62 {
    private static final String chars=
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"; //Mapping table

    public static String encode(long num) {
        StringBuilder sb = new StringBuilder();

        while(num>0)
        {
            int remainder = (int) (num % 62); //gives index
            sb.append(chars.charAt(remainder));//pick character
            num /= 62; //move to next digit
        }
        return sb.reverse().toString(); //because encoding builds in reverse
    }
}
