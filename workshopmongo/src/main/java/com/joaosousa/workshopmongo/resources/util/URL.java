package com.joaosousa.workshopmongo.resources.util;

import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.Date;

public class URL {
    public static String decodeParam(String text) {
        return URLDecoder.decode(text, java.nio.charset.StandardCharsets.UTF_8);
    }

    public static Date convertDate(String textDate, Date defaultValue) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(textDate);
        }
        catch (java.text.ParseException e) {
            return defaultValue;
        }
    }
}
