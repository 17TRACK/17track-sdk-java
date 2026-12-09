package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class AddressInfo implements Json.JsonSerializable {
  private String country;
  private String state;
  private String city;
  private String street;
  private String postalCode;
  private GeoCoordinates coordinates;

  public String country() {
    return country;
  }

  public String state() {
    return state;
  }

  public String city() {
    return city;
  }

  public String street() {
    return street;
  }

  public String postalCode() {
    return postalCode;
  }

  public GeoCoordinates coordinates() {
    return coordinates;
  }

  public static AddressInfo fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    AddressInfo out = new AddressInfo();
    out.country = Json.asString(map.get("country"));
    out.state = Json.asString(map.get("state"));
    out.city = Json.asString(map.get("city"));
    out.street = Json.asString(map.get("street"));
    out.postalCode = Json.asString(map.get("postal_code"));
    out.coordinates = GeoCoordinates.fromJson(map.get("coordinates"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (country != null) {
      map.put("country", country);
    }
    if (state != null) {
      map.put("state", state);
    }
    if (city != null) {
      map.put("city", city);
    }
    if (street != null) {
      map.put("street", street);
    }
    if (postalCode != null) {
      map.put("postal_code", postalCode);
    }
    if (coordinates != null) {
      map.put("coordinates", coordinates);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final AddressInfo instance = new AddressInfo();

    public Builder country(String country) {
      instance.country = country;
      return this;
    }

    public Builder state(String state) {
      instance.state = state;
      return this;
    }

    public Builder city(String city) {
      instance.city = city;
      return this;
    }

    public Builder street(String street) {
      instance.street = street;
      return this;
    }

    public Builder postalCode(String postalCode) {
      instance.postalCode = postalCode;
      return this;
    }

    public Builder coordinates(GeoCoordinates coordinates) {
      instance.coordinates = coordinates;
      return this;
    }

    public AddressInfo build() {
      return instance;
    }
  }
}
