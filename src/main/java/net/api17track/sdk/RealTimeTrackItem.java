package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class RealTimeTrackItem implements Json.JsonSerializable {
  private String number;
  private String param;
  private Long carrier;
  private Long finalCarrier;
  private Long cacheLevel;

  public String number() {
    return number;
  }

  public String param() {
    return param;
  }

  public Long carrier() {
    return carrier;
  }

  public Long finalCarrier() {
    return finalCarrier;
  }

  public Long cacheLevel() {
    return cacheLevel;
  }

  public static RealTimeTrackItem fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    RealTimeTrackItem out = new RealTimeTrackItem();
    out.number = Json.asString(map.get("number"));
    out.param = Json.asString(map.get("param"));
    out.carrier = Json.asLong(map.get("carrier"));
    out.finalCarrier = Json.asLong(map.get("final_carrier"));
    out.cacheLevel = Json.asLong(map.get("cacheLevel"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    map.put("number", number);
    if (param != null) {
      map.put("param", param);
    }
    if (carrier != null) {
      map.put("carrier", carrier);
    }
    if (finalCarrier != null) {
      map.put("final_carrier", finalCarrier);
    }
    if (cacheLevel != null) {
      map.put("cacheLevel", cacheLevel);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final RealTimeTrackItem instance = new RealTimeTrackItem();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder param(String param) {
      instance.param = param;
      return this;
    }

    public Builder carrier(Long carrier) {
      instance.carrier = carrier;
      return this;
    }

    public Builder finalCarrier(Long finalCarrier) {
      instance.finalCarrier = finalCarrier;
      return this;
    }

    public Builder cacheLevel(Long cacheLevel) {
      instance.cacheLevel = cacheLevel;
      return this;
    }

    public RealTimeTrackItem build() {
      return instance;
    }
  }
}
