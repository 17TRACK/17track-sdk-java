package net.api17track.sdk;

/** Fallback behavior when lang is not officially supported by the carrier: Denied (fail registration), UseDefaultLang (default, use carrier default language), or UseThirdPartyServices (use 3rd-party translation; consumes 1 extra quota upon first successful translation per number and language). */
public enum RegisterItemTranslationMode implements Json.JsonEnum {
  DENIED("Denied"),
  USE_DEFAULT_LANG("UseDefaultLang"),
  USE_THIRD_PARTY_SERVICES("UseThirdPartyServices");

  private final String value;

  RegisterItemTranslationMode(String value) {
    this.value = value;
  }

  public String value() {
    return value;
  }

  @Override
  public Object jsonValue() {
    return value;
  }

  public static RegisterItemTranslationMode fromValue(String value) {
    for (RegisterItemTranslationMode item : values()) {
      if (item.value.equals(value)) {
        return item;
      }
    }
    throw new IllegalArgumentException("unknown RegisterItemTranslationMode value: " + value);
  }

  public static RegisterItemTranslationMode fromJson(Object json) {
    return json == null ? null : fromValue(Json.asString(json));
  }
}
