package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ErrorDetailV1 implements Json.JsonSerializable {
  private Long code;
  private String message;

  public Long code() {
    return code;
  }

  public String message() {
    return message;
  }

  public static ErrorDetailV1 fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    ErrorDetailV1 out = new ErrorDetailV1();
    out.code = Json.asLong(map.get("code"));
    out.message = Json.asString(map.get("message"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (code != null) {
      map.put("code", code);
    }
    if (message != null) {
      map.put("message", message);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final ErrorDetailV1 instance = new ErrorDetailV1();

    public Builder code(Long code) {
      instance.code = code;
      return this;
    }

    public Builder message(String message) {
      instance.message = message;
      return this;
    }

    public ErrorDetailV1 build() {
      return instance;
    }
  }
}
