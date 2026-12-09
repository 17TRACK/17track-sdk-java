package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ChangeInfoItem implements Json.JsonSerializable {
  private String number;
  private Long carrier;
  private ChangeInfoItemItems items;

  public String number() {
    return number;
  }

  public Long carrier() {
    return carrier;
  }

  public ChangeInfoItemItems items() {
    return items;
  }

  public static ChangeInfoItem fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    ChangeInfoItem out = new ChangeInfoItem();
    out.number = Json.asString(map.get("number"));
    out.carrier = Json.asLong(map.get("carrier"));
    out.items = ChangeInfoItemItems.fromJson(map.get("items"));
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
    private final ChangeInfoItem instance = new ChangeInfoItem();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder carrier(Long carrier) {
      instance.carrier = carrier;
      return this;
    }

    public Builder items(ChangeInfoItemItems items) {
      instance.items = items;
      return this;
    }

    public ChangeInfoItem build() {
      return instance;
    }
  }
}
