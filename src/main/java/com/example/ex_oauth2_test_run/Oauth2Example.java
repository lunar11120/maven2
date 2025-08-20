/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.ex_oauth2_test_run;


import java.io.*;
import java.net.*;


public class Oauth2Example {
    public static void main(String[] args) throws Exception {
        // 1. User visits the authorization URL in their browser:
        String clientId = "469397192090-gjevgcrhmrtuuiajm7amdu9vo79v3bk1.apps.googleusercontent.com";
        String redirectUri = "http://localhost:8080/maven2/callback";
        String authUrl = "https://accounts.google.com/o/oauth2/auth"
                + "?response_type=code"
                + "&client_id=" + URLEncoder.encode(clientId, "UTF-8")
                + "&redirect_uri=" + URLEncoder.encode(redirectUri, "UTF-8")
                + "&scope=email%20profile&access_type=offline&prompt=consent";

        System.out.println("Go to this URL: " + authUrl);
       
 

        // 2. After the user approves, they are redirected back with a code:
        //    e.g., http://your-redirect-uri/?code=AUTH_CODE
        // if 4%2f  is mean  4/
        System.out.print("Enter the authorization code: ");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String code = br.readLine();

        // 3. Exchange the code for an access token:
        String tokenUrl = "https://oauth2.googleapis.com/token";
        String clientSecret = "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";  

       
            String parameters =
            "code=" + URLEncoder.encode(code, "UTF-8") +
            "&client_id=" + URLEncoder.encode(clientId, "UTF-8") +
            "&client_secret=" + URLEncoder.encode(clientSecret, "UTF-8") +
            "&redirect_uri=" + URLEncoder.encode(redirectUri, "UTF-8") +
            "&grant_type=authorization_code";

         System.out.println("show parameters = "+parameters);  
           
        URL url = new URL("https://oauth2.googleapis.com/token");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setDoOutput(true);
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

        OutputStreamWriter writer = new OutputStreamWriter(conn.getOutputStream());
        writer.write(parameters);
        writer.flush();
        writer.close();

        int responseCode = conn.getResponseCode();
        System.out.println("Response Code: " + responseCode);        

        // Useful for debugging:
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(
            conn.getErrorStream() != null ? conn.getErrorStream() : conn.getInputStream()
        ));
        String line;
        while ((line = bufferedReader .readLine()) != null) {
            System.out.println(line);
        }
        br.close();        
       
 
 
    }
}