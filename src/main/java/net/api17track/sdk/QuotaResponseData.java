package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class QuotaResponseData implements Json.JsonSerializable {
  private Long quotaTotal;
  private Long quotaUsed;
  private Long quotaRemain;
  private Long todayUsed;
  private Long maxTrackDaily;
  private Long freeEmailQuota;
  private Long freeEmailQuotaused;

  public Long quotaTotal() {
    return quotaTotal;
  }

  public Long quotaUsed() {
    return quotaUsed;
  }

  public Long quotaRemain() {
    return quotaRemain;
  }

  public Long todayUsed() {
    return todayUsed;
  }

  public Long maxTrackDaily() {
    return maxTrackDaily;
  }

  public Long freeEmailQuota() {
    return freeEmailQuota;
  }

  public Long freeEmailQuotaused() {
    return freeEmailQuotaused;
  }

  public static QuotaResponseData fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    QuotaResponseData out = new QuotaResponseData();
    out.quotaTotal = Json.asLong(map.get("quota_total"));
    out.quotaUsed = Json.asLong(map.get("quota_used"));
    out.quotaRemain = Json.asLong(map.get("quota_remain"));
    out.todayUsed = Json.asLong(map.get("today_used"));
    out.maxTrackDaily = Json.asLong(map.get("max_track_daily"));
    out.freeEmailQuota = Json.asLong(map.get("free_email_quota"));
    out.freeEmailQuotaused = Json.asLong(map.get("free_email_quotaused"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (quotaTotal != null) {
      map.put("quota_total", quotaTotal);
    }
    if (quotaUsed != null) {
      map.put("quota_used", quotaUsed);
    }
    if (quotaRemain != null) {
      map.put("quota_remain", quotaRemain);
    }
    if (todayUsed != null) {
      map.put("today_used", todayUsed);
    }
    if (maxTrackDaily != null) {
      map.put("max_track_daily", maxTrackDaily);
    }
    if (freeEmailQuota != null) {
      map.put("free_email_quota", freeEmailQuota);
    }
    if (freeEmailQuotaused != null) {
      map.put("free_email_quotaused", freeEmailQuotaused);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final QuotaResponseData instance = new QuotaResponseData();

    public Builder quotaTotal(Long quotaTotal) {
      instance.quotaTotal = quotaTotal;
      return this;
    }

    public Builder quotaUsed(Long quotaUsed) {
      instance.quotaUsed = quotaUsed;
      return this;
    }

    public Builder quotaRemain(Long quotaRemain) {
      instance.quotaRemain = quotaRemain;
      return this;
    }

    public Builder todayUsed(Long todayUsed) {
      instance.todayUsed = todayUsed;
      return this;
    }

    public Builder maxTrackDaily(Long maxTrackDaily) {
      instance.maxTrackDaily = maxTrackDaily;
      return this;
    }

    public Builder freeEmailQuota(Long freeEmailQuota) {
      instance.freeEmailQuota = freeEmailQuota;
      return this;
    }

    public Builder freeEmailQuotaused(Long freeEmailQuotaused) {
      instance.freeEmailQuotaused = freeEmailQuotaused;
      return this;
    }

    public QuotaResponseData build() {
      return instance;
    }
  }
}
