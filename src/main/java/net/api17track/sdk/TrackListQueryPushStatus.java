package net.api17track.sdk;

/** Filter by webhook push status (NotPushed, Success, or Failure). */
public enum TrackListQueryPushStatus implements Json.JsonEnum {
  NOT_PUSHED("NotPushed"),
  SUCCESS("Success"),
  FAILURE("Failure");

  private final String value;

  TrackListQueryPushStatus(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  @Override
  public Object jsonValue() {
    return value;
  }

  public static TrackListQueryPushStatus fromValue(String value) {
    for (TrackListQueryPushStatus item : values()) {
      if (item.value.equals(value)) {
        return item;
      }
    }
    throw new IllegalArgumentException("unknown TrackListQueryPushStatus value: " + value);
  }

  public static TrackListQueryPushStatus fromJson(Object json) {
    return json == null ? null : fromValue(Json.asString(json));
  }
}
