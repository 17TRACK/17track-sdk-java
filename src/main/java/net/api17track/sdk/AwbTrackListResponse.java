package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class AwbTrackListResponse implements Json.JsonSerializable {
  private AwbTrackListResponsePage page;
  private Long code;
  private AwbTrackListResponseData data;

  public AwbTrackListResponsePage page() {
    return page;
  }

  public Long code() {
    return code;
  }

  public AwbTrackListResponseData data() {
    return data;
  }

  public static AwbTrackListResponse fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbTrackListResponse out = new AwbTrackListResponse();
    out.page = AwbTrackListResponsePage.fromJson(map.get("page"));
    out.code = Json.asLong(map.get("code"));
    out.data = AwbTrackListResponseData.fromJson(map.get("data"));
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
    private final AwbTrackListResponse instance = new AwbTrackListResponse();

    public Builder page(AwbTrackListResponsePage page) {
      instance.page = page;
      return this;
    }

    public Builder code(Long code) {
      instance.code = code;
      return this;
    }

    public Builder data(AwbTrackListResponseData data) {
      instance.data = data;
      return this;
    }

    public AwbTrackListResponse build() {
      return instance;
    }
  }
}
