package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Active flight summary and airport routing. */
public final class AwbTrackInfoDetailTrackInfoActive implements Json.JsonSerializable {
  private AwbTrackInfoDetailTrackInfoActiveLatestFlight latestFlight;
  private Boolean isHouseAwb;
  private AwbTrackInfoDetailTrackInfoActiveFlightRoutes flightRoutes;

  public AwbTrackInfoDetailTrackInfoActiveLatestFlight latestFlight() {
    return latestFlight;
  }

  public Boolean isHouseAwb() {
    return isHouseAwb;
  }

  public AwbTrackInfoDetailTrackInfoActiveFlightRoutes flightRoutes() {
    return flightRoutes;
  }

  public static AwbTrackInfoDetailTrackInfoActive fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbTrackInfoDetailTrackInfoActive out = new AwbTrackInfoDetailTrackInfoActive();
    out.latestFlight = AwbTrackInfoDetailTrackInfoActiveLatestFlight.fromJson(map.get("latest_flight"));
    out.isHouseAwb = Json.asBoolean(map.get("is_house_awb"));
    out.flightRoutes = AwbTrackInfoDetailTrackInfoActiveFlightRoutes.fromJson(map.get("flight_routes"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (latestFlight != null) {
      map.put("latest_flight", latestFlight);
    }
    if (isHouseAwb != null) {
      map.put("is_house_awb", isHouseAwb);
    }
    if (flightRoutes != null) {
      map.put("flight_routes", flightRoutes);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final AwbTrackInfoDetailTrackInfoActive instance = new AwbTrackInfoDetailTrackInfoActive();

    public Builder latestFlight(AwbTrackInfoDetailTrackInfoActiveLatestFlight latestFlight) {
      instance.latestFlight = latestFlight;
      return this;
    }

    public Builder isHouseAwb(Boolean isHouseAwb) {
      instance.isHouseAwb = isHouseAwb;
      return this;
    }

    public Builder flightRoutes(AwbTrackInfoDetailTrackInfoActiveFlightRoutes flightRoutes) {
      instance.flightRoutes = flightRoutes;
      return this;
    }

    public AwbTrackInfoDetailTrackInfoActive build() {
      return instance;
    }
  }
}
