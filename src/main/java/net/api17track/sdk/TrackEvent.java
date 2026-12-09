package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Single carrier tracking event. */
public final class TrackEvent implements Json.JsonSerializable {
  private String timeIso;
  private String timeUtc;
  private TimeRaw timeRaw;
  private String description;
  private DescriptionTranslation descriptionTranslation;
  private String location;
  private String stage;
  private String subStatus;
  private AddressInfo address;

  public String timeIso() {
    return timeIso;
  }

  public String timeUtc() {
    return timeUtc;
  }

  public TimeRaw timeRaw() {
    return timeRaw;
  }

  public String description() {
    return description;
  }

  public DescriptionTranslation descriptionTranslation() {
    return descriptionTranslation;
  }

  public String location() {
    return location;
  }

  public String stage() {
    return stage;
  }

  public String subStatus() {
    return subStatus;
  }

  public AddressInfo address() {
    return address;
  }

  public static TrackEvent fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackEvent out = new TrackEvent();
    out.timeIso = Json.asString(map.get("time_iso"));
    out.timeUtc = Json.asString(map.get("time_utc"));
    out.timeRaw = TimeRaw.fromJson(map.get("time_raw"));
    out.description = Json.asString(map.get("description"));
    out.descriptionTranslation = DescriptionTranslation.fromJson(map.get("description_translation"));
    out.location = Json.asString(map.get("location"));
    out.stage = Json.asString(map.get("stage"));
    out.subStatus = Json.asString(map.get("sub_status"));
    out.address = AddressInfo.fromJson(map.get("address"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (timeIso != null) {
      map.put("time_iso", timeIso);
    }
    if (timeUtc != null) {
      map.put("time_utc", timeUtc);
    }
    if (timeRaw != null) {
      map.put("time_raw", timeRaw);
    }
    if (description != null) {
      map.put("description", description);
    }
    if (descriptionTranslation != null) {
      map.put("description_translation", descriptionTranslation);
    }
    if (location != null) {
      map.put("location", location);
    }
    if (stage != null) {
      map.put("stage", stage);
    }
    if (subStatus != null) {
      map.put("sub_status", subStatus);
    }
    if (address != null) {
      map.put("address", address);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackEvent instance = new TrackEvent();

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

    public Builder description(String description) {
      instance.description = description;
      return this;
    }

    public Builder descriptionTranslation(DescriptionTranslation descriptionTranslation) {
      instance.descriptionTranslation = descriptionTranslation;
      return this;
    }

    public Builder location(String location) {
      instance.location = location;
      return this;
    }

    public Builder stage(String stage) {
      instance.stage = stage;
      return this;
    }

    public Builder subStatus(String subStatus) {
      instance.subStatus = subStatus;
      return this;
    }

    public Builder address(AddressInfo address) {
      instance.address = address;
      return this;
    }

    public TrackEvent build() {
      return instance;
    }
  }
}
