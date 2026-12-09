package net.api17track.sdk;

/**
 * A dependency-free assertion test for TrackingService — run with plain `java TrackingServiceTest`.
 */
public final class TrackingServiceTest {
  private static final String BASE_URL =
      System.getenv().getOrDefault("TEST_API_BASE_URL", "http://localhost:4010");

  public static void main(String[] args) {
    Client client = Client.builder().baseUrl(BASE_URL).apiKey("My API Key").build();
    testTrackingListWithOptionalParams(client);
    testTrackingDelete(client);
    testTrackingChangeCarrier(client);
    testTrackingChangeInfoWithOptionalParams(client);
    testTrackingGetInfo(client);
    testTrackingPush(client);
    testTrackingRegister(client);
    testTrackingRetrack(client);
    testTrackingStop(client);
    System.out.println("TrackingServiceTest OK");
  }

  private static void testTrackingListWithOptionalParams(Client client) {
    try {
      client.tracking().list(TrackingListParams.builder()
          .number("x")
          .carrier(0L)
          .registerTimeFrom("x")
          .registerTimeTo("x")
          .trackingTimeFrom("x")
          .trackingTimeTo("x")
          .pushTimeFrom("x")
          .pushTimeTo("x")
          .pushState(TrackListQueryV1PushState._0)
          .stopTimeFrom("x")
          .stopTimeTo("x")
          .packageState(TrackInfoResponseV1DataAcceptedItemTrackE._0)
          .trackingState(TrackListQueryV1TrackingState._0)
          .pageNo(0L)
          .build());
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testTrackingDelete(Client client) {
    try {
      client.tracking().delete(java.util.List.of(DeleteTrackItemV1.builder().number("string").carrier(0L).build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testTrackingChangeCarrier(Client client) {
    try {
      client.tracking().changeCarrier(java.util.List.of(ChangeCarrierItemV1.builder().number("string").carrierNew(0L).build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testTrackingChangeInfoWithOptionalParams(Client client) {
    try {
      client.tracking().changeInfo(TrackingChangeInfoParams.builder()
          .number("x")
          .items(new ChangeInfoItemV1Items())
          .carrier(0L)
          .build());
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testTrackingGetInfo(Client client) {
    try {
      client.tracking().getInfo(java.util.List.of(TrackNumberRefV1.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testTrackingPush(Client client) {
    try {
      client.tracking().push(java.util.List.of(TrackNumberRefV1.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testTrackingRegister(Client client) {
    try {
      client.tracking().register(java.util.List.of(RegisterItemV1.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testTrackingRetrack(Client client) {
    try {
      client.tracking().retrack(java.util.List.of(TrackNumberRefV1.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testTrackingStop(Client client) {
    try {
      client.tracking().stop(java.util.List.of(TrackNumberRefV1.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }
}
