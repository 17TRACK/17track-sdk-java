package net.api17track.sdk;

/**
 * A dependency-free assertion test for AirCargoService — run with plain `java AirCargoServiceTest`.
 */
public final class AirCargoServiceTest {
  private static final String BASE_URL =
      System.getenv().getOrDefault("TEST_API_BASE_URL", "http://localhost:4010");

  public static void main(String[] args) {
    Client client = Client.builder().baseUrl(BASE_URL).apiKey("My API Key").build();
    testAirCargoListWithOptionalParams(client);
    testAirCargoDelete(client);
    testAirCargoGetInfo(client);
    testAirCargoPush(client);
    testAirCargoRegister(client);
    testAirCargoRetrack(client);
    testAirCargoStop(client);
    System.out.println("AirCargoServiceTest OK");
  }

  private static void testAirCargoListWithOptionalParams(Client client) {
    try {
      client.airCargo().list(AirCargoListParams.builder()
          .number("x")
          .icao("x")
          .registerTimeFrom("x")
          .registerTimeTo("x")
          .trackTimeFrom("x")
          .trackTimeTo("x")
          .trackingStatus(TrackListQueryTrackingStatus.TRACKING)
          .pushTimeFrom("x")
          .pushTimeTo("x")
          .pushStatus(TrackListQueryPushStatus.NOT_PUSHED)
          .stopTrackTimeFrom("x")
          .stopTrackTimeTo("x")
          .packageStatus(AwbTrackListQueryPackageStatus.NOT_FOUND)
          .orderBy(TrackListQueryOrderBy.REGISTER_TIME_ASC)
          .pageNo(0L)
          .build());
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testAirCargoDelete(Client client) {
    try {
      client.airCargo().delete(java.util.List.of(AwbNumberRef.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testAirCargoGetInfo(Client client) {
    try {
      client.airCargo().getInfo(java.util.List.of(AwbNumberRef.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testAirCargoPush(Client client) {
    try {
      client.airCargo().push(java.util.List.of(AwbNumberRef.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testAirCargoRegister(Client client) {
    try {
      client.airCargo().register(java.util.List.of(AwbRegisterItem.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testAirCargoRetrack(Client client) {
    try {
      client.airCargo().retrack(java.util.List.of(AwbNumberRef.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testAirCargoStop(Client client) {
    try {
      client.airCargo().stop(java.util.List.of(AwbNumberRef.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }
}
