package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Current or most recent flight leg. */
public final class AwbTrackInfoDetailTrackInfoActiveLatestFlight implements Json.JsonSerializable {
  private String flightNo;
  private AwbFlightTimestamp departure;
  private AwbFlightTimestamp arrived;

  public String flightNo() {
    return flightNo;
  }

  public AwbFlightTimestamp departure() {
    return departure;
  }

  public AwbFlightTimestamp arrived() {
    return arrived;
  }

  public static AwbTrackInfoDetailTrackInfoActiveLatestFlight fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbTrackInfoDetailTrackInfoActiveLatestFlight out = new AwbTrackInfoDetailTrackInfoActiveLatestFlight();
    out.flightNo = Json.asString(map.get("flight_no"));
    out.departure = AwbFlightTimestamp.fromJson(map.get("departure"));
    out.arrived = AwbFlightTimestamp.fromJson(map.get("arrived"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (flightNo != null) {
      map.put("flight_no", flightNo);
    }
    if (departure != null) {
      map.put("departure", departure);
    }
    if (arrived != null) {
      map.put("arrived", arrived);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final AwbTrackInfoDetailTrackInfoActiveLatestFlight instance = new AwbTrackInfoDetailTrackInfoActiveLatestFlight();

    public Builder flightNo(String flightNo) {
      instance.flightNo = flightNo;
      return this;
    }

    public Builder departure(AwbFlightTimestamp departure) {
      instance.departure = departure;
      return this;
    }

    public Builder arrived(AwbFlightTimestamp arrived) {
      instance.arrived = arrived;
      return this;
    }

    public AwbTrackInfoDetailTrackInfoActiveLatestFlight build() {
      return instance;
    }
  }
}
