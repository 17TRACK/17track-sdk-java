package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class TrackListResponse implements Json.JsonSerializable {
  private TrackListResponsePage page;
  private Long code;
  private TrackListResponseData data;

  public TrackListResponsePage page() {
    return page;
  }

  public Long code() {
    return code;
  }

  public TrackListResponseData data() {
    return data;
  }

  public static TrackListResponse fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackListResponse out = new TrackListResponse();
    out.page = TrackListResponsePage.fromJson(map.get("page"));
    out.code = Json.asLong(map.get("code"));
    out.data = TrackListResponseData.fromJson(map.get("data"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (page != null) {
      map.put("page", page);
    }
    map.put("code", code);
    map.put("data", data);
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackListResponse instance = new TrackListResponse();

    public Builder page(TrackListResponsePage page) {
      instance.page = page;
      return this;
    }

    public Builder code(Long code) {
      instance.code = code;
      return this;
    }

    public Builder data(TrackListResponseData data) {
      instance.data = data;
      return this;
    }

    public TrackListResponse build() {
      return instance;
    }
  }
}
