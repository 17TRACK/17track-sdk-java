package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Data items to update (tag and param). */
public final class ChangeInfoItemV1Items implements Json.JsonSerializable {
  private String tag;
  private String param;

  public String tag() {
    return tag;
  }

  public String param() {
    return param;
  }

  public static ChangeInfoItemV1Items fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    ChangeInfoItemV1Items out = new ChangeInfoItemV1Items();
    out.tag = Json.asString(map.get("tag"));
    out.param = Json.asString(map.get("param"));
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
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final ChangeInfoItemV1Items instance = new ChangeInfoItemV1Items();

    public Builder tag(String tag) {
      instance.tag = tag;
      return this;
    }

    public Builder param(String param) {
      instance.param = param;
      return this;
    }

    public ChangeInfoItemV1Items build() {
      return instance;
    }
  }
}
