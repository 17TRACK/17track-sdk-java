package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class TrackListItem implements Json.JsonSerializable {
  private String number;
  private String param;
  private TrackListItemParamType paramType;
  private TrackListQueryDataOrigin dataOrigin;
  private Long carrier;
  private Long finalCarrier;
  private LatestStatusStatus packageStatus;
  private String shippingCountry;
  private String recipientCountry;
  private String registerTime;
  private TrackListQueryTrackingStatus trackingStatus;
  private String trackTime;
  private String pushTime;
  private TrackListQueryPushStatus pushStatus;
  private Long pushStatusCode;
  private String stopTrackTime;
  private TrackListItemStopTrackReason stopTrackReason;
  private Boolean isRetracked;
  private Long carrierChangeCount;
  private String tag;

  public String number() {
    return number;
  }

  public String param() {
    return param;
  }

  public TrackListItemParamType paramType() {
    return paramType;
  }

  public TrackListQueryDataOrigin dataOrigin() {
    return dataOrigin;
  }

  public Long carrier() {
    return carrier;
  }

  public Long finalCarrier() {
    return finalCarrier;
  }

  public LatestStatusStatus packageStatus() {
    return packageStatus;
  }

  public String shippingCountry() {
    return shippingCountry;
  }

  public String recipientCountry() {
    return recipientCountry;
  }

  public String registerTime() {
    return registerTime;
  }

  public TrackListQueryTrackingStatus trackingStatus() {
    return trackingStatus;
  }

  public String trackTime() {
    return trackTime;
  }

  public String pushTime() {
    return pushTime;
  }

  public TrackListQueryPushStatus pushStatus() {
    return pushStatus;
  }

  public Long pushStatusCode() {
    return pushStatusCode;
  }

  public String stopTrackTime() {
    return stopTrackTime;
  }

  public TrackListItemStopTrackReason stopTrackReason() {
    return stopTrackReason;
  }

  public Boolean isRetracked() {
    return isRetracked;
  }

  public Long carrierChangeCount() {
    return carrierChangeCount;
  }

  public String tag() {
    return tag;
  }

  public static TrackListItem fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackListItem out = new TrackListItem();
    out.number = Json.asString(map.get("number"));
    out.param = Json.asString(map.get("param"));
    out.paramType = TrackListItemParamType.fromJson(map.get("param_type"));
    out.dataOrigin = TrackListQueryDataOrigin.fromJson(map.get("data_origin"));
    out.carrier = Json.asLong(map.get("carrier"));
    out.finalCarrier = Json.asLong(map.get("final_carrier"));
    out.packageStatus = LatestStatusStatus.fromJson(map.get("package_status"));
    out.shippingCountry = Json.asString(map.get("shipping_country"));
    out.recipientCountry = Json.asString(map.get("recipient_country"));
    out.registerTime = Json.asString(map.get("register_time"));
    out.trackingStatus = TrackListQueryTrackingStatus.fromJson(map.get("tracking_status"));
    out.trackTime = Json.asString(map.get("track_time"));
    out.pushTime = Json.asString(map.get("push_time"));
    out.pushStatus = TrackListQueryPushStatus.fromJson(map.get("push_status"));
    out.pushStatusCode = Json.asLong(map.get("push_status_code"));
    out.stopTrackTime = Json.asString(map.get("stop_track_time"));
    out.stopTrackReason = TrackListItemStopTrackReason.fromJson(map.get("stop_track_reason"));
    out.isRetracked = Json.asBoolean(map.get("is_retracked"));
    out.carrierChangeCount = Json.asLong(map.get("carrier_change_count"));
    out.tag = Json.asString(map.get("tag"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (number != null) {
      map.put("number", number);
    }
    if (param != null) {
      map.put("param", param);
    }
    if (paramType != null) {
      map.put("param_type", paramType);
    }
    if (dataOrigin != null) {
      map.put("data_origin", dataOrigin);
    }
    if (carrier != null) {
      map.put("carrier", carrier);
    }
    if (finalCarrier != null) {
      map.put("final_carrier", finalCarrier);
    }
    if (packageStatus != null) {
      map.put("package_status", packageStatus);
    }
    if (shippingCountry != null) {
      map.put("shipping_country", shippingCountry);
    }
    if (recipientCountry != null) {
      map.put("recipient_country", recipientCountry);
    }
    if (registerTime != null) {
      map.put("register_time", registerTime);
    }
    if (trackingStatus != null) {
      map.put("tracking_status", trackingStatus);
    }
    if (trackTime != null) {
      map.put("track_time", trackTime);
    }
    if (pushTime != null) {
      map.put("push_time", pushTime);
    }
    if (pushStatus != null) {
      map.put("push_status", pushStatus);
    }
    if (pushStatusCode != null) {
      map.put("push_status_code", pushStatusCode);
    }
    if (stopTrackTime != null) {
      map.put("stop_track_time", stopTrackTime);
    }
    if (stopTrackReason != null) {
      map.put("stop_track_reason", stopTrackReason);
    }
    if (isRetracked != null) {
      map.put("is_retracked", isRetracked);
    }
    if (carrierChangeCount != null) {
      map.put("carrier_change_count", carrierChangeCount);
    }
    if (tag != null) {
      map.put("tag", tag);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackListItem instance = new TrackListItem();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder param(String param) {
      instance.param = param;
      return this;
    }

    public Builder paramType(TrackListItemParamType paramType) {
      instance.paramType = paramType;
      return this;
    }

    public Builder dataOrigin(TrackListQueryDataOrigin dataOrigin) {
      instance.dataOrigin = dataOrigin;
      return this;
    }

    public Builder carrier(Long carrier) {
      instance.carrier = carrier;
      return this;
    }

    public Builder finalCarrier(Long finalCarrier) {
      instance.finalCarrier = finalCarrier;
      return this;
    }

    public Builder packageStatus(LatestStatusStatus packageStatus) {
      instance.packageStatus = packageStatus;
      return this;
    }

    public Builder shippingCountry(String shippingCountry) {
      instance.shippingCountry = shippingCountry;
      return this;
    }

    public Builder recipientCountry(String recipientCountry) {
      instance.recipientCountry = recipientCountry;
      return this;
    }

    public Builder registerTime(String registerTime) {
      instance.registerTime = registerTime;
      return this;
    }

    public Builder trackingStatus(TrackListQueryTrackingStatus trackingStatus) {
      instance.trackingStatus = trackingStatus;
      return this;
    }

    public Builder trackTime(String trackTime) {
      instance.trackTime = trackTime;
      return this;
    }

    public Builder pushTime(String pushTime) {
      instance.pushTime = pushTime;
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

    public Builder stopTrackTime(String stopTrackTime) {
      instance.stopTrackTime = stopTrackTime;
      return this;
    }

    public Builder stopTrackReason(TrackListItemStopTrackReason stopTrackReason) {
      instance.stopTrackReason = stopTrackReason;
      return this;
    }

    public Builder isRetracked(Boolean isRetracked) {
      instance.isRetracked = isRetracked;
      return this;
    }

    public Builder carrierChangeCount(Long carrierChangeCount) {
      instance.carrierChangeCount = carrierChangeCount;
      return this;
    }

    public Builder tag(String tag) {
      instance.tag = tag;
      return this;
    }

    public TrackListItem build() {
      return instance;
    }
  }
}
