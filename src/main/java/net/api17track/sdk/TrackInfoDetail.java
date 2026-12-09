package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class TrackInfoDetail implements Json.JsonSerializable {
  private String number;
  private Long carrier;
  private String param;
  private String lang;
  private String originCountry;
  private String shipDate;
  private String destinationPostalCode;
  private String destinationCountry;
  private String destinationCity;
  private String shipper;
  private String consignee;
  private String phoneNumberLast4;
  private String phoneNumber;
  private String cpfOrCnpj;
  private SpecialTrackingInfo specialTrackingInfo;
  private String tag;
  private TrackInfoDetailTrackInfo trackInfo;

  public String number() {
    return number;
  }

  public Long carrier() {
    return carrier;
  }

  public String param() {
    return param;
  }

  public String lang() {
    return lang;
  }

  public String originCountry() {
    return originCountry;
  }

  public String shipDate() {
    return shipDate;
  }

  public String destinationPostalCode() {
    return destinationPostalCode;
  }

  public String destinationCountry() {
    return destinationCountry;
  }

  public String destinationCity() {
    return destinationCity;
  }

  public String shipper() {
    return shipper;
  }

  public String consignee() {
    return consignee;
  }

  public String phoneNumberLast4() {
    return phoneNumberLast4;
  }

  public String phoneNumber() {
    return phoneNumber;
  }

  public String cpfOrCnpj() {
    return cpfOrCnpj;
  }

  public SpecialTrackingInfo specialTrackingInfo() {
    return specialTrackingInfo;
  }

  public String tag() {
    return tag;
  }

  public TrackInfoDetailTrackInfo trackInfo() {
    return trackInfo;
  }

  public static TrackInfoDetail fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackInfoDetail out = new TrackInfoDetail();
    out.number = Json.asString(map.get("number"));
    out.carrier = Json.asLong(map.get("carrier"));
    out.param = Json.asString(map.get("param"));
    out.lang = Json.asString(map.get("lang"));
    out.originCountry = Json.asString(map.get("origin_country"));
    out.shipDate = Json.asString(map.get("ship_date"));
    out.destinationPostalCode = Json.asString(map.get("destination_postal_code"));
    out.destinationCountry = Json.asString(map.get("destination_country"));
    out.destinationCity = Json.asString(map.get("destination_city"));
    out.shipper = Json.asString(map.get("shipper"));
    out.consignee = Json.asString(map.get("consignee"));
    out.phoneNumberLast4 = Json.asString(map.get("phone_number_last_4"));
    out.phoneNumber = Json.asString(map.get("phone_number"));
    out.cpfOrCnpj = Json.asString(map.get("cpf_or_cnpj"));
    out.specialTrackingInfo = SpecialTrackingInfo.fromJson(map.get("special_tracking_info"));
    out.tag = Json.asString(map.get("tag"));
    out.trackInfo = TrackInfoDetailTrackInfo.fromJson(map.get("track_info"));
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
    if (param != null) {
      map.put("param", param);
    }
    if (lang != null) {
      map.put("lang", lang);
    }
    if (originCountry != null) {
      map.put("origin_country", originCountry);
    }
    if (shipDate != null) {
      map.put("ship_date", shipDate);
    }
    if (destinationPostalCode != null) {
      map.put("destination_postal_code", destinationPostalCode);
    }
    if (destinationCountry != null) {
      map.put("destination_country", destinationCountry);
    }
    if (destinationCity != null) {
      map.put("destination_city", destinationCity);
    }
    if (shipper != null) {
      map.put("shipper", shipper);
    }
    if (consignee != null) {
      map.put("consignee", consignee);
    }
    if (phoneNumberLast4 != null) {
      map.put("phone_number_last_4", phoneNumberLast4);
    }
    if (phoneNumber != null) {
      map.put("phone_number", phoneNumber);
    }
    if (cpfOrCnpj != null) {
      map.put("cpf_or_cnpj", cpfOrCnpj);
    }
    if (specialTrackingInfo != null) {
      map.put("special_tracking_info", specialTrackingInfo);
    }
    if (tag != null) {
      map.put("tag", tag);
    }
    if (trackInfo != null) {
      map.put("track_info", trackInfo);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackInfoDetail instance = new TrackInfoDetail();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder carrier(Long carrier) {
      instance.carrier = carrier;
      return this;
    }

    public Builder param(String param) {
      instance.param = param;
      return this;
    }

    public Builder lang(String lang) {
      instance.lang = lang;
      return this;
    }

    public Builder originCountry(String originCountry) {
      instance.originCountry = originCountry;
      return this;
    }

    public Builder shipDate(String shipDate) {
      instance.shipDate = shipDate;
      return this;
    }

    public Builder destinationPostalCode(String destinationPostalCode) {
      instance.destinationPostalCode = destinationPostalCode;
      return this;
    }

    public Builder destinationCountry(String destinationCountry) {
      instance.destinationCountry = destinationCountry;
      return this;
    }

    public Builder destinationCity(String destinationCity) {
      instance.destinationCity = destinationCity;
      return this;
    }

    public Builder shipper(String shipper) {
      instance.shipper = shipper;
      return this;
    }

    public Builder consignee(String consignee) {
      instance.consignee = consignee;
      return this;
    }

    public Builder phoneNumberLast4(String phoneNumberLast4) {
      instance.phoneNumberLast4 = phoneNumberLast4;
      return this;
    }

    public Builder phoneNumber(String phoneNumber) {
      instance.phoneNumber = phoneNumber;
      return this;
    }

    public Builder cpfOrCnpj(String cpfOrCnpj) {
      instance.cpfOrCnpj = cpfOrCnpj;
      return this;
    }

    public Builder specialTrackingInfo(SpecialTrackingInfo specialTrackingInfo) {
      instance.specialTrackingInfo = specialTrackingInfo;
      return this;
    }

    public Builder tag(String tag) {
      instance.tag = tag;
      return this;
    }

    public Builder trackInfo(TrackInfoDetailTrackInfo trackInfo) {
      instance.trackInfo = trackInfo;
      return this;
    }

    public TrackInfoDetail build() {
      return instance;
    }
  }
}
