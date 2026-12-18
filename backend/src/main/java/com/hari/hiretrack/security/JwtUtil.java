package com.hari.hiretrack.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;

/**
 * JWT Authentication basics, implemented with Core Java HMAC-SHA256 signing
 * (header.payload.signature, Base64URL) so the project shows exactly how a
 * JWT works. Secret comes from the JWT_SECRET environment variable.
 */
@Component
public class JwtUtil {
    private final String secret;
    private final long expirySeconds;

    public JwtUtil(@Value("${app.jwt.secret:hiretrack-demo-secret-change-me}") String secret,
                   @Value("${app.jwt.expiry-seconds:86400}") long expirySeconds) {
        this.secret = secret;
        this.expirySeconds = expirySeconds;
    }

    public record Claims(String email, String role, long expiresAt) {}

    public String generateToken(String email, String role) {
        String header = base64Url("{\"alg\":\"HS256\",\"typ\":\"JWT\"}");
        long exp = Instant.now().getEpochSecond() + expirySeconds;
        String payload = base64Url("{\"sub\":\"" + email + "\",\"role\":\"" + role
                + "\",\"exp\":" + exp + "}");
        String unsigned = header + "." + payload;
        return unsigned + "." + sign(unsigned);
    }

    public Claims validate(String token) {
        String[] parts = token.split("\\.");
        if (parts.length != 3) throw new IllegalArgumentException("Invalid token");
        String unsigned = parts[0] + "." + parts[1];
        if (!sign(unsigned).equals(parts[2])) throw new IllegalArgumentException("Invalid token signature");
        String payload = new String(Base64.getUrlDecoder().decode(parts[1]), StandardCharsets.UTF_8);
        String email = extract(payload, "sub");
        String role = extract(payload, "role");
        long exp = Long.parseLong(extractNumber(payload, "exp"));
        if (Instant.now().getEpochSecond() > exp) throw new IllegalArgumentException("Token expired");
        return new Claims(email, role, exp);
    }

    private String sign(String data) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            return Base64.getUrlEncoder().withoutPadding()
                    .encodeToString(mac.doFinal(data.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception ex) {
            throw new IllegalStateException("Token signing failed", ex);
        }
    }

    private String base64Url(String value) {
        return Base64.getUrlEncoder().withoutPadding()
                .encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    private String extract(String json, String key) {
        String marker = "\"" + key + "\":\"";
        int start = json.indexOf(marker);
        if (start < 0) throw new IllegalArgumentException("Invalid token payload");
        start += marker.length();
        return json.substring(start, json.indexOf('"', start));
    }

    private String extractNumber(String json, String key) {
        String marker = "\"" + key + "\":";
        int start = json.indexOf(marker);
        if (start < 0) throw new IllegalArgumentException("Invalid token payload");
        start += marker.length();
        int end = start;
        while (end < json.length() && Character.isDigit(json.charAt(end))) end++;
        return json.substring(start, end);
    }
}

