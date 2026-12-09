package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ChangeCarrierResponse implements Json.JsonSerializable {
  private Long code;
  private ChangeCarrierResponseData data;

  public Long code() {
    return code;
  }

  public ChangeCarrierResponseData data() {
    return data;
  }

  public static ChangeCarrierResponse fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    ChangeCarrierResponse out = new ChangeCarrierResponse();
    out.code = Json.asLong(map.get("code"));
    out.data = ChangeCarrierResponseData.fromJson(map.get("data"));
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
    private final ChangeCarrierResponse instance = new ChangeCarrierResponse();

    public Builder code(Long code) {
      instance.code = code;
      return this;
    }

    public Builder data(ChangeCarrierResponseData data) {
      instance.data = data;
      return this;
    }

    public ChangeCarrierResponse build() {
      return instance;
    }
  }
}
