package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class TrackInfoResponseV1 implements Json.JsonSerializable {
  private Long code;
  private TrackInfoResponseV1Data data;

  public Long code() {
    return code;
  }

  public TrackInfoResponseV1Data data() {
    return data;
  }

  public static TrackInfoResponseV1 fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackInfoResponseV1 out = new TrackInfoResponseV1();
    out.code = Json.asLong(map.get("code"));
    out.data = TrackInfoResponseV1Data.fromJson(map.get("data"));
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
    private final TrackInfoResponseV1 instance = new TrackInfoResponseV1();

    public Builder code(Long code) {
      instance.code = code;
      return this;
    }

    public Builder data(TrackInfoResponseV1Data data) {
      instance.data = data;
      return this;
    }

    public TrackInfoResponseV1 build() {
      return instance;
    }
  }
}
