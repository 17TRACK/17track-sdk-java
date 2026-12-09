package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class AwbTrackInfoDetail implements Json.JsonSerializable {
  private String number;
  private Long carrier;
  private String icao;
  private String tag;
  private AwbTrackInfoDetailTrackInfo trackInfo;

  public String number() {
    return number;
  }

  public Long carrier() {
    return carrier;
  }

  public String icao() {
    return icao;
  }

  public String tag() {
    return tag;
  }

  public AwbTrackInfoDetailTrackInfo trackInfo() {
    return trackInfo;
  }

  public static AwbTrackInfoDetail fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbTrackInfoDetail out = new AwbTrackInfoDetail();
    out.number = Json.asString(map.get("number"));
    out.carrier = Json.asLong(map.get("carrier"));
    out.icao = Json.asString(map.get("icao"));
    out.tag = Json.asString(map.get("tag"));
    out.trackInfo = AwbTrackInfoDetailTrackInfo.fromJson(map.get("track_info"));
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
    if (icao != null) {
      map.put("icao", icao);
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
    private final AwbTrackInfoDetail instance = new AwbTrackInfoDetail();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder carrier(Long carrier) {
      instance.carrier = carrier;
      return this;
    }

    public Builder icao(String icao) {
      instance.icao = icao;
      return this;
    }

    public Builder tag(String tag) {
      instance.tag = tag;
      return this;
    }

    public Builder trackInfo(AwbTrackInfoDetailTrackInfo trackInfo) {
      instance.trackInfo = trackInfo;
      return this;
    }

    public AwbTrackInfoDetail build() {
      return instance;
    }
  }
}
