package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Carrier-level tracking records and event histories. */
public final class TrackInfoDetailTrackInfoTracking implements Json.JsonSerializable {
  private Long providersHash;
  private List<ProviderTracking> providers;

  public Long providersHash() {
    return providersHash;
  }

  public List<ProviderTracking> providers() {
    return providers;
  }

  public static TrackInfoDetailTrackInfoTracking fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackInfoDetailTrackInfoTracking out = new TrackInfoDetailTrackInfoTracking();
    out.providersHash = Json.asLong(map.get("providers_hash"));
    out.providers = Json.mapList(map.get("providers"), __e -> ProviderTracking.fromJson(__e));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (providersHash != null) {
      map.put("providers_hash", providersHash);
    }
    if (providers != null) {
      map.put("providers", providers);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackInfoDetailTrackInfoTracking instance = new TrackInfoDetailTrackInfoTracking();

    public Builder providersHash(Long providersHash) {
      instance.providersHash = providersHash;
      return this;
    }

    public Builder providers(List<ProviderTracking> providers) {
      instance.providers = providers;
      return this;
    }

    public TrackInfoDetailTrackInfoTracking build() {
      return instance;
    }
  }
}
