package net.api17track.sdk;

/** Type of legacy additional tracking parameter. */
public enum TrackListItemParamType implements Json.JsonEnum {
  NONE("None"),
  POSTAL_CODE("PostalCode"),
  PHONE_LAST4_DIGITS("PhoneLast4Digits"),
  COUNTRY_POSTAL_CODE("CountryPostalCode"),
  ORIGIN_OFFICE("OriginOffice"),
  CLIENT("Client");

  private final String value;

  TrackListItemParamType(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  @Override
  public Object jsonValue() {
    return value;
  }

  public static TrackListItemParamType fromValue(String value) {
    for (TrackListItemParamType item : values()) {
      if (item.value.equals(value)) {
        return item;
      }
    }
    throw new IllegalArgumentException("unknown TrackListItemParamType value: " + value);
  }

  public static TrackListItemParamType fromJson(Object json) {
    return json == null ? null : fromValue(Json.asString(json));
  }
}
