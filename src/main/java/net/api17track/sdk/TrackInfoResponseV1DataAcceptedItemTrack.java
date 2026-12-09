package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Legacy v1 compact tracking structure. */
public final class TrackInfoResponseV1DataAcceptedItemTrack implements Json.JsonSerializable {
  private Long w1;
  private Long w2;
  private Long b;
  private Long c;
  private EventV1 z0;
  private List<EventV1> z1;
  private List<EventV1> z2;
  private List<EventV1> z9;
  private Long ygt1;
  private Long ygt2;
  private Long ygt9;
  private String ylt1;
  private String ylt2;
  private String ylt9;
  private Long is1;
  private Long is2;
  private String ln1;
  private String ln2;
  private String ln9;
  private Long hs;
  private TrackInfoResponseV1DataAcceptedItemTrackE e;
  private Long f;
  private String yt;
  private TrackInfoResponseV1DataAcceptedItemTrackZex zex;

  public Long w1() {
    return w1;
  }

  public Long w2() {
    return w2;
  }

  public Long b() {
    return b;
  }

  public Long c() {
    return c;
  }

  public EventV1 z0() {
    return z0;
  }

  public List<EventV1> z1() {
    return z1;
  }

  public List<EventV1> z2() {
    return z2;
  }

  public List<EventV1> z9() {
    return z9;
  }

  public Long ygt1() {
    return ygt1;
  }

  public Long ygt2() {
    return ygt2;
  }

  public Long ygt9() {
    return ygt9;
  }

  public String ylt1() {
    return ylt1;
  }

  public String ylt2() {
    return ylt2;
  }

  public String ylt9() {
    return ylt9;
  }

  public Long is1() {
    return is1;
  }

  public Long is2() {
    return is2;
  }

  public String ln1() {
    return ln1;
  }

  public String ln2() {
    return ln2;
  }

  public String ln9() {
    return ln9;
  }

  public Long hs() {
    return hs;
  }

  public TrackInfoResponseV1DataAcceptedItemTrackE e() {
    return e;
  }

  public Long f() {
    return f;
  }

  public String yt() {
    return yt;
  }

  public TrackInfoResponseV1DataAcceptedItemTrackZex zex() {
    return zex;
  }

