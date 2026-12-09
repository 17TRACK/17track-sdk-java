package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class AwbRejectedItem implements Json.JsonSerializable {
  private String number;
  private AwbErrorDetail error;

  public String number() {
    return number;
  }

  public AwbErrorDetail error() {
    return error;
  }

  public static AwbRejectedItem fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbRejectedItem out = new AwbRejectedItem();
    out.number = Json.asString(map.get("number"));
    out.error = AwbErrorDetail.fromJson(map.get("error"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (number != null) {
      map.put("number", number);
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
    private final AwbRejectedItem instance = new AwbRejectedItem();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder error(AwbErrorDetail error) {
      instance.error = error;
      return this;
    }

    public AwbRejectedItem build() {
      return instance;
    }
  }
}
