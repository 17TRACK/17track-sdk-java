package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class TrackListResponseV1 implements Json.JsonSerializable {
  private Long code;
  private TrackListResponseV1Data data;

  public Long code() {
    return code;
  }

  public TrackListResponseV1Data data() {
    return data;
  }

  public static TrackListResponseV1 fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackListResponseV1 out = new TrackListResponseV1();
    out.code = Json.asLong(map.get("code"));
    out.data = TrackListResponseV1Data.fromJson(map.get("data"));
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
    private final TrackListResponseV1 instance = new TrackListResponseV1();

    public Builder code(Long code) {
      instance.code = code;
      return this;
    }

    public Builder data(TrackListResponseV1Data data) {
      instance.data = data;
      return this;
    }

    public TrackListResponseV1 build() {
      return instance;
    }
  }
}
