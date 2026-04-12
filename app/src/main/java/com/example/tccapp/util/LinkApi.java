package com.example.tccapp.util;

import com.example.tccapp.BuildConfig;

public class LinkApi {
    private static final String API_URL = BuildConfig.BD_URL;

    public static String getAPI_URL() {
        return API_URL;
    }
}