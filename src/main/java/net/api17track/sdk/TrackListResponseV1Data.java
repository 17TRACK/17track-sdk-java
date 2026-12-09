package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TrackListResponseV1Data implements Json.JsonSerializable {
  private List<TrackListResponseV1DataAcceptedItem> accepted;
  private List<ErrorDetailV1> errors;

  public List<TrackListResponseV1DataAcceptedItem> accepted() {
    return accepted;
  }

  public List<ErrorDetailV1> errors() {
    return errors;
  }

  public static TrackListResponseV1Data fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackListResponseV1Data out = new TrackListResponseV1Data();
    out.accepted = Json.mapList(map.get("accepted"), __e -> TrackListResponseV1DataAcceptedItem.fromJson(__e));
    out.errors = Json.mapList(map.get("errors"), __e -> ErrorDetailV1.fromJson(__e));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (accepted != null) {
      map.put("accepted", accepted);
    }
    if (errors != null) {
      map.put("errors", errors);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackListResponseV1Data instance = new TrackListResponseV1Data();

    public Builder accepted(List<TrackListResponseV1DataAcceptedItem> accepted) {
      instance.accepted = accepted;
      return this;
    }

    public Builder errors(List<ErrorDetailV1> errors) {
      instance.errors = errors;
      return this;
    }

    public TrackListResponseV1Data build() {
      return instance;
    }
  }
}
