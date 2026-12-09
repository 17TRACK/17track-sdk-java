package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class TrackInfoDetail implements Json.JsonSerializable {
  private String number;
  private Long carrier;
  private String param;
  private String tag;
  private TrackInfoDetailTrackInfo trackInfo;

  public String number() {
    return number;
  }

  public Long carrier() {
    return carrier;
  }

  public String param() {
    return param;
  }

  public String tag() {
    return tag;
  }

  public TrackInfoDetailTrackInfo trackInfo() {
    return trackInfo;
  }

  public static TrackInfoDetail fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackInfoDetail out = new TrackInfoDetail();
    out.number = Json.asString(map.get("number"));
    out.carrier = Json.asLong(map.get("carrier"));
    out.param = Json.asString(map.get("param"));
    out.tag = Json.asString(map.get("tag"));
    out.trackInfo = TrackInfoDetailTrackInfo.fromJson(map.get("track_info"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (number != null) {
      map.put("number", number);
    }
    if (carrier != null) {
      map.put("carrier", carrier);
    }
    if (param != null) {
      map.put("param", param);
    }
    if (tag != null) {
      map.put("tag", tag);
    }
    if (trackInfo != null) {
      map.put("track_info", trackInfo);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackInfoDetail instance = new TrackInfoDetail();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder carrier(Long carrier) {
      instance.carrier = carrier;
      return this;
    }

    public Builder param(String param) {
      instance.param = param;
      return this;
    }

    public Builder tag(String tag) {
      instance.tag = tag;
      return this;
    }

    public Builder trackInfo(TrackInfoDetailTrackInfo trackInfo) {
      instance.trackInfo = trackInfo;
      return this;
    }

    public TrackInfoDetail build() {
      return instance;
    }
  }
}
