package io.github.abhidoteth.core;

import java.time.Duration;

/** All run settings in one place. Each can be changed with -Dname=value on the mvn command line. */
public final class Config {

    private Config() { }

    public static final String BASE_URL = System.getProperty("baseUrl", "https://www.saucedemo.com");
    public static final String BROWSER = System.getProperty("browser", "chrome");
    public static final boolean HEADLESS = Boolean.parseBoolean(System.getProperty("headless", "true"));
    public static final Duration WAIT = Duration.ofSeconds(Long.getLong("waitSeconds", 10));
    public static final int RETRIES = Integer.getInteger("retries", 0);

    /** Public demo accounts listed on the saucedemo.com login page. Not real credentials. */
    public static final String PASSWORD = "secret_sauce";
    public static final String STANDARD_USER = "standard_user";
    public static final String LOCKED_OUT_USER = "locked_out_user";
    public static final String PROBLEM_USER = "problem_user";
}
