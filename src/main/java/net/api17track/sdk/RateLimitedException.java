package net.api17track.sdk;

/** The "RateLimited" error kind (HTTP 429 responses). */
public final class RateLimitedException extends ApiException {
  public RateLimitedException(int statusCode, String message, byte[] rawBody, String requestId) {
    super(statusCode, message, rawBody, requestId, "RateLimited");
  }
}
