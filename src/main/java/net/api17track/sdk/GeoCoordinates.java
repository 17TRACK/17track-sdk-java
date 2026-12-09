package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class GeoCoordinates implements Json.JsonSerializable {
  private String longitude;
  private String latitude;

  public String longitude() {
    return longitude;
  }

  public String latitude() {
    return latitude;
  }

  public static GeoCoordinates fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    GeoCoordinates out = new GeoCoordinates();
    out.longitude = Json.asString(map.get("longitude"));
    out.latitude = Json.asString(map.get("latitude"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (longitude != null) {
      map.put("longitude", longitude);
    }
    if (latitude != null) {
      map.put("latitude", latitude);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final GeoCoordinates instance = new GeoCoordinates();

    public Builder longitude(String longitude) {
      instance.longitude = longitude;
      return this;
    }

    public Builder latitude(String latitude) {
      instance.latitude = latitude;
      return this;
    }

    public GeoCoordinates build() {
      return instance;
    }
  }
}
