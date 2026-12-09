package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class BatchOperationResponse implements Json.JsonSerializable {
  private Long code;
  private BatchOperationResponseData data;

  public Long code() {
    return code;
  }

  public BatchOperationResponseData data() {
    return data;
  }

  public static BatchOperationResponse fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    BatchOperationResponse out = new BatchOperationResponse();
    out.code = Json.asLong(map.get("code"));
    out.data = BatchOperationResponseData.fromJson(map.get("data"));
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
    private final BatchOperationResponse instance = new BatchOperationResponse();

    public Builder code(Long code) {
      instance.code = code;
      return this;
    }

    public Builder data(BatchOperationResponseData data) {
      instance.data = data;
      return this;
    }

    public BatchOperationResponse build() {
      return instance;
    }
  }
}
