package net.api17track.sdk;

/** The "Internal" error kind (unmapped 5xx responses). */
public final class InternalException extends ApiException {
  public InternalException(int statusCode, String message, byte[] rawBody, String requestId) {
    super(statusCode, message, rawBody, requestId, "Internal");
  }
}
