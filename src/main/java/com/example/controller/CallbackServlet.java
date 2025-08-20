package com.example.controller;

import com.example.model.User;
// No JSON library imports
// Removed Oltu OAuth2 imports

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

@WebServlet("/callback")
public class CallbackServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String code = request.getParameter("code");
        if (code == null) {
            response.sendRedirect("index.jsp");
            return;
        }
        String clientId = getServletContext().getInitParameter("GOOGLE_CLIENT_ID");
        String clientSecret = getServletContext().getInitParameter("GOOGLE_CLIENT_SECRET");
        String redirectUri = getServletContext().getInitParameter("GOOGLE_REDIRECT_URI");
        try {
            // Exchange code for access token using HttpURLConnection
            URL tokenUrl = new URL("https://oauth2.googleapis.com/token");
            String urlParameters = "code=" + code
                    + "&client_id=" + clientId
                    + "&client_secret=" + clientSecret
                    + "&redirect_uri=" + redirectUri
                    + "&grant_type=authorization_code";
            byte[] postData = urlParameters.getBytes("UTF-8");
            
            System.out.println("getToken with POST :"+urlParameters);
            
            HttpURLConnection tokenConn = (HttpURLConnection) tokenUrl.openConnection();
            tokenConn.setRequestMethod("POST");
            tokenConn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            tokenConn.setDoOutput(true);
            tokenConn.getOutputStream().write(postData);
            BufferedReader tokenIn = new BufferedReader(new InputStreamReader(tokenConn.getInputStream()));
            StringBuilder tokenResp = new StringBuilder();
            String tokenLine;
            while ((tokenLine = tokenIn.readLine()) != null) {
                tokenResp.append(tokenLine);
            }
            tokenIn.close();
            tokenConn.disconnect();
            // Parse access_token from tokenResp (simple string search, not robust JSON parsing)
            String tokenJson = tokenResp.toString();
            String accessToken = null;
            int atIdx = tokenJson.indexOf("\"access_token\":");
            if (atIdx != -1) {
                int start = tokenJson.indexOf('"', atIdx + 16) + 1;
                int end = tokenJson.indexOf('"', start);
                accessToken = tokenJson.substring(start, end);
            }
            if (accessToken == null) {
                throw new Exception("Access token not found");
            }
            // Get user info
            URL userUrl = new URL("https://www.googleapis.com/oauth2/v2/userinfo?access_token=" + accessToken);
            
            
            System.out.println("get Access Token : "+userUrl);
            
            HttpURLConnection userConn = (HttpURLConnection) userUrl.openConnection();
            userConn.setRequestMethod("GET");
            BufferedReader userIn = new BufferedReader(new InputStreamReader(userConn.getInputStream()));
            StringBuilder userContent = new StringBuilder();
            String userLine;
            while ((userLine = userIn.readLine()) != null) {
                userContent.append(userLine);
                System.out.println(userLine);
            }
            userIn.close();
            userConn.disconnect();
            
            
            // Parse user info from userContent (simple string search)
           GoogleUser user2 = JsonSimpleParser.parseGoogleUser(userContent.toString());
           System.out.println("[JSON] - parse with JsonSimpleParser----");
           System.out.println("ID: " + user2.getId());
           System.out.println("Email: " + user2.getEmail());
           System.out.println("Verified: " + user2.getVerified_email());
           System.out.println("Name: " + user2.getName());            
            
            
            String id = user2.getId();
            String email = user2.getEmail();
            boolean verifiedEmail = Boolean.TRUE;
            String name = user2.getName();
            User user = new User(id, email, verifiedEmail, name);
            request.setAttribute("user", user);
            request.getRequestDispatcher("WEB-INF/views/success.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("index.jsp");
        }
    }

    // Simple JSON string extractors (not robust, for demo only)
    private static String extractJsonString(String json, String key) {
        String pattern = "\"" + key + "\":\"";
        int idx = json.indexOf(pattern);
        if (idx == -1) return null;
        int start = idx + pattern.length();
        int end = json.indexOf('"', start);
        return json.substring(start, end);
    }
    private static boolean extractJsonBoolean(String json, String key) {
        String pattern = "\"" + key + "\":";
        int idx = json.indexOf(pattern);
        if (idx == -1) return false;
        int start = idx + pattern.length();
        int end = json.indexOf(',', start);
        if (end == -1) end = json.indexOf('}', start);
        String value = json.substring(start, end).trim();
        return value.equals("true");
    }

    
}
