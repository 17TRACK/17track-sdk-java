package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Carrier metadata. */
public final class ProviderMeta implements Json.JsonSerializable {
  private Long key;
  private String name;
  private String alias;
  private String tel;
  private String homepage;
  private String country;

  public Long key() {
    return key;
  }

  public String name() {
    return name;
  }

  public String alias() {
    return alias;
  }

  public String tel() {
    return tel;
  }

  public String homepage() {
    return homepage;
  }

  public String country() {
    return country;
  }

  public static ProviderMeta fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    ProviderMeta out = new ProviderMeta();
    out.key = Json.asLong(map.get("key"));
    out.name = Json.asString(map.get("name"));
    out.alias = Json.asString(map.get("alias"));
    out.tel = Json.asString(map.get("tel"));
    out.homepage = Json.asString(map.get("homepage"));
    out.country = Json.asString(map.get("country"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (key != null) {
      map.put("key", key);
    }
    if (name != null) {
      map.put("name", name);
    }
    if (alias != null) {
      map.put("alias", alias);
    }
    if (tel != null) {
      map.put("tel", tel);
    }
    if (homepage != null) {
      map.put("homepage", homepage);
    }
    if (country != null) {
      map.put("country", country);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final ProviderMeta instance = new ProviderMeta();

    public Builder key(Long key) {
      instance.key = key;
      return this;
    }

    public Builder name(String name) {
      instance.name = name;
      return this;
    }

    public Builder alias(String alias) {
      instance.alias = alias;
      return this;
    }

    public Builder tel(String tel) {
      instance.tel = tel;
      return this;
    }

    public Builder homepage(String homepage) {
      instance.homepage = homepage;
      return this;
    }

    public Builder country(String country) {
      instance.country = country;
      return this;
    }

    public ProviderMeta build() {
      return instance;
    }
  }
}
