package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Full shipment synchronization status, basic AWB info, flight segments, and tracking events. */
public final class AwbTrackInfoDetailTrackInfoShipment implements Json.JsonSerializable {
  private Long latestHash;
  private String latestSyncStatus;
  private String latestSyncTime;
  private AwbTrackInfoDetailTrackInfoShipmentLatestStatus latestStatus;
  private AwbBasicInfo awbInfo;
  private List<AwbTransportLeg> awbTransportInfos;
  private List<AwbTrackingEvent> awbTrackingInfos;

  public Long latestHash() {
    return latestHash;
  }

  public String latestSyncStatus() {
    return latestSyncStatus;
  }

  public String latestSyncTime() {
    return latestSyncTime;
  }

  public AwbTrackInfoDetailTrackInfoShipmentLatestStatus latestStatus() {
    return latestStatus;
  }

  public AwbBasicInfo awbInfo() {
    return awbInfo;
  }

  public List<AwbTransportLeg> awbTransportInfos() {
    return awbTransportInfos;
  }

  public List<AwbTrackingEvent> awbTrackingInfos() {
    return awbTrackingInfos;
  }

  public static AwbTrackInfoDetailTrackInfoShipment fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbTrackInfoDetailTrackInfoShipment out = new AwbTrackInfoDetailTrackInfoShipment();
    out.latestHash = Json.asLong(map.get("latest_hash"));
    out.latestSyncStatus = Json.asString(map.get("latest_sync_status"));
    out.latestSyncTime = Json.asString(map.get("latest_sync_time"));
    out.latestStatus = AwbTrackInfoDetailTrackInfoShipmentLatestStatus.fromJson(map.get("latest_status"));
    out.awbInfo = AwbBasicInfo.fromJson(map.get("awb_info"));
    out.awbTransportInfos = Json.mapList(map.get("awb_transport_infos"), __e -> AwbTransportLeg.fromJson(__e));
    out.awbTrackingInfos = Json.mapList(map.get("awb_tracking_infos"), __e -> AwbTrackingEvent.fromJson(__e));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (latestHash != null) {
      map.put("latest_hash", latestHash);
    }
    if (latestSyncStatus != null) {
      map.put("latest_sync_status", latestSyncStatus);
    }
    if (latestSyncTime != null) {
      map.put("latest_sync_time", latestSyncTime);
    }
    if (latestStatus != null) {
      map.put("latest_status", latestStatus);
    }
    if (awbInfo != null) {
      map.put("awb_info", awbInfo);
    }
    if (awbTransportInfos != null) {
      map.put("awb_transport_infos", awbTransportInfos);
    }
    if (awbTrackingInfos != null) {
      map.put("awb_tracking_infos", awbTrackingInfos);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final AwbTrackInfoDetailTrackInfoShipment instance = new AwbTrackInfoDetailTrackInfoShipment();

    public Builder latestHash(Long latestHash) {
      instance.latestHash = latestHash;
      return this;
    }

    public Builder latestSyncStatus(String latestSyncStatus) {
      instance.latestSyncStatus = latestSyncStatus;
      return this;
    }

    public Builder latestSyncTime(String latestSyncTime) {
      instance.latestSyncTime = latestSyncTime;
      return this;
    }

    public Builder latestStatus(AwbTrackInfoDetailTrackInfoShipmentLatestStatus latestStatus) {
      instance.latestStatus = latestStatus;
      return this;
    }

    public Builder awbInfo(AwbBasicInfo awbInfo) {
      instance.awbInfo = awbInfo;
      return this;
    }

    public Builder awbTransportInfos(List<AwbTransportLeg> awbTransportInfos) {
      instance.awbTransportInfos = awbTransportInfos;
      return this;
    }

    public Builder awbTrackingInfos(List<AwbTrackingEvent> awbTrackingInfos) {
      instance.awbTrackingInfos = awbTrackingInfos;
      return this;
    }

    public AwbTrackInfoDetailTrackInfoShipment build() {
      return instance;
    }
  }
}
