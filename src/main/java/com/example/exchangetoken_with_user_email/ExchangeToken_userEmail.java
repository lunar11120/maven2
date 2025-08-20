package com.example.exchangetoken_with_user_email;




// Example usage
public class ExchangeToken_userEmail {
    public static void main(String[] args) throws Exception {
        String accessToken = "ya29.A0AS3H6NyJQtFm2cc8kuNWu_IwbUaYpVmiXQ3ebRlvEbXA7Fj6-ngzX4e4mwx1p0-sD2kym8GCH3uM6dRJuIhUHyo-7PnZrFIxCZFKYUR2rvG5O-WUkchpLN00I2jyziuL8YnZMv2enhah0elC8qED_l6v7bxJyAvRLmse7pHp0j7KfjkTq5wU6qJ35tkXb3QXTAyIbpQaCgYKAXISARcSFQHGX2MiAcfUeyvoCPPVDcAot-o-rA0206";
        String json = GoogleUserInfoFetcher.fetchUserInfoJson(accessToken);
        GoogleUser user = JsonSimpleParser.parseGoogleUser(json);

        System.out.println("ID: " + user.getId());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Verified: " + user.getVerified_email());
        System.out.println("Name: " + user.getName());
    }
}
