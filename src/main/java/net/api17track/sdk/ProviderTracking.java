package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Carrier-specific tracking channel and event timeline. */
public final class ProviderTracking implements Json.JsonSerializable {
  private ProviderMeta provider;
  private String serviceType;
  private ProviderTrackingLatestSyncStatus latestSyncStatus;
  private String latestSyncTime;
  private String providerLang;
  private String providerTips;
  private Long eventsHash;
  private List<TrackEvent> events;

  public ProviderMeta provider() {
    return provider;
  }

  public String serviceType() {
    return serviceType;
  }

  public ProviderTrackingLatestSyncStatus latestSyncStatus() {
    return latestSyncStatus;
  }

  public String latestSyncTime() {
    return latestSyncTime;
  }

  public String providerLang() {
    return providerLang;
  }

  public String providerTips() {
    return providerTips;
  }

  public Long eventsHash() {
    return eventsHash;
  }

  public List<TrackEvent> events() {
    return events;
  }

  public static ProviderTracking fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    ProviderTracking out = new ProviderTracking();
    out.provider = ProviderMeta.fromJson(map.get("provider"));
    out.serviceType = Json.asString(map.get("service_type"));
    out.latestSyncStatus = ProviderTrackingLatestSyncStatus.fromJson(map.get("latest_sync_status"));
    out.latestSyncTime = Json.asString(map.get("latest_sync_time"));
    out.providerLang = Json.asString(map.get("provider_lang"));
    out.providerTips = Json.asString(map.get("provider_tips"));
    out.eventsHash = Json.asLong(map.get("events_hash"));
    out.events = Json.mapList(map.get("events"), __e -> TrackEvent.fromJson(__e));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (provider != null) {
      map.put("provider", provider);
    }
    if (serviceType != null) {
      map.put("service_type", serviceType);
    }
    if (latestSyncStatus != null) {
      map.put("latest_sync_status", latestSyncStatus);
    }
    if (latestSyncTime != null) {
      map.put("latest_sync_time", latestSyncTime);
    }
    if (providerLang != null) {
      map.put("provider_lang", providerLang);
    }
    if (providerTips != null) {
      map.put("provider_tips", providerTips);
    }
    if (eventsHash != null) {
      map.put("events_hash", eventsHash);
    }
    if (events != null) {
      map.put("events", events);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final ProviderTracking instance = new ProviderTracking();

    public Builder provider(ProviderMeta provider) {
      instance.provider = provider;
      return this;
    }

    public Builder serviceType(String serviceType) {
      instance.serviceType = serviceType;
      return this;
    }

    public Builder latestSyncStatus(ProviderTrackingLatestSyncStatus latestSyncStatus) {
      instance.latestSyncStatus = latestSyncStatus;
      return this;
    }

    public Builder latestSyncTime(String latestSyncTime) {
      instance.latestSyncTime = latestSyncTime;
      return this;
    }

    public Builder providerLang(String providerLang) {
      instance.providerLang = providerLang;
      return this;
    }

    public Builder providerTips(String providerTips) {
      instance.providerTips = providerTips;
      return this;
    }

    public Builder eventsHash(Long eventsHash) {
      instance.eventsHash = eventsHash;
      return this;
    }

    public Builder events(List<TrackEvent> events) {
      instance.events = events;
      return this;
    }

    public ProviderTracking build() {
      return instance;
    }
  }
}
