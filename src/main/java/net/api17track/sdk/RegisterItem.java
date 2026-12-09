package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class RegisterItem implements Json.JsonSerializable {
  private String number;
  private String lang;
  private RegisterItemTranslationMode translationMode;
  private String email;
  private String orderNo;
  private String orderTime;
  private Long carrier;
  private Long finalCarrier;
  private Boolean autoDetection;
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
  private String remark;

  public String number() {
    return number;
  }

  public String lang() {
    return lang;
  }

  public RegisterItemTranslationMode translationMode() {
    return translationMode;
  }

  public String email() {
    return email;
  }

  public String orderNo() {
    return orderNo;
  }

  public String orderTime() {
    return orderTime;
  }

  public Long carrier() {
    return carrier;
  }

  public Long finalCarrier() {
    return finalCarrier;
  }

  public Boolean autoDetection() {
    return autoDetection;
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

  public String remark() {
    return remark;
  }

  public static RegisterItem fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    RegisterItem out = new RegisterItem();
    out.number = Json.asString(map.get("number"));
    out.lang = Json.asString(map.get("lang"));
    out.translationMode = RegisterItemTranslationMode.fromJson(map.get("translation_mode"));
    out.email = Json.asString(map.get("email"));
    out.orderNo = Json.asString(map.get("order_no"));
    out.orderTime = Json.asString(map.get("order_time"));
    out.carrier = Json.asLong(map.get("carrier"));
    out.finalCarrier = Json.asLong(map.get("final_carrier"));
    out.autoDetection = Json.asBoolean(map.get("auto_detection"));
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
    out.remark = Json.asString(map.get("remark"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    map.put("number", number);
    if (lang != null) {
      map.put("lang", lang);
    }
    if (translationMode != null) {
      map.put("translation_mode", translationMode);
    }
    if (email != null) {
      map.put("email", email);
    }
    if (orderNo != null) {
      map.put("order_no", orderNo);
    }
    if (orderTime != null) {
      map.put("order_time", orderTime);
    }
    if (carrier != null) {
      map.put("carrier", carrier);
    }
    if (finalCarrier != null) {
      map.put("final_carrier", finalCarrier);
    }
    if (autoDetection != null) {
      map.put("auto_detection", autoDetection);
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
    if (remark != null) {
      map.put("remark", remark);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final RegisterItem instance = new RegisterItem();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder lang(String lang) {
      instance.lang = lang;
      return this;
    }

    public Builder translationMode(RegisterItemTranslationMode translationMode) {
      instance.translationMode = translationMode;
      return this;
    }

    public Builder email(String email) {
      instance.email = email;
      return this;
    }

    public Builder orderNo(String orderNo) {
      instance.orderNo = orderNo;
      return this;
    }

    public Builder orderTime(String orderTime) {
      instance.orderTime = orderTime;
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

    public Builder autoDetection(Boolean autoDetection) {
      instance.autoDetection = autoDetection;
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

    public Builder remark(String remark) {
      instance.remark = remark;
      return this;
    }

    public RegisterItem build() {
      return instance;
    }
  }
}
