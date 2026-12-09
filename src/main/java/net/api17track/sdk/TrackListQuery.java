package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class TrackListQuery implements Json.JsonSerializable {
  private String number;
  private Long carrier;
  private TrackListQueryDataOrigin dataOrigin;
  private LatestStatusStatus packageStatus;
  private String registerTimeFrom;
  private String registerTimeTo;
  private TrackListQueryTrackingStatus trackingStatus;
  private Boolean syncStatus;
  private String trackTimeFrom;
  private String trackTimeTo;
  private String pushTimeFrom;
  private String pushTimeTo;
  private TrackListQueryPushStatus pushStatus;
  private Long pushStatusCode;
  private String stopTrackTimeFrom;
  private String stopTrackTimeTo;
  private Long pageNo;
  private TrackListQueryOrderBy orderBy;

  public String number() {
    return number;
  }

  public Long carrier() {
    return carrier;
  }

  public TrackListQueryDataOrigin dataOrigin() {
    return dataOrigin;
  }

  public LatestStatusStatus packageStatus() {
    return packageStatus;
  }

  public String registerTimeFrom() {
    return registerTimeFrom;
  }

  public String registerTimeTo() {
    return registerTimeTo;
  }

  public TrackListQueryTrackingStatus trackingStatus() {
    return trackingStatus;
  }

  public Boolean syncStatus() {
    return syncStatus;
  }

  public String trackTimeFrom() {
    return trackTimeFrom;
  }

  public String trackTimeTo() {
    return trackTimeTo;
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

  public Long pushStatusCode() {
    return pushStatusCode;
  }

  public String stopTrackTimeFrom() {
    return stopTrackTimeFrom;
  }

  public String stopTrackTimeTo() {
    return stopTrackTimeTo;
  }

  public Long pageNo() {
    return pageNo;
  }

  public TrackListQueryOrderBy orderBy() {
    return orderBy;
  }

  public static TrackListQuery fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackListQuery out = new TrackListQuery();
    out.number = Json.asString(map.get("number"));
    out.carrier = Json.asLong(map.get("carrier"));
    out.dataOrigin = TrackListQueryDataOrigin.fromJson(map.get("data_origin"));
    out.packageStatus = LatestStatusStatus.fromJson(map.get("package_status"));
    out.registerTimeFrom = Json.asString(map.get("register_time_from"));
    out.registerTimeTo = Json.asString(map.get("register_time_to"));
    out.trackingStatus = TrackListQueryTrackingStatus.fromJson(map.get("tracking_status"));
    out.syncStatus = Json.asBoolean(map.get("sync_status"));
    out.trackTimeFrom = Json.asString(map.get("track_time_from"));
    out.trackTimeTo = Json.asString(map.get("track_time_to"));
    out.pushTimeFrom = Json.asString(map.get("push_time_from"));
    out.pushTimeTo = Json.asString(map.get("push_time_to"));
    out.pushStatus = TrackListQueryPushStatus.fromJson(map.get("push_status"));
    out.pushStatusCode = Json.asLong(map.get("push_status_code"));
    out.stopTrackTimeFrom = Json.asString(map.get("stop_track_time_from"));
    out.stopTrackTimeTo = Json.asString(map.get("stop_track_time_to"));
    out.pageNo = Json.asLong(map.get("page_no"));
    out.orderBy = TrackListQueryOrderBy.fromJson(map.get("order_by"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (number != null) {
      map.put("number", number);
    }
    if (carrier != null) {
      map.put("carrier", carrier);
    }
    if (dataOrigin != null) {
      map.put("data_origin", dataOrigin);
    }
    if (packageStatus != null) {
      map.put("package_status", packageStatus);
    }
    if (registerTimeFrom != null) {
      map.put("register_time_from", registerTimeFrom);
    }
    if (registerTimeTo != null) {
      map.put("register_time_to", registerTimeTo);
    }
    if (trackingStatus != null) {
      map.put("tracking_status", trackingStatus);
    }
    if (syncStatus != null) {
      map.put("sync_status", syncStatus);
    }
    if (trackTimeFrom != null) {
      map.put("track_time_from", trackTimeFrom);
    }
    if (trackTimeTo != null) {
      map.put("track_time_to", trackTimeTo);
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
    if (pushStatusCode != null) {
      map.put("push_status_code", pushStatusCode);
    }
    if (stopTrackTimeFrom != null) {
      map.put("stop_track_time_from", stopTrackTimeFrom);
    }
    if (stopTrackTimeTo != null) {
      map.put("stop_track_time_to", stopTrackTimeTo);
    }
    if (pageNo != null) {
      map.put("page_no", pageNo);
    }
    if (orderBy != null) {
      map.put("order_by", orderBy);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackListQuery instance = new TrackListQuery();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder carrier(Long carrier) {
      instance.carrier = carrier;
      return this;
    }

    public Builder dataOrigin(TrackListQueryDataOrigin dataOrigin) {
      instance.dataOrigin = dataOrigin;
      return this;
    }

    public Builder packageStatus(LatestStatusStatus packageStatus) {
      instance.packageStatus = packageStatus;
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

    public Builder trackingStatus(TrackListQueryTrackingStatus trackingStatus) {
      instance.trackingStatus = trackingStatus;
      return this;
    }

    public Builder syncStatus(Boolean syncStatus) {
      instance.syncStatus = syncStatus;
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

    public Builder pushStatusCode(Long pushStatusCode) {
      instance.pushStatusCode = pushStatusCode;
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

    public Builder pageNo(Long pageNo) {
      instance.pageNo = pageNo;
      return this;
    }

    public Builder orderBy(TrackListQueryOrderBy orderBy) {
      instance.orderBy = orderBy;
      return this;
    }

    public TrackListQuery build() {
      return instance;
    }
  }
}
