package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Key shipping lifecycle milestone node. */
public final class MilestoneItem implements Json.JsonSerializable {
  private MilestoneItemKeyStage keyStage;
  private String timeIso;
  private String timeUtc;
  private TimeRaw timeRaw;

  public MilestoneItemKeyStage keyStage() {
    return keyStage;
  }

  public String timeIso() {
    return timeIso;
  }

  public String timeUtc() {
    return timeUtc;
  }

  public TimeRaw timeRaw() {
    return timeRaw;
  }

  public static MilestoneItem fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    MilestoneItem out = new MilestoneItem();
    out.keyStage = MilestoneItemKeyStage.fromJson(map.get("key_stage"));
    out.timeIso = Json.asString(map.get("time_iso"));
    out.timeUtc = Json.asString(map.get("time_utc"));
    out.timeRaw = TimeRaw.fromJson(map.get("time_raw"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (keyStage != null) {
      map.put("key_stage", keyStage);
    }
    if (timeIso != null) {
      map.put("time_iso", timeIso);
    }
    if (timeUtc != null) {
      map.put("time_utc", timeUtc);
    }
    if (timeRaw != null) {
      map.put("time_raw", timeRaw);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final MilestoneItem instance = new MilestoneItem();

    public Builder keyStage(MilestoneItemKeyStage keyStage) {
      instance.keyStage = keyStage;
      return this;
    }

    public Builder timeIso(String timeIso) {
      instance.timeIso = timeIso;
      return this;
    }

    public Builder timeUtc(String timeUtc) {
      instance.timeUtc = timeUtc;
      return this;
    }

    public Builder timeRaw(TimeRaw timeRaw) {
      instance.timeRaw = timeRaw;
      return this;
    }

    public MilestoneItem build() {
      return instance;
    }
  }
}
