package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Carrier-specific query channel selector and value required by certain carriers with multiple lookup modes. */
public final class SpecialTrackingInfo implements Json.JsonSerializable {
  private String numberType;
  private String parameter;

  public String numberType() {
    return numberType;
  }

  public String parameter() {
    return parameter;
  }

  public static SpecialTrackingInfo fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    SpecialTrackingInfo out = new SpecialTrackingInfo();
    out.numberType = Json.asString(map.get("number_type"));
    out.parameter = Json.asString(map.get("parameter"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (numberType != null) {
      map.put("number_type", numberType);
    }
    if (parameter != null) {
      map.put("parameter", parameter);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final SpecialTrackingInfo instance = new SpecialTrackingInfo();

    public Builder numberType(String numberType) {
      instance.numberType = numberType;
      return this;
    }

    public Builder parameter(String parameter) {
      instance.parameter = parameter;
      return this;
    }

    public SpecialTrackingInfo build() {
      return instance;
    }
  }
}
