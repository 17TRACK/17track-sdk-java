package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Transit timeliness metrics and estimated delivery window. */
public final class TimeMetrics implements Json.JsonSerializable {
  private Long daysAfterOrder;
  private Long daysOfTransit;
  private Long daysOfTransitDone;
  private Long daysAfterLastUpdate;
  private EstimatedDeliveryDate estimatedDeliveryDate;

  public Long daysAfterOrder() {
    return daysAfterOrder;
  }

  public Long daysOfTransit() {
    return daysOfTransit;
  }

  public Long daysOfTransitDone() {
    return daysOfTransitDone;
  }

  public Long daysAfterLastUpdate() {
    return daysAfterLastUpdate;
  }

  public EstimatedDeliveryDate estimatedDeliveryDate() {
    return estimatedDeliveryDate;
  }

  public static TimeMetrics fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TimeMetrics out = new TimeMetrics();
    out.daysAfterOrder = Json.asLong(map.get("days_after_order"));
    out.daysOfTransit = Json.asLong(map.get("days_of_transit"));
    out.daysOfTransitDone = Json.asLong(map.get("days_of_transit_done"));
    out.daysAfterLastUpdate = Json.asLong(map.get("days_after_last_update"));
    out.estimatedDeliveryDate = EstimatedDeliveryDate.fromJson(map.get("estimated_delivery_date"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (daysAfterOrder != null) {
      map.put("days_after_order", daysAfterOrder);
    }
    if (daysOfTransit != null) {
      map.put("days_of_transit", daysOfTransit);
    }
    if (daysOfTransitDone != null) {
      map.put("days_of_transit_done", daysOfTransitDone);
    }
    if (daysAfterLastUpdate != null) {
      map.put("days_after_last_update", daysAfterLastUpdate);
    }
    if (estimatedDeliveryDate != null) {
      map.put("estimated_delivery_date", estimatedDeliveryDate);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TimeMetrics instance = new TimeMetrics();

    public Builder daysAfterOrder(Long daysAfterOrder) {
      instance.daysAfterOrder = daysAfterOrder;
      return this;
    }

    public Builder daysOfTransit(Long daysOfTransit) {
      instance.daysOfTransit = daysOfTransit;
      return this;
    }

    public Builder daysOfTransitDone(Long daysOfTransitDone) {
      instance.daysOfTransitDone = daysOfTransitDone;
      return this;
    }

    public Builder daysAfterLastUpdate(Long daysAfterLastUpdate) {
      instance.daysAfterLastUpdate = daysAfterLastUpdate;
      return this;
    }

    public Builder estimatedDeliveryDate(EstimatedDeliveryDate estimatedDeliveryDate) {
      instance.estimatedDeliveryDate = estimatedDeliveryDate;
      return this;
    }

    public TimeMetrics build() {
      return instance;
    }
  }
}
