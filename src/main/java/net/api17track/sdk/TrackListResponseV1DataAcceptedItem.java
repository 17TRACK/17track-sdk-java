package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class TrackListResponseV1DataAcceptedItem implements Json.JsonSerializable {
  private String number;
  private Long w1;
  private Long w2;
  private Long b;
  private Long c;
  private Long e;
  private String rt;
  private String tt;
  private String pt;
  private Long ps;
  private String st;
  private Long sr;
  private Boolean ir;
  private Boolean ts;
  private Long mc;
  private String tag;

  public String number() {
    return number;
  }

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

  public Long e() {
    return e;
  }

  public String rt() {
    return rt;
  }

  public String tt() {
    return tt;
  }

  public String pt() {
    return pt;
  }

  public Long ps() {
    return ps;
  }

  public String st() {
    return st;
  }

  public Long sr() {
    return sr;
  }

  public Boolean ir() {
    return ir;
  }

  public Boolean ts() {
    return ts;
  }

  public Long mc() {
    return mc;
  }

  public String tag() {
    return tag;
  }

  public static TrackListResponseV1DataAcceptedItem fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackListResponseV1DataAcceptedItem out = new TrackListResponseV1DataAcceptedItem();
    out.number = Json.asString(map.get("number"));
    out.w1 = Json.asLong(map.get("w1"));
    out.w2 = Json.asLong(map.get("w2"));
    out.b = Json.asLong(map.get("b"));
    out.c = Json.asLong(map.get("c"));
    out.e = Json.asLong(map.get("e"));
    out.rt = Json.asString(map.get("rt"));
    out.tt = Json.asString(map.get("tt"));
    out.pt = Json.asString(map.get("pt"));
    out.ps = Json.asLong(map.get("ps"));
    out.st = Json.asString(map.get("st"));
    out.sr = Json.asLong(map.get("sr"));
    out.ir = Json.asBoolean(map.get("ir"));
    out.ts = Json.asBoolean(map.get("ts"));
    out.mc = Json.asLong(map.get("mc"));
    out.tag = Json.asString(map.get("tag"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (number != null) {
      map.put("number", number);
    }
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
    if (e != null) {
      map.put("e", e);
    }
    if (rt != null) {
      map.put("rt", rt);
    }
    if (tt != null) {
      map.put("tt", tt);
    }
    if (pt != null) {
      map.put("pt", pt);
    }
    if (ps != null) {
      map.put("ps", ps);
    }
    if (st != null) {
      map.put("st", st);
    }
    if (sr != null) {
      map.put("sr", sr);
    }
    if (ir != null) {
      map.put("ir", ir);
    }
    if (ts != null) {
      map.put("ts", ts);
    }
    if (mc != null) {
      map.put("mc", mc);
    }
    if (tag != null) {
      map.put("tag", tag);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackListResponseV1DataAcceptedItem instance = new TrackListResponseV1DataAcceptedItem();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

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

    public Builder e(Long e) {
      instance.e = e;
      return this;
    }

    public Builder rt(String rt) {
      instance.rt = rt;
      return this;
    }

    public Builder tt(String tt) {
      instance.tt = tt;
      return this;
    }

    public Builder pt(String pt) {
      instance.pt = pt;
      return this;
    }

    public Builder ps(Long ps) {
      instance.ps = ps;
      return this;
    }

    public Builder st(String st) {
      instance.st = st;
      return this;
    }

    public Builder sr(Long sr) {
      instance.sr = sr;
      return this;
    }

    public Builder ir(Boolean ir) {
      instance.ir = ir;
      return this;
    }

    public Builder ts(Boolean ts) {
      instance.ts = ts;
      return this;
    }

    public Builder mc(Long mc) {
      instance.mc = mc;
      return this;
    }

    public Builder tag(String tag) {
      instance.tag = tag;
      return this;
    }

    public TrackListResponseV1DataAcceptedItem build() {
      return instance;
    }
  }
}
