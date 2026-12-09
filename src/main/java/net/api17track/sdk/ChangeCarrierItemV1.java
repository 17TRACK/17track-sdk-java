package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ChangeCarrierItemV1 implements Json.JsonSerializable {
  private String number;
  private Long carrierOld;
  private Long carrierNew;
  private Long finalCarrierOld;
  private Long finalCarrierNew;

  public String number() {
    return number;
  }

  public Long carrierOld() {
    return carrierOld;
  }

  public Long carrierNew() {
    return carrierNew;
  }

  public Long finalCarrierOld() {
    return finalCarrierOld;
  }

  public Long finalCarrierNew() {
    return finalCarrierNew;
  }

  public static ChangeCarrierItemV1 fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    ChangeCarrierItemV1 out = new ChangeCarrierItemV1();
    out.number = Json.asString(map.get("number"));
    out.carrierOld = Json.asLong(map.get("carrier_old"));
    out.carrierNew = Json.asLong(map.get("carrier_new"));
    out.finalCarrierOld = Json.asLong(map.get("final_carrier_old"));
    out.finalCarrierNew = Json.asLong(map.get("final_carrier_new"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    map.put("number", number);
    if (carrierOld != null) {
      map.put("carrier_old", carrierOld);
    }
    map.put("carrier_new", carrierNew);
    if (finalCarrierOld != null) {
      map.put("final_carrier_old", finalCarrierOld);
    }
    if (finalCarrierNew != null) {
      map.put("final_carrier_new", finalCarrierNew);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final ChangeCarrierItemV1 instance = new ChangeCarrierItemV1();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder carrierOld(Long carrierOld) {
      instance.carrierOld = carrierOld;
      return this;
    }

    public Builder carrierNew(Long carrierNew) {
      instance.carrierNew = carrierNew;
      return this;
    }

    public Builder finalCarrierOld(Long finalCarrierOld) {
      instance.finalCarrierOld = finalCarrierOld;
      return this;
    }

    public Builder finalCarrierNew(Long finalCarrierNew) {
      instance.finalCarrierNew = finalCarrierNew;
      return this;
    }

    public ChangeCarrierItemV1 build() {
      return instance;
    }
  }
}
