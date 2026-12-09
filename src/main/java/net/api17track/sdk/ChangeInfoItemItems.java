package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Fields to modify (tag, param, lang). */
public final class ChangeInfoItemItems implements Json.JsonSerializable {
  private String tag;
  private String param;
  private String lang;

  public String tag() {
    return tag;
  }

  public String param() {
    return param;
  }

  public String lang() {
    return lang;
  }

  public static ChangeInfoItemItems fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    ChangeInfoItemItems out = new ChangeInfoItemItems();
    out.tag = Json.asString(map.get("tag"));
    out.param = Json.asString(map.get("param"));
    out.lang = Json.asString(map.get("lang"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (tag != null) {
      map.put("tag", tag);
    }
    if (param != null) {
      map.put("param", param);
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
    private final ChangeInfoItemItems instance = new ChangeInfoItemItems();

    public Builder tag(String tag) {
      instance.tag = tag;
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

    public ChangeInfoItemItems build() {
      return instance;
    }
  }
}
