package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class TrackInfoResponseV1DataAcceptedItem implements Json.JsonSerializable {
  private String number;
  private String tag;
  private TrackInfoResponseV1DataAcceptedItemTrack track;

  public String number() {
    return number;
  }

  public String tag() {
    return tag;
  }

  public TrackInfoResponseV1DataAcceptedItemTrack track() {
    return track;
  }

  public static TrackInfoResponseV1DataAcceptedItem fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackInfoResponseV1DataAcceptedItem out = new TrackInfoResponseV1DataAcceptedItem();
    out.number = Json.asString(map.get("number"));
    out.tag = Json.asString(map.get("tag"));
    out.track = TrackInfoResponseV1DataAcceptedItemTrack.fromJson(map.get("track"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (number != null) {
      map.put("number", number);
    }
    if (tag != null) {
      map.put("tag", tag);
    }
    if (track != null) {
      map.put("track", track);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackInfoResponseV1DataAcceptedItem instance = new TrackInfoResponseV1DataAcceptedItem();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder tag(String tag) {
      instance.tag = tag;
      return this;
    }

    public Builder track(TrackInfoResponseV1DataAcceptedItemTrack track) {
      instance.track = track;
      return this;
    }

    public TrackInfoResponseV1DataAcceptedItem build() {
      return instance;
    }
  }
}
