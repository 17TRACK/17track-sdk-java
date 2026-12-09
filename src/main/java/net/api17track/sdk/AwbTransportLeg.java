package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Flight segment schedule and actual timestamps. */
public final class AwbTransportLeg implements Json.JsonSerializable {
  private String flightNo;
  private String std;
  private String sta;
  private String etd;
  private String eta;
  private String atd;
  private String ata;
  private String utd;
  private String uta;
  private String originIata;
  private String origin;
  private String destinationIata;
  private String destination;
  private Long pieces;
  private String weight;
  private String weightUnit;
  private String volume;
  private String volumeUnit;
  private String status;

  public String flightNo() {
    return flightNo;
  }

  public String std() {
    return std;
  }

  public String sta() {
    return sta;
  }

  public String etd() {
    return etd;
  }

  public String eta() {
    return eta;
  }

  public String atd() {
    return atd;
  }

  public String ata() {
    return ata;
  }

  public String utd() {
    return utd;
  }

  public String uta() {
    return uta;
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

  public String status() {
    return status;
  }

  public static AwbTransportLeg fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AwbTransportLeg out = new AwbTransportLeg();
    out.flightNo = Json.asString(map.get("flight_no"));
    out.std = Json.asString(map.get("std"));
    out.sta = Json.asString(map.get("sta"));
    out.etd = Json.asString(map.get("etd"));
    out.eta = Json.asString(map.get("eta"));
    out.atd = Json.asString(map.get("atd"));
    out.ata = Json.asString(map.get("ata"));
    out.utd = Json.asString(map.get("utd"));
    out.uta = Json.asString(map.get("uta"));
    out.originIata = Json.asString(map.get("origin_iata"));
    out.origin = Json.asString(map.get("origin"));
    out.destinationIata = Json.asString(map.get("destination_iata"));
    out.destination = Json.asString(map.get("destination"));
    out.pieces = Json.asLong(map.get("pieces"));
    out.weight = Json.asString(map.get("weight"));
    out.weightUnit = Json.asString(map.get("weight_unit"));
    out.volume = Json.asString(map.get("volume"));
    out.volumeUnit = Json.asString(map.get("volume_unit"));
    out.status = Json.asString(map.get("status"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (flightNo != null) {
      map.put("flight_no", flightNo);
    }
    if (std != null) {
      map.put("std", std);
    }
    if (sta != null) {
      map.put("sta", sta);
    }
    if (etd != null) {
      map.put("etd", etd);
    }
    if (eta != null) {
      map.put("eta", eta);
    }
    if (atd != null) {
      map.put("atd", atd);
    }
    if (ata != null) {
      map.put("ata", ata);
    }
    if (utd != null) {
      map.put("utd", utd);
    }
    if (uta != null) {
      map.put("uta", uta);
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
    if (status != null) {
      map.put("status", status);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final AwbTransportLeg instance = new AwbTransportLeg();

    public Builder flightNo(String flightNo) {
      instance.flightNo = flightNo;
      return this;
    }

    public Builder std(String std) {
      instance.std = std;
      return this;
    }

    public Builder sta(String sta) {
      instance.sta = sta;
      return this;
    }

    public Builder etd(String etd) {
      instance.etd = etd;
      return this;
    }

    public Builder eta(String eta) {
      instance.eta = eta;
      return this;
    }

    public Builder atd(String atd) {
      instance.atd = atd;
      return this;
    }

    public Builder ata(String ata) {
      instance.ata = ata;
      return this;
    }

    public Builder utd(String utd) {
      instance.utd = utd;
      return this;
    }

    public Builder uta(String uta) {
      instance.uta = uta;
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

    public Builder status(String status) {
      instance.status = status;
      return this;
    }

    public AwbTransportLeg build() {
      return instance;
    }
  }
}
