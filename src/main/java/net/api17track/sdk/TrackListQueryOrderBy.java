package net.api17track.sdk;

/** Sort order for returned tracking records. */
public enum TrackListQueryOrderBy implements Json.JsonEnum {
  REGISTER_TIME_ASC("RegisterTimeAsc"),
  REGISTER_TIME_DESC("RegisterTimeDesc"),
  PUSH_TIME_ASC("PushTimeAsc"),
  PUSH_TIME_DESC("PushTimeDesc"),
  TRACK_TIME_ASC("TrackTimeAsc"),
  TRACK_TIME_DESC("TrackTimeDesc");

  private final String value;

  TrackListQueryOrderBy(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  @Override
  public Object jsonValue() {
    return value;
  }

  public static TrackListQueryOrderBy fromValue(String value) {
    for (TrackListQueryOrderBy item : values()) {
      if (item.value.equals(value)) {
        return item;
      }
    }
    throw new IllegalArgumentException("unknown TrackListQueryOrderBy value: " + value);
  }

  public static TrackListQueryOrderBy fromJson(Object json) {
    return json == null ? null : fromValue(Json.asString(json));
  }
}
