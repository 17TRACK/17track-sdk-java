package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ErrorDetail implements Json.JsonSerializable {
  private Long code;
  private String message;

  public Long code() {
    return code;
  }

  public String message() {
    return message;
  }

  public static ErrorDetail fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    ErrorDetail out = new ErrorDetail();
    out.code = Json.asLong(map.get("code"));
    out.message = Json.asString(map.get("message"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    map.put("code", code);
    map.put("message", message);
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final ErrorDetail instance = new ErrorDetail();

    public Builder code(Long code) {
      instance.code = code;
      return this;
    }

    public Builder message(String message) {
      instance.message = message;
      return this;
    }

    public ErrorDetail build() {
      return instance;
    }
  }
}
