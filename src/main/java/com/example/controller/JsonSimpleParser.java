/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.controller;

public class JsonSimpleParser {
    public static GoogleUser parseGoogleUser(String json) {
        GoogleUser user = new GoogleUser();
        user.setId(getValue(json, "id"));
        user.setEmail(getValue(json, "email"));
        user.setVerified_email(getValue(json, "verified_email"));
        user.setName(getValue(json, "name"));
        user.setGiven_name(getValue(json, "given_name"));
        user.setFamily_name(getValue(json, "family_name"));
        user.setPicture(getValue(json, "picture"));
        user.setLocale(getValue(json, "locale"));
        return user;
    }

    private static String getValue(String json, String key) {
        String pattern = "\"" + key + "\"\\s*:\\s*\"([^\"]*)\"";
        java.util.regex.Pattern p = java.util.regex.Pattern.compile(pattern);
        java.util.regex.Matcher m = p.matcher(json);
        if (m.find()) {
            return m.group(1);
        } else {
            return null;
        }
    }
}