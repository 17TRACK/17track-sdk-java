package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class AwbNumberRef implements Json.JsonSerializable {
  private String number;

  public String number() {
    return number;
  }

  public static AwbNumberRef fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbNumberRef out = new AwbNumberRef();
    out.number = Json.asString(map.get("number"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    map.put("number", number);
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final AwbNumberRef instance = new AwbNumberRef();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public AwbNumberRef build() {
      return instance;
    }
  }
}
