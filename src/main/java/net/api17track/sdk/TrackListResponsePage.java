package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Pagination metadata. */
public final class TrackListResponsePage implements Json.JsonSerializable {
  private Long dataTotal;
  private Long pageTotal;
  private Long pageNo;
  private Long pageSize;

  public Long dataTotal() {
    return dataTotal;
  }

  public Long pageTotal() {
    return pageTotal;
  }

  public Long pageNo() {
    return pageNo;
  }

  public Long pageSize() {
    return pageSize;
  }

  public static TrackListResponsePage fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackListResponsePage out = new TrackListResponsePage();
    out.dataTotal = Json.asLong(map.get("data_total"));
    out.pageTotal = Json.asLong(map.get("page_total"));
    out.pageNo = Json.asLong(map.get("page_no"));
    out.pageSize = Json.asLong(map.get("page_size"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (dataTotal != null) {
      map.put("data_total", dataTotal);
    }
    if (pageTotal != null) {
      map.put("page_total", pageTotal);
    }
    if (pageNo != null) {
      map.put("page_no", pageNo);
    }
    if (pageSize != null) {
      map.put("page_size", pageSize);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackListResponsePage instance = new TrackListResponsePage();

    public Builder dataTotal(Long dataTotal) {
      instance.dataTotal = dataTotal;
      return this;
    }

    public Builder pageTotal(Long pageTotal) {
      instance.pageTotal = pageTotal;
      return this;
    }

    public Builder pageNo(Long pageNo) {
      instance.pageNo = pageNo;
      return this;
    }

    public Builder pageSize(Long pageSize) {
      instance.pageSize = pageSize;
      return this;
    }

    public TrackListResponsePage build() {
      return instance;
    }
  }
}
