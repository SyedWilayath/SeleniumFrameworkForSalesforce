package utils;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TestUtil {
    public static String now() {
        return new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
    }

    public static String uniqueEmail(String base) {
        return base.replace("{{timestamp}}", now());
    }
}
