package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AwbBatchResponseData implements Json.JsonSerializable {
  private List<AwbAcceptedItem> accepted;
  private List<AwbRejectedItem> rejected;

  public List<AwbAcceptedItem> accepted() {
    return accepted;
  }

  public List<AwbRejectedItem> rejected() {
    return rejected;
  }

  public static AwbBatchResponseData fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbBatchResponseData out = new AwbBatchResponseData();
    out.accepted = Json.mapList(map.get("accepted"), __e -> AwbAcceptedItem.fromJson(__e));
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
    private final AwbBatchResponseData instance = new AwbBatchResponseData();

    public Builder accepted(List<AwbAcceptedItem> accepted) {
      instance.accepted = accepted;
      return this;
    }

    public Builder rejected(List<AwbRejectedItem> rejected) {
      instance.rejected = rejected;
      return this;
    }

    public AwbBatchResponseData build() {
      return instance;
    }
  }
}
