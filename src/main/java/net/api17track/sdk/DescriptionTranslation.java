package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Translated event description node. */
public final class DescriptionTranslation implements Json.JsonSerializable {
  private String lang;
  private String description;

  public String lang() {
    return lang;
  }

  public String description() {
    return description;
  }

  public static DescriptionTranslation fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    DescriptionTranslation out = new DescriptionTranslation();
    out.lang = Json.asString(map.get("lang"));
    out.description = Json.asString(map.get("description"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (lang != null) {
      map.put("lang", lang);
    }
    if (description != null) {
      map.put("description", description);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final DescriptionTranslation instance = new DescriptionTranslation();

    public Builder lang(String lang) {
      instance.lang = lang;
      return this;
    }

    public Builder description(String description) {
      instance.description = description;
      return this;
    }

    public DescriptionTranslation build() {
      return instance;
    }
  }
}
