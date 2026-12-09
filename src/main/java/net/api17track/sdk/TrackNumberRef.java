package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class TrackNumberRef implements Json.JsonSerializable {
  private String number;
  private Long carrier;

  public String number() {
    return number;
  }

  public Long carrier() {
    return carrier;
  }

  public static TrackNumberRef fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackNumberRef out = new TrackNumberRef();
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
    private final TrackNumberRef instance = new TrackNumberRef();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder carrier(Long carrier) {
      instance.carrier = carrier;
      return this;
    }

    public TrackNumberRef build() {
      return instance;
    }
  }
}
