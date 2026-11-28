package Nykaa.nykaasupport;

import support.TestEnvironment;

public class Config {

    public static String baseUrl()
    {
        return TestEnvironment.optional("baseUrl", "");
    }

    public static Boolean headless()
    {
        return  Boolean.parseBoolean(TestEnvironment.optional("headless",""));
    }

    public static String home()
    {
        return baseUrl() + "/?ptype=homepage";
    }

}
