package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class RegisterItemV1 implements Json.JsonSerializable {
  private String number;
  private String extraParam;
  private Long carrier;
  private Long finalCarrier;
  private Boolean autoDetection;
  private String tag;

  public String number() {
    return number;
  }

  public String extraParam() {
    return extraParam;
  }

  public Long carrier() {
    return carrier;
  }

  public Long finalCarrier() {
    return finalCarrier;
  }

  public Boolean autoDetection() {
    return autoDetection;
  }

  public String tag() {
    return tag;
  }

  public static RegisterItemV1 fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    RegisterItemV1 out = new RegisterItemV1();
    out.number = Json.asString(map.get("number"));
    out.extraParam = Json.asString(map.get("extra_param"));
    out.carrier = Json.asLong(map.get("carrier"));
    out.finalCarrier = Json.asLong(map.get("final_carrier"));
    out.autoDetection = Json.asBoolean(map.get("auto_detection"));
    out.tag = Json.asString(map.get("tag"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    map.put("number", number);
    if (extraParam != null) {
      map.put("extra_param", extraParam);
    }
    if (carrier != null) {
      map.put("carrier", carrier);
    }
    if (finalCarrier != null) {
      map.put("final_carrier", finalCarrier);
    }
    if (autoDetection != null) {
      map.put("auto_detection", autoDetection);
    }
    if (tag != null) {
      map.put("tag", tag);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final RegisterItemV1 instance = new RegisterItemV1();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder extraParam(String extraParam) {
      instance.extraParam = extraParam;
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

    public Builder autoDetection(Boolean autoDetection) {
      instance.autoDetection = autoDetection;
      return this;
    }

    public Builder tag(String tag) {
      instance.tag = tag;
      return this;
    }

    public RegisterItemV1 build() {
      return instance;
    }
  }
}
