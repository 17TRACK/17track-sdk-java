package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class AwbFlightTimestamp implements Json.JsonSerializable {
  private AwbFlightTimestampDateType dateType;
  private String date;

  public AwbFlightTimestampDateType dateType() {
    return dateType;
  }

  public String date() {
    return date;
  }

  public static AwbFlightTimestamp fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbFlightTimestamp out = new AwbFlightTimestamp();
    out.dateType = AwbFlightTimestampDateType.fromJson(map.get("date_type"));
    out.date = Json.asString(map.get("date"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (dateType != null) {
      map.put("date_type", dateType);
    }
    if (date != null) {
      map.put("date", date);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final AwbFlightTimestamp instance = new AwbFlightTimestamp();

    public Builder dateType(AwbFlightTimestampDateType dateType) {
      instance.dateType = dateType;
      return this;
    }

    public Builder date(String date) {
      instance.date = date;
      return this;
    }

    public AwbFlightTimestamp build() {
      return instance;
    }
  }
}
