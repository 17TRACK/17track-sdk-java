package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class AwbTrackListQuery implements Json.JsonSerializable {
  private String number;
  private String icao;
  private String registerTimeFrom;
  private String registerTimeTo;
  private String trackTimeFrom;
  private String trackTimeTo;
  private TrackListQueryTrackingStatus trackingStatus;
  private String pushTimeFrom;
  private String pushTimeTo;
  private TrackListQueryPushStatus pushStatus;
  private String stopTrackTimeFrom;
  private String stopTrackTimeTo;
  private AwbTrackListQueryPackageStatus packageStatus;
  private TrackListQueryOrderBy orderBy;
  private Long pageNo;

  public String number() {
    return number;
  }

  public String icao() {
    return icao;
  }

  public String registerTimeFrom() {
    return registerTimeFrom;
  }

  public String registerTimeTo() {
    return registerTimeTo;
  }

  public String trackTimeFrom() {
    return trackTimeFrom;
  }

  public String trackTimeTo() {
    return trackTimeTo;
  }

  public TrackListQueryTrackingStatus trackingStatus() {
    return trackingStatus;
  }

  public String pushTimeFrom() {
    return pushTimeFrom;
  }

  public String pushTimeTo() {
    return pushTimeTo;
  }

  public TrackListQueryPushStatus pushStatus() {
    return pushStatus;
  }

  public String stopTrackTimeFrom() {
    return stopTrackTimeFrom;
  }

  public String stopTrackTimeTo() {
    return stopTrackTimeTo;
  }

  public AwbTrackListQueryPackageStatus packageStatus() {
    return packageStatus;
  }

  public TrackListQueryOrderBy orderBy() {
    return orderBy;
  }

  public Long pageNo() {
    return pageNo;
  }

  public static AwbTrackListQuery fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbTrackListQuery out = new AwbTrackListQuery();
    out.number = Json.asString(map.get("number"));
    out.icao = Json.asString(map.get("icao"));
    out.registerTimeFrom = Json.asString(map.get("register_time_from"));
    out.registerTimeTo = Json.asString(map.get("register_time_to"));
    out.trackTimeFrom = Json.asString(map.get("track_time_from"));
    out.trackTimeTo = Json.asString(map.get("track_time_to"));
    out.trackingStatus = TrackListQueryTrackingStatus.fromJson(map.get("tracking_status"));
    out.pushTimeFrom = Json.asString(map.get("push_time_from"));
    out.pushTimeTo = Json.asString(map.get("push_time_to"));
    out.pushStatus = TrackListQueryPushStatus.fromJson(map.get("push_status"));
    out.stopTrackTimeFrom = Json.asString(map.get("stop_track_time_from"));
    out.stopTrackTimeTo = Json.asString(map.get("stop_track_time_to"));
    out.packageStatus = AwbTrackListQueryPackageStatus.fromJson(map.get("package_status"));
    out.orderBy = TrackListQueryOrderBy.fromJson(map.get("order_by"));
    out.pageNo = Json.asLong(map.get("page_no"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (number != null) {
      map.put("number", number);
    }
    if (icao != null) {
      map.put("icao", icao);
    }
    if (registerTimeFrom != null) {
      map.put("register_time_from", registerTimeFrom);
    }
    if (registerTimeTo != null) {
      map.put("register_time_to", registerTimeTo);
    }
    if (trackTimeFrom != null) {
      map.put("track_time_from", trackTimeFrom);
    }
    if (trackTimeTo != null) {
      map.put("track_time_to", trackTimeTo);
    }
    if (trackingStatus != null) {
      map.put("tracking_status", trackingStatus);
    }
    if (pushTimeFrom != null) {
      map.put("push_time_from", pushTimeFrom);
    }
    if (pushTimeTo != null) {
      map.put("push_time_to", pushTimeTo);
    }
    if (pushStatus != null) {
      map.put("push_status", pushStatus);
    }
    if (stopTrackTimeFrom != null) {
      map.put("stop_track_time_from", stopTrackTimeFrom);
    }
    if (stopTrackTimeTo != null) {
      map.put("stop_track_time_to", stopTrackTimeTo);
    }
    if (packageStatus != null) {
      map.put("package_status", packageStatus);
    }
    if (orderBy != null) {
      map.put("order_by", orderBy);
    }
    if (pageNo != null) {
      map.put("page_no", pageNo);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final AwbTrackListQuery instance = new AwbTrackListQuery();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder icao(String icao) {
      instance.icao = icao;
      return this;
    }

    public Builder registerTimeFrom(String registerTimeFrom) {
      instance.registerTimeFrom = registerTimeFrom;
      return this;
    }

    public Builder registerTimeTo(String registerTimeTo) {
      instance.registerTimeTo = registerTimeTo;
      return this;
    }

    public Builder trackTimeFrom(String trackTimeFrom) {
      instance.trackTimeFrom = trackTimeFrom;
      return this;
    }

    public Builder trackTimeTo(String trackTimeTo) {
      instance.trackTimeTo = trackTimeTo;
      return this;
    }

    public Builder trackingStatus(TrackListQueryTrackingStatus trackingStatus) {
      instance.trackingStatus = trackingStatus;
      return this;
    }

    public Builder pushTimeFrom(String pushTimeFrom) {
      instance.pushTimeFrom = pushTimeFrom;
      return this;
    }

    public Builder pushTimeTo(String pushTimeTo) {
      instance.pushTimeTo = pushTimeTo;
      return this;
    }

    public Builder pushStatus(TrackListQueryPushStatus pushStatus) {
      instance.pushStatus = pushStatus;
      return this;
    }

    public Builder stopTrackTimeFrom(String stopTrackTimeFrom) {
      instance.stopTrackTimeFrom = stopTrackTimeFrom;
      return this;
    }

    public Builder stopTrackTimeTo(String stopTrackTimeTo) {
      instance.stopTrackTimeTo = stopTrackTimeTo;
      return this;
    }

    public Builder packageStatus(AwbTrackListQueryPackageStatus packageStatus) {
      instance.packageStatus = packageStatus;
      return this;
    }

    public Builder orderBy(TrackListQueryOrderBy orderBy) {
      instance.orderBy = orderBy;
      return this;
    }

    public Builder pageNo(Long pageNo) {
      instance.pageNo = pageNo;
      return this;
    }

    public AwbTrackListQuery build() {
      return instance;
    }
  }
}
