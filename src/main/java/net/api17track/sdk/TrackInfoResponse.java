package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class TrackInfoResponse implements Json.JsonSerializable {
  private Long code;
  private TrackInfoResponseData data;

  public Long code() {
    return code;
  }

  public TrackInfoResponseData data() {
    return data;
  }

  public static TrackInfoResponse fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackInfoResponse out = new TrackInfoResponse();
    out.code = Json.asLong(map.get("code"));
    out.data = TrackInfoResponseData.fromJson(map.get("data"));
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
    private final TrackInfoResponse instance = new TrackInfoResponse();

    public Builder code(Long code) {
      instance.code = code;
      return this;
    }

    public Builder data(TrackInfoResponseData data) {
      instance.data = data;
      return this;
    }

    public TrackInfoResponse build() {
      return instance;
    }
  }
}
