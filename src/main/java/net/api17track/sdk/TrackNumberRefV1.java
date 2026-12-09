package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class TrackNumberRefV1 implements Json.JsonSerializable {
  private String number;
  private Long carrier;

  public String number() {
    return number;
  }

  public Long carrier() {
    return carrier;
  }

  public static TrackNumberRefV1 fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackNumberRefV1 out = new TrackNumberRefV1();
    out.number = Json.asString(map.get("number"));
    out.carrier = Json.asLong(map.get("carrier"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    map.put("number", number);
    if (carrier != null) {
      map.put("carrier", carrier);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackNumberRefV1 instance = new TrackNumberRefV1();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder carrier(Long carrier) {
      instance.carrier = carrier;
      return this;
    }

    public TrackNumberRefV1 build() {
      return instance;
    }
  }
}
