package net.api17track.sdk;

/** Client is the 17TRACK API client. */
public final class Client {
  private final Transport transport;
  private final AirCargoService airCargo;
  private final QuotaService quota;
  private final TrackingService tracking;

  public Client(String apiKey, String baseUrl) {
    this(apiKey, baseUrl, null, null);
  }

  public Client(String apiKey, String baseUrl, Integer maxRetries, java.time.Duration timeout) {
    this.transport = new Transport(baseUrl, apiKey, maxRetries, timeout);
    this.airCargo = new AirCargoService(transport);
    this.quota = new QuotaService(transport);
    this.tracking = new TrackingService(transport);
  }

  public AirCargoService airCargo() {
    return airCargo;
  }

  public QuotaService quota() {
    return quota;
  }

  public TrackingService tracking() {
    return tracking;
  }

  public static Builder builder() {
    return new Builder();
  }

  /** Create a client seeded with the credential from 17TRACK_API_KEY. */
  public static Client fromEnv() {
    return builder().build();
  }

  public static final class Builder {
    private String apiKey;
    private String baseUrl = "https://api.17track.net/track/v2.4";

    public Builder apiKey(String apiKey) {
      this.apiKey = apiKey;
      return this;
    }

    public Builder baseUrl(String baseUrl) {
      this.baseUrl = baseUrl;
      return this;
    }
    private Integer maxRetries;
    private java.time.Duration timeout;

    public Builder maxRetries(int maxRetries) {
      this.maxRetries = maxRetries;
      return this;
    }

    public Builder timeout(java.time.Duration timeout) {
      this.timeout = timeout;
      return this;
    }

    public Client build() {
      String key = apiKey != null ? apiKey : System.getenv("17TRACK_API_KEY");
      return new Client(key, baseUrl, maxRetries, timeout);
    }
  }
}
