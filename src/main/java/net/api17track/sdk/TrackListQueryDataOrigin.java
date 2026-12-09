package net.api17track.sdk;

/** Filter by upload source (Api, Manual, or Import). */
public enum TrackListQueryDataOrigin implements Json.JsonEnum {
  API("Api"),
  MANUAL("Manual"),
  IMPORT("Import");

  private final String value;

  TrackListQueryDataOrigin(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  @Override
  public Object jsonValue() {
    return value;
  }

  public static TrackListQueryDataOrigin fromValue(String value) {
    for (TrackListQueryDataOrigin item : values()) {
      if (item.value.equals(value)) {
        return item;
      }
    }
    throw new IllegalArgumentException("unknown TrackListQueryDataOrigin value: " + value);
  }

  public static TrackListQueryDataOrigin fromJson(Object json) {
    return json == null ? null : fromValue(Json.asString(json));
  }
}
