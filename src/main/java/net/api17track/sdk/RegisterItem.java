package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class RegisterItem implements Json.JsonSerializable {
  private String number;
  private String lang;
  private String email;
  private String param;
  private String orderNo;
  private String orderTime;
  private Long carrier;
  private Long finalCarrier;
  private Boolean autoDetection;
  private String tag;
  private String remark;

  public String number() {
    return number;
  }

  public String lang() {
    return lang;
  }

  public String email() {
    return email;
  }

  public String param() {
    return param;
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
    out.email = Json.asString(map.get("email"));
    out.param = Json.asString(map.get("param"));
    out.orderNo = Json.asString(map.get("order_no"));
    out.orderTime = Json.asString(map.get("order_time"));
    out.carrier = Json.asLong(map.get("carrier"));
    out.finalCarrier = Json.asLong(map.get("final_carrier"));
    out.autoDetection = Json.asBoolean(map.get("auto_detection"));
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
    if (email != null) {
      map.put("email", email);
    }
    if (param != null) {
      map.put("param", param);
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

    public Builder email(String email) {
      instance.email = email;
      return this;
    }

    public Builder param(String param) {
      instance.param = param;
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
