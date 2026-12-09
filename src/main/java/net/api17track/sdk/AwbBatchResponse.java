package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class AwbBatchResponse implements Json.JsonSerializable {
  private Long code;
  private AwbBatchResponseData data;

  public Long code() {
    return code;
  }

  public AwbBatchResponseData data() {
    return data;
  }

  public static AwbBatchResponse fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbBatchResponse out = new AwbBatchResponse();
    out.code = Json.asLong(map.get("code"));
    out.data = AwbBatchResponseData.fromJson(map.get("data"));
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
    private final AwbBatchResponse instance = new AwbBatchResponse();

    public Builder code(Long code) {
      instance.code = code;
      return this;
    }

    public Builder data(AwbBatchResponseData data) {
      instance.data = data;
      return this;
    }

    public AwbBatchResponse build() {
      return instance;
    }
  }
}
