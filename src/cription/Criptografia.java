package cription;

import java.math.BigInteger;
import java.security.MessageDigest;

public class Criptografia {
    public static String getSHA256(String criptor) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(criptor.getBytes());
            
            BigInteger no = new BigInteger(1, hash);
            
            StringBuilder sb = new StringBuilder();
            for(byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
            
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
