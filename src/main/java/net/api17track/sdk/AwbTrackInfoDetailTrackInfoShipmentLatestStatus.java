package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class AwbTrackInfoDetailTrackInfoShipmentLatestStatus implements Json.JsonSerializable {
  private AwbTrackListQueryPackageStatus status;

  public AwbTrackListQueryPackageStatus status() {
    return status;
  }

  public static AwbTrackInfoDetailTrackInfoShipmentLatestStatus fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbTrackInfoDetailTrackInfoShipmentLatestStatus out = new AwbTrackInfoDetailTrackInfoShipmentLatestStatus();
    out.status = AwbTrackListQueryPackageStatus.fromJson(map.get("status"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (status != null) {
      map.put("status", status);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final AwbTrackInfoDetailTrackInfoShipmentLatestStatus instance = new AwbTrackInfoDetailTrackInfoShipmentLatestStatus();

    public Builder status(AwbTrackListQueryPackageStatus status) {
      instance.status = status;
      return this;
    }

    public AwbTrackInfoDetailTrackInfoShipmentLatestStatus build() {
      return instance;
    }
  }
}
