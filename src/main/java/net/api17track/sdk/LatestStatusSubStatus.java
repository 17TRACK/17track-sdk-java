package net.api17track.sdk;

/** Granular package sub-status explaining the current main status. */
public enum LatestStatusSubStatus implements Json.JsonEnum {
  NOT_FOUND_OTHER("NotFound_Other"),
  NOT_FOUND_INVALID_CODE("NotFound_InvalidCode"),
  INFO_RECEIVED("InfoReceived"),
  IN_TRANSIT_PICKED_UP("InTransit_PickedUp"),
  IN_TRANSIT_OTHER("InTransit_Other"),
  IN_TRANSIT_DEPARTURE("InTransit_Departure"),
  IN_TRANSIT_ARRIVAL("InTransit_Arrival"),
  IN_TRANSIT_CUSTOMS_PROCESSING("InTransit_CustomsProcessing"),
  IN_TRANSIT_CUSTOMS_RELEASED("InTransit_CustomsReleased"),
  IN_TRANSIT_CUSTOMS_REQUIRING_INFORMATION("InTransit_CustomsRequiringInformation"),
  EXPIRED_OTHER("Expired_Other"),
  AVAILABLE_FOR_PICKUP_OTHER("AvailableForPickup_Other"),
  OUT_FOR_DELIVERY_OTHER("OutForDelivery_Other"),
  DELIVERY_FAILURE_OTHER("DeliveryFailure_Other"),
  DELIVERY_FAILURE_NO_BODY("DeliveryFailure_NoBody"),
  DELIVERY_FAILURE_SECURITY("DeliveryFailure_Security"),
  DELIVERY_FAILURE_REJECTED("DeliveryFailure_Rejected"),
  DELIVERY_FAILURE_INVALID_ADDRESS("DeliveryFailure_InvalidAddress"),
  DELIVERED_OTHER("Delivered_Other"),
  EXCEPTION_OTHER("Exception_Other"),
  EXCEPTION_RETURNING("Exception_Returning"),
  EXCEPTION_RETURNED("Exception_Returned"),
  EXCEPTION_NO_BODY("Exception_NoBody"),
  EXCEPTION_SECURITY("Exception_Security"),
  EXCEPTION_DAMAGE("Exception_Damage"),
  EXCEPTION_REJECTED("Exception_Rejected"),
  EXCEPTION_DELAYED("Exception_Delayed"),
  EXCEPTION_LOST("Exception_Lost"),
  EXCEPTION_DESTROYED("Exception_Destroyed"),
  EXCEPTION_CANCEL("Exception_Cancel");

  private final String value;

  LatestStatusSubStatus(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  @Override
  public Object jsonValue() {
    return value;
  }

  public static LatestStatusSubStatus fromValue(String value) {
    for (LatestStatusSubStatus item : values()) {
      if (item.value.equals(value)) {
        return item;
      }
    }
    throw new IllegalArgumentException("unknown LatestStatusSubStatus value: " + value);
  }

  public static LatestStatusSubStatus fromJson(Object json) {
    return json == null ? null : fromValue(Json.asString(json));
  }
}
