package net.api17track.sdk;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/** 17TRACK Webhook SHA-256 signature verification helper. */
public final class WebhookVerifier {
  private WebhookVerifier() {}

  /** Verify a 17TRACK webhook {@code sign} header against the raw UTF-8 request body. */
  public static boolean verify(String rawBody, String signature, String secretKey) {
    if (rawBody == null) {
      return false;
    }
    return verify(rawBody.getBytes(StandardCharsets.UTF_8), signature, secretKey);
  }

  /** Verify a 17TRACK webhook {@code sign} header against raw request bytes in constant time. */
  public static boolean verify(byte[] rawBody, String signature, String secretKey) {
    if (rawBody == null || signature == null || secretKey == null || secretKey.isEmpty()) {
      return false;
    }
    String sig = signature.trim().toLowerCase(Locale.ROOT);
    if (sig.length() != 64) {
      return false;
    }
    byte[] received = hexToBytes(sig);
    if (received == null) {
      return false;
    }
    try {
      MessageDigest md = MessageDigest.getInstance("SHA-256");
      md.update(rawBody);
      md.update((byte) '/');
      md.update(secretKey.getBytes(StandardCharsets.UTF_8));
      byte[] expected = md.digest();
      return MessageDigest.isEqual(expected, received);
    } catch (NoSuchAlgorithmException e) {
      throw new IllegalStateException("SHA-256 unavailable", e);
    }
  }

  private static byte[] hexToBytes(String hex) {
    byte[] out = new byte[hex.length() / 2];
    for (int i = 0; i < out.length; i++) {
      int hi = Character.digit(hex.charAt(i * 2), 16);
      int lo = Character.digit(hex.charAt(i * 2 + 1), 16);
      if (hi < 0 || lo < 0) {
        return null;
      }
      out[i] = (byte) ((hi << 4) | lo);
    }
    return out;
  }
}
