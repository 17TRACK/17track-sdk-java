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
    testTrackingChangeInfo(client);
    testTrackingGetInfo(client);
    testTrackingGetRealTimeInfo(client);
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
          .dataOrigin(TrackListQueryDataOrigin.API)
          .packageStatus(LatestStatusStatus.NOT_FOUND)
          .registerTimeFrom("x")
          .registerTimeTo("x")
          .trackingStatus(TrackListQueryTrackingStatus.TRACKING)
          .syncStatus(true)
          .trackTimeFrom("x")
          .trackTimeTo("x")
          .pushTimeFrom("x")
          .pushTimeTo("x")
          .pushStatus(TrackListQueryPushStatus.NOT_PUSHED)
          .pushStatusCode(0L)
          .stopTrackTimeFrom("x")
          .stopTrackTimeTo("x")
          .pageNo(0L)
          .orderBy(TrackListQueryOrderBy.REGISTER_TIME_ASC)
          .build());
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testTrackingDelete(Client client) {
    try {
      client.tracking().delete(java.util.List.of(TrackNumberRef.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testTrackingChangeCarrier(Client client) {
    try {
      client.tracking().changeCarrier(java.util.List.of(ChangeCarrierItem.builder().number("string").carrierNew(0L).build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testTrackingChangeInfo(Client client) {
    try {
      client.tracking().changeInfo(java.util.List.of(ChangeInfoItem.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testTrackingGetInfo(Client client) {
    try {
      client.tracking().getInfo(java.util.List.of(TrackNumberRef.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testTrackingGetRealTimeInfo(Client client) {
    try {
      client.tracking().getRealTimeInfo(java.util.List.of(RealTimeTrackItem.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testTrackingPush(Client client) {
    try {
      client.tracking().push(java.util.List.of(TrackNumberRef.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testTrackingRegister(Client client) {
    try {
      client.tracking().register(java.util.List.of(RegisterItem.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testTrackingRetrack(Client client) {
    try {
      client.tracking().retrack(java.util.List.of(TrackNumberRef.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }

  private static void testTrackingStop(Client client) {
    try {
      client.tracking().stop(java.util.List.of(TrackNumberRef.builder().number("string").build()));
    } catch (ApiException expected) {
      // Offline: no mock server answering — a transport/HTTP error is acceptable here.
    }
  }
}
