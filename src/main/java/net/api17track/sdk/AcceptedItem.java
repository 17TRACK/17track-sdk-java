package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class AcceptedItem implements Json.JsonSerializable {
  private Long origin;
  private String number;
  private Long carrier;
  private String tag;
  private String email;
  private String lang;

  public Long origin() {
    return origin;
  }

  public String number() {
    return number;
  }

  public Long carrier() {
    return carrier;
  }

  public String tag() {
    return tag;
  }

  public String email() {
    return email;
  }

  public String lang() {
    return lang;
  }

  public static AcceptedItem fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AcceptedItem out = new AcceptedItem();
    out.origin = Json.asLong(map.get("origin"));
    out.number = Json.asString(map.get("number"));
    out.carrier = Json.asLong(map.get("carrier"));
    out.tag = Json.asString(map.get("tag"));
    out.email = Json.asString(map.get("email"));
    out.lang = Json.asString(map.get("lang"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (origin != null) {
      map.put("origin", origin);
    }
    if (number != null) {
      map.put("number", number);
    }
    if (carrier != null) {
      map.put("carrier", carrier);
    }
    if (tag != null) {
      map.put("tag", tag);
    }
    if (email != null) {
      map.put("email", email);
    }
    if (lang != null) {
      map.put("lang", lang);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final AcceptedItem instance = new AcceptedItem();

    public Builder origin(Long origin) {
      instance.origin = origin;
      return this;
    }

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder carrier(Long carrier) {
      instance.carrier = carrier;
      return this;
    }

    public Builder tag(String tag) {
      instance.tag = tag;
      return this;
    }

    public Builder email(String email) {
      instance.email = email;
      return this;
    }

    public Builder lang(String lang) {
      instance.lang = lang;
      return this;
    }

    public AcceptedItem build() {
      return instance;
    }
  }
}
