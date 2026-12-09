package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AwbTrackInfoResponseData implements Json.JsonSerializable {
  private List<AwbTrackInfoDetail> accepted;
  private List<AwbRejectedItem> rejected;

  public List<AwbTrackInfoDetail> accepted() {
    return accepted;
  }

  public List<AwbRejectedItem> rejected() {
    return rejected;
  }

  public static AwbTrackInfoResponseData fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbTrackInfoResponseData out = new AwbTrackInfoResponseData();
    out.accepted = Json.mapList(map.get("accepted"), __e -> AwbTrackInfoDetail.fromJson(__e));
    out.rejected = Json.mapList(map.get("rejected"), __e -> AwbRejectedItem.fromJson(__e));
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
    private final AwbTrackInfoResponseData instance = new AwbTrackInfoResponseData();

    public Builder accepted(List<AwbTrackInfoDetail> accepted) {
      instance.accepted = accepted;
      return this;
    }

    public Builder rejected(List<AwbRejectedItem> rejected) {
      instance.rejected = rejected;
      return this;
    }

    public AwbTrackInfoResponseData build() {
      return instance;
    }
  }
}
