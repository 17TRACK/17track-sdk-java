package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ChangeCarrierAcceptedItem implements Json.JsonSerializable {
  private String number;
  private Long carrier;
  private Long finalCarrier;

  public String number() {
    return number;
  }

  public Long carrier() {
    return carrier;
  }

  public Long finalCarrier() {
    return finalCarrier;
  }

  public static ChangeCarrierAcceptedItem fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    ChangeCarrierAcceptedItem out = new ChangeCarrierAcceptedItem();
    out.number = Json.asString(map.get("number"));
    out.carrier = Json.asLong(map.get("carrier"));
    out.finalCarrier = Json.asLong(map.get("final_carrier"));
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
    if (finalCarrier != null) {
      map.put("final_carrier", finalCarrier);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final ChangeCarrierAcceptedItem instance = new ChangeCarrierAcceptedItem();

    public Builder number(String number) {
      instance.number = number;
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

    public ChangeCarrierAcceptedItem build() {
      return instance;
    }
  }
}
