package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class RejectedItem implements Json.JsonSerializable {
  private String number;
  private Long carrier;
  private ErrorDetail error;

  public String number() {
    return number;
  }

  public Long carrier() {
    return carrier;
  }

  public ErrorDetail error() {
    return error;
  }

  public static RejectedItem fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    RejectedItem out = new RejectedItem();
    out.number = Json.asString(map.get("number"));
    out.carrier = Json.asLong(map.get("carrier"));
    out.error = ErrorDetail.fromJson(map.get("error"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (number != null) {
      map.put("number", number);
    }
    if (carrier != null) {
      map.put("carrier", carrier);
    }
    if (error != null) {
      map.put("error", error);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final RejectedItem instance = new RejectedItem();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder carrier(Long carrier) {
      instance.carrier = carrier;
      return this;
    }

    public Builder error(ErrorDetail error) {
      instance.error = error;
      return this;
    }

    public RejectedItem build() {
      return instance;
    }
  }
}
