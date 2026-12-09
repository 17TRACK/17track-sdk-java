package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class AwbTrackInfoDetailTrackInfo implements Json.JsonSerializable {
  private AwbTrackInfoDetailTrackInfoActive active;
  private AwbTrackInfoDetailTrackInfoShipment shipment;

  public AwbTrackInfoDetailTrackInfoActive active() {
    return active;
  }

  public AwbTrackInfoDetailTrackInfoShipment shipment() {
    return shipment;
  }

  public static AwbTrackInfoDetailTrackInfo fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbTrackInfoDetailTrackInfo out = new AwbTrackInfoDetailTrackInfo();
    out.active = AwbTrackInfoDetailTrackInfoActive.fromJson(map.get("active"));
    out.shipment = AwbTrackInfoDetailTrackInfoShipment.fromJson(map.get("shipment"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (active != null) {
      map.put("active", active);
    }
    if (shipment != null) {
      map.put("shipment", shipment);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final AwbTrackInfoDetailTrackInfo instance = new AwbTrackInfoDetailTrackInfo();

    public Builder active(AwbTrackInfoDetailTrackInfoActive active) {
      instance.active = active;
      return this;
    }

    public Builder shipment(AwbTrackInfoDetailTrackInfoShipment shipment) {
      instance.shipment = shipment;
      return this;
    }

    public AwbTrackInfoDetailTrackInfo build() {
      return instance;
    }
  }
}
