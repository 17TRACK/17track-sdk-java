package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class BatchResponseV1 implements Json.JsonSerializable {
  private Long code;
  private BatchResponseV1Data data;

  public Long code() {
    return code;
  }

  public BatchResponseV1Data data() {
    return data;
  }

  public static BatchResponseV1 fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    BatchResponseV1 out = new BatchResponseV1();
    out.code = Json.asLong(map.get("code"));
    out.data = BatchResponseV1Data.fromJson(map.get("data"));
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
    private final BatchResponseV1 instance = new BatchResponseV1();

    public Builder code(Long code) {
      instance.code = code;
      return this;
    }

    public Builder data(BatchResponseV1Data data) {
      instance.data = data;
      return this;
    }

    public BatchResponseV1 build() {
      return instance;
    }
  }
}
