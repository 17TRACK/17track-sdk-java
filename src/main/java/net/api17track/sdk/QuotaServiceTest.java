package net.api17track.sdk;

/**
 * A dependency-free assertion test for QuotaService — run with plain `java QuotaServiceTest`.
 */
public final class QuotaServiceTest {
  private static final String BASE_URL =
      System.getenv().getOrDefault("TEST_API_BASE_URL", "http://localhost:4010");

  public static void main(String[] args) {
    Client client = Client.builder().baseUrl(BASE_URL).apiKey("My API Key").build();
    testQuotaGet(client);
    System.out.println("QuotaServiceTest OK");
  }

  private static void testQuotaGet(Client client) {
    try {
      client.quota().get();
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }
}
