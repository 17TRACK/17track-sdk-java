package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class TrackListQueryV1 implements Json.JsonSerializable {
  private String number;
  private Long carrier;
  private String registerTimeFrom;
  private String registerTimeTo;
  private String trackingTimeFrom;
  private String trackingTimeTo;
  private String pushTimeFrom;
  private String pushTimeTo;
  private TrackListQueryV1PushState pushState;
  private String stopTimeFrom;
  private String stopTimeTo;
  private TrackInfoResponseV1DataAcceptedItemTrackE packageState;
  private TrackListQueryV1TrackingState trackingState;
  private Long pageNo;

  public String number() {
    return number;
  }

  public Long carrier() {
    return carrier;
  }

  public String registerTimeFrom() {
    return registerTimeFrom;
  }

  public String registerTimeTo() {
    return registerTimeTo;
  }

  public String trackingTimeFrom() {
    return trackingTimeFrom;
  }

  public String trackingTimeTo() {
    return trackingTimeTo;
  }

  public String pushTimeFrom() {
    return pushTimeFrom;
  }

  public String pushTimeTo() {
    return pushTimeTo;
  }

  public TrackListQueryV1PushState pushState() {
    return pushState;
  }

  public String stopTimeFrom() {
    return stopTimeFrom;
  }

  public String stopTimeTo() {
    return stopTimeTo;
  }

  public TrackInfoResponseV1DataAcceptedItemTrackE packageState() {
    return packageState;
  }

  public TrackListQueryV1TrackingState trackingState() {
    return trackingState;
  }

  public Long pageNo() {
    return pageNo;
  }

  public static TrackListQueryV1 fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackListQueryV1 out = new TrackListQueryV1();
    out.number = Json.asString(map.get("number"));
    out.carrier = Json.asLong(map.get("carrier"));
    out.registerTimeFrom = Json.asString(map.get("register_time_from"));
    out.registerTimeTo = Json.asString(map.get("register_time_to"));
    out.trackingTimeFrom = Json.asString(map.get("tracking_time_from"));
    out.trackingTimeTo = Json.asString(map.get("tracking_time_to"));
    out.pushTimeFrom = Json.asString(map.get("push_time_from"));
    out.pushTimeTo = Json.asString(map.get("push_time_to"));
    out.pushState = TrackListQueryV1PushState.fromJson(map.get("push_state"));
    out.stopTimeFrom = Json.asString(map.get("stop_time_from"));
    out.stopTimeTo = Json.asString(map.get("stop_time_to"));
    out.packageState = TrackInfoResponseV1DataAcceptedItemTrackE.fromJson(map.get("package_state"));
    out.trackingState = TrackListQueryV1TrackingState.fromJson(map.get("tracking_state"));
    out.pageNo = Json.asLong(map.get("page_no"));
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
    if (registerTimeFrom != null) {
      map.put("register_time_from", registerTimeFrom);
    }
    if (registerTimeTo != null) {
      map.put("register_time_to", registerTimeTo);
    }
    if (trackingTimeFrom != null) {
      map.put("tracking_time_from", trackingTimeFrom);
    }
    if (trackingTimeTo != null) {
      map.put("tracking_time_to", trackingTimeTo);
    }
    if (pushTimeFrom != null) {
      map.put("push_time_from", pushTimeFrom);
    }
    if (pushTimeTo != null) {
      map.put("push_time_to", pushTimeTo);
    }
    if (pushState != null) {
      map.put("push_state", pushState);
    }
    if (stopTimeFrom != null) {
      map.put("stop_time_from", stopTimeFrom);
    }
    if (stopTimeTo != null) {
      map.put("stop_time_to", stopTimeTo);
    }
    if (packageState != null) {
      map.put("package_state", packageState);
    }
    if (trackingState != null) {
      map.put("tracking_state", trackingState);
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
    private final TrackListQueryV1 instance = new TrackListQueryV1();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder carrier(Long carrier) {
      instance.carrier = carrier;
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

    public Builder trackingTimeFrom(String trackingTimeFrom) {
      instance.trackingTimeFrom = trackingTimeFrom;
      return this;
    }

    public Builder trackingTimeTo(String trackingTimeTo) {
      instance.trackingTimeTo = trackingTimeTo;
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

    public Builder pushState(TrackListQueryV1PushState pushState) {
      instance.pushState = pushState;
      return this;
    }

    public Builder stopTimeFrom(String stopTimeFrom) {
      instance.stopTimeFrom = stopTimeFrom;
      return this;
    }

    public Builder stopTimeTo(String stopTimeTo) {
      instance.stopTimeTo = stopTimeTo;
      return this;
    }

    public Builder packageState(TrackInfoResponseV1DataAcceptedItemTrackE packageState) {
      instance.packageState = packageState;
      return this;
    }

    public Builder trackingState(TrackListQueryV1TrackingState trackingState) {
      instance.trackingState = trackingState;
      return this;
    }

    public Builder pageNo(Long pageNo) {
      instance.pageNo = pageNo;
      return this;
    }

    public TrackListQueryV1 build() {
      return instance;
    }
  }
}
