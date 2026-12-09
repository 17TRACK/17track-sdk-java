package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class AwbTrackInfoResponse implements Json.JsonSerializable {
  private Long code;
  private AwbTrackInfoResponseData data;

  public Long code() {
    return code;
  }

  public AwbTrackInfoResponseData data() {
    return data;
  }

  public static AwbTrackInfoResponse fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbTrackInfoResponse out = new AwbTrackInfoResponse();
    out.code = Json.asLong(map.get("code"));
    out.data = AwbTrackInfoResponseData.fromJson(map.get("data"));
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
    private final AwbTrackInfoResponse instance = new AwbTrackInfoResponse();

    public Builder code(Long code) {
      instance.code = code;
      return this;
    }

    public Builder data(AwbTrackInfoResponseData data) {
      instance.data = data;
      return this;
    }

    public AwbTrackInfoResponse build() {
      return instance;
    }
  }
}
