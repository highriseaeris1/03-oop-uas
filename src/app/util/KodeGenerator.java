package app.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class KodeGenerator {
    
    private static final Random random = new Random();
    private static final SimpleDateFormat DATE_PART = new SimpleDateFormat("yyyyMMdd");

    public static String generateKodeTransaksi() {
        String dateStr = DATE_PART.format(new Date());
        int rand = 1000 + random.nextInt(9000);
        return "TRX-" + dateStr + "-" + rand;
    }

    public static String generateKodeBooking(String prefixEvent) {
        String prefix = (prefixEvent != null && prefixEvent.length() >= 3) 
                        ? prefixEvent.substring(0, 3).toUpperCase() 
                        : "TKT";
        String year = new SimpleDateFormat("yyyy").format(new Date());
        
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        
        return prefix + "-" + year + "-" + sb.toString();
    }
}