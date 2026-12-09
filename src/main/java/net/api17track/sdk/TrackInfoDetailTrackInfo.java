package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Normalized shipment tracking payload. */
public final class TrackInfoDetailTrackInfo implements Json.JsonSerializable {
  private ShippingInfo shippingInfo;
  private LatestStatus latestStatus;
  private TrackEvent latestEvent;
  private TimeMetrics timeMetrics;
  private List<MilestoneItem> milestone;
  private MiscInfo miscInfo;
  private TrackInfoDetailTrackInfoTracking tracking;

  public ShippingInfo shippingInfo() {
    return shippingInfo;
  }

  public LatestStatus latestStatus() {
    return latestStatus;
  }

  public TrackEvent latestEvent() {
    return latestEvent;
  }

  public TimeMetrics timeMetrics() {
    return timeMetrics;
  }

  public List<MilestoneItem> milestone() {
    return milestone;
  }

  public MiscInfo miscInfo() {
    return miscInfo;
  }

  public TrackInfoDetailTrackInfoTracking tracking() {
    return tracking;
  }

  public static TrackInfoDetailTrackInfo fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackInfoDetailTrackInfo out = new TrackInfoDetailTrackInfo();
    out.shippingInfo = ShippingInfo.fromJson(map.get("shipping_info"));
    out.latestStatus = LatestStatus.fromJson(map.get("latest_status"));
    out.latestEvent = TrackEvent.fromJson(map.get("latest_event"));
    out.timeMetrics = TimeMetrics.fromJson(map.get("time_metrics"));
    out.milestone = Json.mapList(map.get("milestone"), __e -> MilestoneItem.fromJson(__e));
    out.miscInfo = MiscInfo.fromJson(map.get("misc_info"));
    out.tracking = TrackInfoDetailTrackInfoTracking.fromJson(map.get("tracking"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (shippingInfo != null) {
      map.put("shipping_info", shippingInfo);
    }
    if (latestStatus != null) {
      map.put("latest_status", latestStatus);
    }
    if (latestEvent != null) {
      map.put("latest_event", latestEvent);
    }
    if (timeMetrics != null) {
      map.put("time_metrics", timeMetrics);
    }
    if (milestone != null) {
      map.put("milestone", milestone);
    }
    if (miscInfo != null) {
      map.put("misc_info", miscInfo);
    }
    if (tracking != null) {
      map.put("tracking", tracking);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackInfoDetailTrackInfo instance = new TrackInfoDetailTrackInfo();

    public Builder shippingInfo(ShippingInfo shippingInfo) {
      instance.shippingInfo = shippingInfo;
      return this;
    }

    public Builder latestStatus(LatestStatus latestStatus) {
      instance.latestStatus = latestStatus;
      return this;
    }

    public Builder latestEvent(TrackEvent latestEvent) {
      instance.latestEvent = latestEvent;
      return this;
    }

    public Builder timeMetrics(TimeMetrics timeMetrics) {
      instance.timeMetrics = timeMetrics;
      return this;
    }

    public Builder milestone(List<MilestoneItem> milestone) {
      instance.milestone = milestone;
      return this;
    }

    public Builder miscInfo(MiscInfo miscInfo) {
      instance.miscInfo = miscInfo;
      return this;
    }

    public Builder tracking(TrackInfoDetailTrackInfoTracking tracking) {
      instance.tracking = tracking;
      return this;
    }

    public TrackInfoDetailTrackInfo build() {
      return instance;
    }
  }
}
