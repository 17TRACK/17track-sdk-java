package net.api17track.sdk;

public final class QuotaService {
  private final Transport transport;

  QuotaService(Transport transport) {
    this.transport = transport;
  }

  /** Query total quota, used quota, remaining quota, today's usage, daily quota limit, and free email quota for the authenticated 17TRACK API key. No request parameters required. */
  public QuotaResponse get() {
    Transport.Request request = new Transport.Request("POST", "/getquota");
    return QuotaResponse.fromJson(transport.execute(request));
  }
}
