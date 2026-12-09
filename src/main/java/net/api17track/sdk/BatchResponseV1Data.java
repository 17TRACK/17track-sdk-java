package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class BatchResponseV1Data implements Json.JsonSerializable {
  private List<TrackNumberRefV1> accepted;
  private List<RegisterResponseV1DataRejectedItem> rejected;

  public List<TrackNumberRefV1> accepted() {
    return accepted;
  }

  public List<RegisterResponseV1DataRejectedItem> rejected() {
    return rejected;
  }

  public static BatchResponseV1Data fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    BatchResponseV1Data out = new BatchResponseV1Data();
    out.accepted = Json.mapList(map.get("accepted"), __e -> TrackNumberRefV1.fromJson(__e));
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
    private final BatchResponseV1Data instance = new BatchResponseV1Data();

    public Builder accepted(List<TrackNumberRefV1> accepted) {
      instance.accepted = accepted;
      return this;
    }

    public Builder rejected(List<RegisterResponseV1DataRejectedItem> rejected) {
      instance.rejected = rejected;
      return this;
    }

    public BatchResponseV1Data build() {
      return instance;
    }
  }
}
