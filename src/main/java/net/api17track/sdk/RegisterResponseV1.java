package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class RegisterResponseV1 implements Json.JsonSerializable {
  private Long code;
  private RegisterResponseV1Data data;

  public Long code() {
    return code;
  }

  public RegisterResponseV1Data data() {
    return data;
  }

  public static RegisterResponseV1 fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    RegisterResponseV1 out = new RegisterResponseV1();
    out.code = Json.asLong(map.get("code"));
    out.data = RegisterResponseV1Data.fromJson(map.get("data"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (code != null) {
      map.put("code", code);
    }
    if (data != null) {
      map.put("data", data);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final RegisterResponseV1 instance = new RegisterResponseV1();

    public Builder code(Long code) {
      instance.code = code;
      return this;
    }

    public Builder data(RegisterResponseV1Data data) {
      instance.data = data;
      return this;
    }

    public RegisterResponseV1 build() {
      return instance;
    }
  }
}
