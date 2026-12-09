package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class QuotaResponse implements Json.JsonSerializable {
  private Long code;
  private QuotaResponseData data;

  public Long code() {
    return code;
  }

  public QuotaResponseData data() {
    return data;
  }

  public static QuotaResponse fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    QuotaResponse out = new QuotaResponse();
    out.code = Json.asLong(map.get("code"));
    out.data = QuotaResponseData.fromJson(map.get("data"));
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
    private final QuotaResponse instance = new QuotaResponse();

    public Builder code(Long code) {
      instance.code = code;
      return this;
    }

    public Builder data(QuotaResponseData data) {
      instance.data = data;
      return this;
    }

    public QuotaResponse build() {
      return instance;
    }
  }
}
