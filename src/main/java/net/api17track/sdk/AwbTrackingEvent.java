package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Airline cargo milestone or IATA Cargo-IMP status event. */
public final class AwbTrackingEvent implements Json.JsonSerializable {
  private String flightNo;
  private String statusCode;
  private String description;
  private String date;
  private Boolean planned;
  private String station;
  private Long pieces;
  private String weight;
  private String weightUnit;
  private String volume;
  private String volumeUnit;

  public String flightNo() {
    return flightNo;
  }

  public String statusCode() {
    return statusCode;
  }

  public String description() {
    return description;
  }

  public String date() {
    return date;
  }

  public Boolean planned() {
    return planned;
  }

  public String station() {
    return station;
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

  public static AwbTrackingEvent fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbTrackingEvent out = new AwbTrackingEvent();
    out.flightNo = Json.asString(map.get("flight_no"));
    out.statusCode = Json.asString(map.get("status_code"));
    out.description = Json.asString(map.get("description"));
    out.date = Json.asString(map.get("date"));
    out.planned = Json.asBoolean(map.get("planned"));
    out.station = Json.asString(map.get("station"));
    out.pieces = Json.asLong(map.get("pieces"));
    out.weight = Json.asString(map.get("weight"));
    out.weightUnit = Json.asString(map.get("weight_unit"));
    out.volume = Json.asString(map.get("volume"));
    out.volumeUnit = Json.asString(map.get("volume_unit"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (flightNo != null) {
      map.put("flight_no", flightNo);
    }
    if (statusCode != null) {
      map.put("status_code", statusCode);
    }
    if (description != null) {
      map.put("description", description);
    }
    if (date != null) {
      map.put("date", date);
    }
    if (planned != null) {
      map.put("planned", planned);
    }
    if (station != null) {
      map.put("station", station);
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
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final AwbTrackingEvent instance = new AwbTrackingEvent();

    public Builder flightNo(String flightNo) {
      instance.flightNo = flightNo;
      return this;
    }

    public Builder statusCode(String statusCode) {
      instance.statusCode = statusCode;
      return this;
    }

    public Builder description(String description) {
      instance.description = description;
      return this;
    }

    public Builder date(String date) {
      instance.date = date;
      return this;
    }

    public Builder planned(Boolean planned) {
      instance.planned = planned;
      return this;
    }

    public Builder station(String station) {
      instance.station = station;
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

    public AwbTrackingEvent build() {
      return instance;
    }
  }
}
