package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Estimated delivery date window. */
public final class EstimatedDeliveryDate implements Json.JsonSerializable {
  private String source;
  private String from;
  private String to;

  public String source() {
    return source;
  }

  public String from() {
    return from;
  }

  public String to() {
    return to;
  }

  public static EstimatedDeliveryDate fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    EstimatedDeliveryDate out = new EstimatedDeliveryDate();
    out.source = Json.asString(map.get("source"));
    out.from = Json.asString(map.get("from"));
    out.to = Json.asString(map.get("to"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (source != null) {
      map.put("source", source);
    }
    if (from != null) {
      map.put("from", from);
    }
    if (to != null) {
      map.put("to", to);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final EstimatedDeliveryDate instance = new EstimatedDeliveryDate();

    public Builder source(String source) {
      instance.source = source;
      return this;
    }

    public Builder from(String from) {
      instance.from = from;
      return this;
    }

    public Builder to(String to) {
      instance.to = to;
      return this;
    }

    public EstimatedDeliveryDate build() {
      return instance;
    }
  }
}
