package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Tracking information extension. */
public final class TrackInfoResponseV1DataAcceptedItemTrackZex implements Json.JsonSerializable {
  private Long trC;
  private String trN;

  public Long trC() {
    return trC;
  }

  public String trN() {
    return trN;
  }

  public static TrackInfoResponseV1DataAcceptedItemTrackZex fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackInfoResponseV1DataAcceptedItemTrackZex out = new TrackInfoResponseV1DataAcceptedItemTrackZex();
    out.trC = Json.asLong(map.get("trC"));
    out.trN = Json.asString(map.get("trN"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (trC != null) {
      map.put("trC", trC);
    }
    if (trN != null) {
      map.put("trN", trN);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackInfoResponseV1DataAcceptedItemTrackZex instance = new TrackInfoResponseV1DataAcceptedItemTrackZex();

    public Builder trC(Long trC) {
      instance.trC = trC;
      return this;
    }

    public Builder trN(String trN) {
      instance.trN = trN;
      return this;
    }

    public TrackInfoResponseV1DataAcceptedItemTrackZex build() {
      return instance;
    }
  }
}
