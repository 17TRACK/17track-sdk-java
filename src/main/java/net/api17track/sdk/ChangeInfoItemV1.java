package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ChangeInfoItemV1 implements Json.JsonSerializable {
  private String number;
  private Long carrier;
  private ChangeInfoItemV1Items items;

  public String number() {
    return number;
  }

  public Long carrier() {
    return carrier;
  }

  public ChangeInfoItemV1Items items() {
    return items;
  }

  public static ChangeInfoItemV1 fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    ChangeInfoItemV1 out = new ChangeInfoItemV1();
    out.number = Json.asString(map.get("number"));
    out.carrier = Json.asLong(map.get("carrier"));
    out.items = ChangeInfoItemV1Items.fromJson(map.get("items"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    map.put("number", number);
    if (carrier != null) {
      map.put("carrier", carrier);
    }
    map.put("items", items);
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final ChangeInfoItemV1 instance = new ChangeInfoItemV1();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder carrier(Long carrier) {
      instance.carrier = carrier;
      return this;
    }

    public Builder items(ChangeInfoItemV1Items items) {
      instance.items = items;
      return this;
    }

    public ChangeInfoItemV1 build() {
      return instance;
    }
  }
}
