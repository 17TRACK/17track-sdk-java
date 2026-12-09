package net.api17track.sdk;

/** Latest data synchronization status with the carrier (Success or Failure). */
public enum ProviderTrackingLatestSyncStatus implements Json.JsonEnum {
  SUCCESS("Success"),
  FAILURE("Failure");

  private final String value;

  ProviderTrackingLatestSyncStatus(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  @Override
  public Object jsonValue() {
    return value;
  }

  public static ProviderTrackingLatestSyncStatus fromValue(String value) {
    for (ProviderTrackingLatestSyncStatus item : values()) {
      if (item.value.equals(value)) {
        return item;
      }
    }
    throw new IllegalArgumentException("unknown ProviderTrackingLatestSyncStatus value: " + value);
  }

  public static ProviderTrackingLatestSyncStatus fromJson(Object json) {
    return json == null ? null : fromValue(Json.asString(json));
  }
}