  public static TrackInfoResponseV1DataAcceptedItemTrack fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackInfoResponseV1DataAcceptedItemTrack out = new TrackInfoResponseV1DataAcceptedItemTrack();
    out.w1 = Json.asLong(map.get("w1"));
    out.w2 = Json.asLong(map.get("w2"));
    out.b = Json.asLong(map.get("b"));
    out.c = Json.asLong(map.get("c"));
    out.z0 = EventV1.fromJson(map.get("z0"));
    out.z1 = Json.mapList(map.get("z1"), __e -> EventV1.fromJson(__e));
    out.z2 = Json.mapList(map.get("z2"), __e -> EventV1.fromJson(__e));
    out.z9 = Json.mapList(map.get("z9"), __e -> EventV1.fromJson(__e));
    out.ygt1 = Json.asLong(map.get("ygt1"));
    out.ygt2 = Json.asLong(map.get("ygt2"));
    out.ygt9 = Json.asLong(map.get("ygt9"));
    out.ylt1 = Json.asString(map.get("ylt1"));
    out.ylt2 = Json.asString(map.get("ylt2"));
    out.ylt9 = Json.asString(map.get("ylt9"));
    out.is1 = Json.asLong(map.get("is1"));
    out.is2 = Json.asLong(map.get("is2"));
    out.ln1 = Json.asString(map.get("ln1"));
    out.ln2 = Json.asString(map.get("ln2"));
    out.ln9 = Json.asString(map.get("ln9"));
    out.hs = Json.asLong(map.get("hs"));
    out.e = TrackInfoResponseV1DataAcceptedItemTrackE.fromJson(map.get("e"));
    out.f = Json.asLong(map.get("f"));
    out.yt = Json.asString(map.get("yt"));
    out.zex = TrackInfoResponseV1DataAcceptedItemTrackZex.fromJson(map.get("zex"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (w1 != null) {
      map.put("w1", w1);
    }
    if (w2 != null) {
      map.put("w2", w2);
    }
    if (b != null) {
      map.put("b", b);
    }
    if (c != null) {
      map.put("c", c);
    }
    if (z0 != null) {
      map.put("z0", z0);
    }
    if (z1 != null) {
      map.put("z1", z1);
    }
    if (z2 != null) {
      map.put("z2", z2);
    }
    if (z9 != null) {
      map.put("z9", z9);
    }
    if (ygt1 != null) {
      map.put("ygt1", ygt1);
    }
    if (ygt2 != null) {
      map.put("ygt2", ygt2);
    }
    if (ygt9 != null) {
      map.put("ygt9", ygt9);
    }
    if (ylt1 != null) {
      map.put("ylt1", ylt1);
    }
    if (ylt2 != null) {
      map.put("ylt2", ylt2);
    }
    if (ylt9 != null) {
      map.put("ylt9", ylt9);
    }
    if (is1 != null) {
      map.put("is1", is1);
    }
    if (is2 != null) {
      map.put("is2", is2);
    }
    if (ln1 != null) {
      map.put("ln1", ln1);
    }
    if (ln2 != null) {
      map.put("ln2", ln2);
    }
    if (ln9 != null) {
      map.put("ln9", ln9);
    }
    if (hs != null) {
      map.put("hs", hs);
    }
    if (e != null) {
      map.put("e", e);
    }
    if (f != null) {
      map.put("f", f);
    }
    if (yt != null) {
      map.put("yt", yt);
    }
    if (zex != null) {
      map.put("zex", zex);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackInfoResponseV1DataAcceptedItemTrack instance = new TrackInfoResponseV1DataAcceptedItemTrack();

    public Builder w1(Long w1) {
      instance.w1 = w1;
      return this;
    }

    public Builder w2(Long w2) {
      instance.w2 = w2;
      return this;
    }

    public Builder b(Long b) {
      instance.b = b;
      return this;
    }

    public Builder c(Long c) {
      instance.c = c;
      return this;
    }

    public Builder z0(EventV1 z0) {
      instance.z0 = z0;
      return this;
    }

    public Builder z1(List<EventV1> z1) {
      instance.z1 = z1;
      return this;
    }

    public Builder z2(List<EventV1> z2) {
      instance.z2 = z2;
      return this;
    }

    public Builder z9(List<EventV1> z9) {
      instance.z9 = z9;
      return this;
    }

    public Builder ygt1(Long ygt1) {
      instance.ygt1 = ygt1;
      return this;
    }

    public Builder ygt2(Long ygt2) {
      instance.ygt2 = ygt2;
      return this;
    }

    public Builder ygt9(Long ygt9) {
      instance.ygt9 = ygt9;
      return this;
    }

    public Builder ylt1(String ylt1) {
      instance.ylt1 = ylt1;
      return this;
    }

    public Builder ylt2(String ylt2) {
      instance.ylt2 = ylt2;
      return this;
    }

    public Builder ylt9(String ylt9) {
      instance.ylt9 = ylt9;
      return this;
    }

    public Builder is1(Long is1) {
      instance.is1 = is1;
      return this;
    }

    public Builder is2(Long is2) {
      instance.is2 = is2;
      return this;
    }

    public Builder ln1(String ln1) {
      instance.ln1 = ln1;
      return this;
    }

    public Builder ln2(String ln2) {
      instance.ln2 = ln2;
      return this;
    }

    public Builder ln9(String ln9) {
      instance.ln9 = ln9;
      return this;
    }

    public Builder hs(Long hs) {
      instance.hs = hs;
      return this;
    }

    public Builder e(TrackInfoResponseV1DataAcceptedItemTrackE e) {
      instance.e = e;
      return this;
    }

    public Builder f(Long f) {
      instance.f = f;
      return this;
    }

    public Builder yt(String yt) {
      instance.yt = yt;
      return this;
    }

    public Builder zex(TrackInfoResponseV1DataAcceptedItemTrackZex zex) {
      instance.zex = zex;
      return this;
    }

    public TrackInfoResponseV1DataAcceptedItemTrack build() {
      return instance;
    }
  }
}
