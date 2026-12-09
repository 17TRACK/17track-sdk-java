package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AwbTrackListResponseData implements Json.JsonSerializable {
  private List<AwbTrackListItem> accepted;

  public List<AwbTrackListItem> accepted() {
    return accepted;
  }

  public static AwbTrackListResponseData fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbTrackListResponseData out = new AwbTrackListResponseData();
    out.accepted = Json.mapList(map.get("accepted"), __e -> AwbTrackListItem.fromJson(__e));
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
    private final AwbTrackListResponseData instance = new AwbTrackListResponseData();

    public Builder accepted(List<AwbTrackListItem> accepted) {
      instance.accepted = accepted;
      return this;
    }

    public AwbTrackListResponseData build() {
      return instance;
    }
  }
}
