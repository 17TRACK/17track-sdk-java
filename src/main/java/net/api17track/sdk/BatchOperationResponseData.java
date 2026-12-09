package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class BatchOperationResponseData implements Json.JsonSerializable {
  private List<TrackNumberRef> accepted;
  private List<RejectedItem> rejected;

  public List<TrackNumberRef> accepted() {
    return accepted;
  }

  public List<RejectedItem> rejected() {
    return rejected;
  }

  public static BatchOperationResponseData fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    BatchOperationResponseData out = new BatchOperationResponseData();
    out.accepted = Json.mapList(map.get("accepted"), __e -> TrackNumberRef.fromJson(__e));
    out.rejected = Json.mapList(map.get("rejected"), __e -> RejectedItem.fromJson(__e));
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
    private final BatchOperationResponseData instance = new BatchOperationResponseData();

    public Builder accepted(List<TrackNumberRef> accepted) {
      instance.accepted = accepted;
      return this;
    }

    public Builder rejected(List<RejectedItem> rejected) {
      instance.rejected = rejected;
      return this;
    }

    public BatchOperationResponseData build() {
      return instance;
    }
  }
}
