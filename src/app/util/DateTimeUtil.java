package app.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateTimeUtil {
    
    public static final SimpleDateFormat DB_DATE_FMT = new SimpleDateFormat("yyyy-MM-dd");
    public static final SimpleDateFormat UI_DATE_FMT = new SimpleDateFormat("dd-MM-yyyy");
    public static final SimpleDateFormat TIMESTAMP_FMT = new SimpleDateFormat("dd-MM-yyyy HH:mm");

    public static String dateToDbString(Date date) {
        if (date == null) return null;
        return DB_DATE_FMT.format(date);
    }

    public static String dateToUiString(Date date) {
        if (date == null) return "";
        return UI_DATE_FMT.format(date);
    }

    public static Date parseDate(String dateStr) {
        try {
            return UI_DATE_FMT.parse(dateStr);
        } catch (ParseException e) {
            try {
                return DB_DATE_FMT.parse(dateStr);
            } catch (ParseException ex) {
                return null;
            }
        }
    }
}