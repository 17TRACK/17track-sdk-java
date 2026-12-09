package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class AwbRegisterItem implements Json.JsonSerializable {
  private String number;
  private String tag;

  public String number() {
    return number;
  }

  public String tag() {
    return tag;
  }

  public static AwbRegisterItem fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbRegisterItem out = new AwbRegisterItem();
    out.number = Json.asString(map.get("number"));
    out.tag = Json.asString(map.get("tag"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    map.put("number", number);
    if (tag != null) {
      map.put("tag", tag);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final AwbRegisterItem instance = new AwbRegisterItem();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder tag(String tag) {
      instance.tag = tag;
      return this;
    }

    public AwbRegisterItem build() {
      return instance;
    }
  }
}
