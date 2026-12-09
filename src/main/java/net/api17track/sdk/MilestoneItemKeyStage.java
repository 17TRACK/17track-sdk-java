package net.api17track.sdk;

/** Milestone stage name (InfoReceived, PickedUp, Departure, Arrival, AvailableForPickup, OutForDelivery, Delivered, Returning, Returned). */
public enum MilestoneItemKeyStage implements Json.JsonEnum {
  INFO_RECEIVED("InfoReceived"),
  PICKED_UP("PickedUp"),
  DEPARTURE("Departure"),
  ARRIVAL("Arrival"),
  AVAILABLE_FOR_PICKUP("AvailableForPickup"),
  OUT_FOR_DELIVERY("OutForDelivery"),
  DELIVERED("Delivered"),
  RETURNING("Returning"),
  RETURNED("Returned");

  private final String value;

  MilestoneItemKeyStage(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  @Override
  public Object jsonValue() {
    return value;
  }

  public static MilestoneItemKeyStage fromValue(String value) {
    for (MilestoneItemKeyStage item : values()) {
      if (item.value.equals(value)) {
        return item;
      }
    }
    throw new IllegalArgumentException("unknown MilestoneItemKeyStage value: " + value);
  }

  public static MilestoneItemKeyStage fromJson(Object json) {
    return json == null ? null : fromValue(Json.asString(json));
  }
}
