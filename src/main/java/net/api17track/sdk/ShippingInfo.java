package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Origin and destination location details. */
public final class ShippingInfo implements Json.JsonSerializable {
  private AddressInfo shipperAddress;
  private AddressInfo recipientAddress;

  public AddressInfo shipperAddress() {
    return shipperAddress;
  }

  public AddressInfo recipientAddress() {
    return recipientAddress;
  }

  public static ShippingInfo fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    ShippingInfo out = new ShippingInfo();
    out.shipperAddress = AddressInfo.fromJson(map.get("shipper_address"));
    out.recipientAddress = AddressInfo.fromJson(map.get("recipient_address"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (shipperAddress != null) {
      map.put("shipper_address", shipperAddress);
    }
    if (recipientAddress != null) {
      map.put("recipient_address", recipientAddress);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final ShippingInfo instance = new ShippingInfo();

    public Builder shipperAddress(AddressInfo shipperAddress) {
      instance.shipperAddress = shipperAddress;
      return this;
    }

    public Builder recipientAddress(AddressInfo recipientAddress) {
      instance.recipientAddress = recipientAddress;
      return this;
    }

    public ShippingInfo build() {
      return instance;
    }
  }
}
