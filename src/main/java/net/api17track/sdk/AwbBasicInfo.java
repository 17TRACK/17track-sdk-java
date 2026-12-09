package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Basic Air Waybill metadata. */
public final class AwbBasicInfo implements Json.JsonSerializable {
  private String name;
  private Long pieces;
  private String weight;
  private String weightUnit;
  private String volume;
  private String volumeUnit;
  private String originIata;
  private String origin;
  private String destinationIata;
  private String destination;
  private String shipper;
  private String shipperPhone;
  private String consignee;
  private String consigneePhone;
  private String status;

  public String name() {
    return name;
  }

  public Long pieces() {
    return pieces;
  }

  public String weight() {
    return weight;
  }

  public String weightUnit() {
    return weightUnit;
  }

  public String volume() {
    return volume;
  }

  public String volumeUnit() {
    return volumeUnit;
  }

  public String originIata() {
    return originIata;
  }

  public String origin() {
    return origin;
  }

  public String destinationIata() {
    return destinationIata;
  }

  public String destination() {
    return destination;
  }

  public String shipper() {
    return shipper;
  }

  public String shipperPhone() {
    return shipperPhone;
  }

  public String consignee() {
    return consignee;
  }

  public String consigneePhone() {
    return consigneePhone;
  }

  public String status() {
    return status;
  }

  public static AwbBasicInfo fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbBasicInfo out = new AwbBasicInfo();
    out.name = Json.asString(map.get("name"));
    out.pieces = Json.asLong(map.get("pieces"));
    out.weight = Json.asString(map.get("weight"));
    out.weightUnit = Json.asString(map.get("weight_unit"));
    out.volume = Json.asString(map.get("volume"));
    out.volumeUnit = Json.asString(map.get("volume_unit"));
    out.originIata = Json.asString(map.get("origin_iata"));
    out.origin = Json.asString(map.get("origin"));
    out.destinationIata = Json.asString(map.get("destination_iata"));
    out.destination = Json.asString(map.get("destination"));
    out.shipper = Json.asString(map.get("shipper"));
    out.shipperPhone = Json.asString(map.get("shipper_phone"));
    out.consignee = Json.asString(map.get("consignee"));
    out.consigneePhone = Json.asString(map.get("consignee_phone"));
    out.status = Json.asString(map.get("status"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (name != null) {
      map.put("name", name);
    }
    if (pieces != null) {
      map.put("pieces", pieces);
    }
    if (weight != null) {
      map.put("weight", weight);
    }
    if (weightUnit != null) {
      map.put("weight_unit", weightUnit);
    }
    if (volume != null) {
      map.put("volume", volume);
    }
    if (volumeUnit != null) {
      map.put("volume_unit", volumeUnit);
    }
    if (originIata != null) {
      map.put("origin_iata", originIata);
    }
    if (origin != null) {
      map.put("origin", origin);
    }
    if (destinationIata != null) {
      map.put("destination_iata", destinationIata);
    }
    if (destination != null) {
      map.put("destination", destination);
    }
    if (shipper != null) {
      map.put("shipper", shipper);
    }
    if (shipperPhone != null) {
      map.put("shipper_phone", shipperPhone);
    }
    if (consignee != null) {
      map.put("consignee", consignee);
    }
    if (consigneePhone != null) {
      map.put("consignee_phone", consigneePhone);
    }
    if (status != null) {
      map.put("status", status);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final AwbBasicInfo instance = new AwbBasicInfo();

    public Builder name(String name) {
      instance.name = name;
      return this;
    }

    public Builder pieces(Long pieces) {
      instance.pieces = pieces;
      return this;
    }

    public Builder weight(String weight) {
      instance.weight = weight;
      return this;
    }

    public Builder weightUnit(String weightUnit) {
      instance.weightUnit = weightUnit;
      return this;
    }

    public Builder volume(String volume) {
      instance.volume = volume;
      return this;
    }

    public Builder volumeUnit(String volumeUnit) {
      instance.volumeUnit = volumeUnit;
      return this;
    }

    public Builder originIata(String originIata) {
      instance.originIata = originIata;
      return this;
    }

    public Builder origin(String origin) {
      instance.origin = origin;
      return this;
    }

    public Builder destinationIata(String destinationIata) {
      instance.destinationIata = destinationIata;
      return this;
    }

    public Builder destination(String destination) {
      instance.destination = destination;
      return this;
    }

    public Builder shipper(String shipper) {
      instance.shipper = shipper;
      return this;
    }

    public Builder shipperPhone(String shipperPhone) {
      instance.shipperPhone = shipperPhone;
      return this;
    }

    public Builder consignee(String consignee) {
      instance.consignee = consignee;
      return this;
    }

    public Builder consigneePhone(String consigneePhone) {
      instance.consigneePhone = consigneePhone;
      return this;
    }

    public Builder status(String status) {
      instance.status = status;
      return this;
    }

    public AwbBasicInfo build() {
      return instance;
    }
  }
}
