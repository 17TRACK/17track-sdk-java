package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TrackInfoResponseV1Data implements Json.JsonSerializable {
  private List<TrackInfoResponseV1DataAcceptedItem> accepted;
  private List<RegisterResponseV1DataRejectedItem> rejected;

  public List<TrackInfoResponseV1DataAcceptedItem> accepted() {
    return accepted;
  }

  public List<RegisterResponseV1DataRejectedItem> rejected() {
    return rejected;
  }

  public static TrackInfoResponseV1Data fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackInfoResponseV1Data out = new TrackInfoResponseV1Data();
    out.accepted = Json.mapList(map.get("accepted"), __e -> TrackInfoResponseV1DataAcceptedItem.fromJson(__e));
    out.rejected = Json.mapList(map.get("rejected"), __e -> RegisterResponseV1DataRejectedItem.fromJson(__e));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (accepted != null) {
      map.put("accepted", accepted);
    }
    if (rejected != null) {
      map.put("rejected", rejected);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackInfoResponseV1Data instance = new TrackInfoResponseV1Data();

    public Builder accepted(List<TrackInfoResponseV1DataAcceptedItem> accepted) {
      instance.accepted = accepted;
      return this;
    }

    public Builder rejected(List<RegisterResponseV1DataRejectedItem> rejected) {
      instance.rejected = rejected;
      return this;
    }

    public TrackInfoResponseV1Data build() {
      return instance;
    }
  }
}
