package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TrackListResponseData implements Json.JsonSerializable {
  private List<TrackListItem> accepted;

  public List<TrackListItem> accepted() {
    return accepted;
  }

  public static TrackListResponseData fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackListResponseData out = new TrackListResponseData();
    out.accepted = Json.mapList(map.get("accepted"), __e -> TrackListItem.fromJson(__e));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (accepted != null) {
      map.put("accepted", accepted);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackListResponseData instance = new TrackListResponseData();

    public Builder accepted(List<TrackListItem> accepted) {
      instance.accepted = accepted;
      return this;
    }

    public TrackListResponseData build() {
      return instance;
    }
  }
}
