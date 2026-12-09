package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class RegisterResponse implements Json.JsonSerializable {
  private Long code;
  private RegisterResponseData data;

  public Long code() {
    return code;
  }

  public RegisterResponseData data() {
    return data;
  }

  public static RegisterResponse fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    RegisterResponse out = new RegisterResponse();
    out.code = Json.asLong(map.get("code"));
    out.data = RegisterResponseData.fromJson(map.get("data"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    map.put("code", code);
    map.put("data", data);
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final RegisterResponse instance = new RegisterResponse();

    public Builder code(Long code) {
      instance.code = code;
      return this;
    }

    public Builder data(RegisterResponseData data) {
      instance.data = data;
      return this;
    }

    public RegisterResponse build() {
      return instance;
    }
  }
}
