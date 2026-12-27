package com.royalgame;

public class Config {
    public static String APP_PATH = "/storage/emulated/0/RoyalGame/";
    public static String PATH_DOWNLOADS = APP_PATH + "downloads/";
    public static String GAME_PATH = APP_PATH;
    public static final String API_LINK = "http://5.57.39.142/";

    public static final String VK_LINK = "https://rubika.ir/Royalsamp_beta";
    public static final String YT_LINK = "https://rubika.ir/Royalsamp_beta";
    public static final String DS_LINK = "https://rubika.ir/Royalsamp_beta";

    public static void setGamePath(String path) {
        if (!path.endsWith("/")) {
            path = path + "/";
        }
        APP_PATH = path;
        GAME_PATH = path;
        PATH_DOWNLOADS = path + "downloads/";
    }
}
