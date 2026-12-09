package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AwbTrackInfoDetailTrackInfoActiveFlightRoutes implements Json.JsonSerializable {
  private List<String> airportRoutes;

  public List<String> airportRoutes() {
    return airportRoutes;
  }

  public static AwbTrackInfoDetailTrackInfoActiveFlightRoutes fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbTrackInfoDetailTrackInfoActiveFlightRoutes out = new AwbTrackInfoDetailTrackInfoActiveFlightRoutes();
    out.airportRoutes = Json.mapList(map.get("airport_routes"), __e -> Json.asString(__e));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (airportRoutes != null) {
      map.put("airport_routes", airportRoutes);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final AwbTrackInfoDetailTrackInfoActiveFlightRoutes instance = new AwbTrackInfoDetailTrackInfoActiveFlightRoutes();

    public Builder airportRoutes(List<String> airportRoutes) {
      instance.airportRoutes = airportRoutes;
      return this;
    }

    public AwbTrackInfoDetailTrackInfoActiveFlightRoutes build() {
      return instance;
    }
  }
}
