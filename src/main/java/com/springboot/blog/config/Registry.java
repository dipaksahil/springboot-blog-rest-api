package com.springboot.blog.config;

import java.util.HashMap;
import java.util.Map;

public class Registry {
    public static boolean IS_TEST = false;
    public static boolean IS_AWS = false;
    public static boolean IS_UAT = false;
    public static boolean IS_ONLINE = false;
    public static boolean IS_SENDEMAIL = false;

    private static final Map<String, Object> registry = new HashMap<String, Object>();
    private static final Map<String, String> webclientbaseurl = new HashMap<String, String>();
    public static final HashMap<String, String> dbmap = new HashMap<>();
}
