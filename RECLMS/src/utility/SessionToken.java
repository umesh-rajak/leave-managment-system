package utility;

import java.security.SecureRandom;
import java.util.Base64;

public class SessionToken {

	
	
	
	public static String generateNewToken() {
        final SecureRandom secureRandom = new SecureRandom(); 
        final Base64.Encoder base64Encoder = Base64.getUrlEncoder(); 
        byte[] randomBytes = new byte[24];
        secureRandom.nextBytes(randomBytes);
        return base64Encoder.encodeToString(randomBytes);
    }
	
	
	
	public static void main(String args[]) {
		
		
		System.out.println(SessionToken.generateNewToken());
		
		
	}
}
