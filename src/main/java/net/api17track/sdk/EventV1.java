package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Legacy v1 compact tracking event object. */
public final class EventV1 implements Json.JsonSerializable {
  private String a;
  private String b;
  private String c;
  private String d;
  private String z;

  public String a() {
    return a;
  }

  public String b() {
    return b;
  }

  public String c() {
    return c;
  }

  public String d() {
    return d;
  }

  public String z() {
    return z;
  }

  public static EventV1 fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    EventV1 out = new EventV1();
    out.a = Json.asString(map.get("a"));
    out.b = Json.asString(map.get("b"));
    out.c = Json.asString(map.get("c"));
    out.d = Json.asString(map.get("d"));
    out.z = Json.asString(map.get("z"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (a != null) {
      map.put("a", a);
    }
    if (b != null) {
      map.put("b", b);
    }
    if (c != null) {
      map.put("c", c);
    }
    if (d != null) {
      map.put("d", d);
    }
    if (z != null) {
      map.put("z", z);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final EventV1 instance = new EventV1();

    public Builder a(String a) {
      instance.a = a;
      return this;
    }

    public Builder b(String b) {
      instance.b = b;
      return this;
    }

    public Builder c(String c) {
      instance.c = c;
      return this;
    }

    public Builder d(String d) {
      instance.d = d;
      return this;
    }

    public Builder z(String z) {
      instance.z = z;
      return this;
    }

    public EventV1 build() {
      return instance;
    }
  }
}
