package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Original un-normalized date, time, and timezone provided by the carrier. */
public final class TimeRaw implements Json.JsonSerializable {
  private String date;
  private String time;
  private String timezone;

  public String date() {
    return date;
  }

  public String time() {
    return time;
  }

  public String timezone() {
    return timezone;
  }

  public static TimeRaw fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TimeRaw out = new TimeRaw();
    out.date = Json.asString(map.get("date"));
    out.time = Json.asString(map.get("time"));
    out.timezone = Json.asString(map.get("timezone"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (date != null) {
      map.put("date", date);
    }
    if (time != null) {
      map.put("time", time);
    }
    if (timezone != null) {
      map.put("timezone", timezone);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TimeRaw instance = new TimeRaw();

    public Builder date(String date) {
      instance.date = date;
      return this;
    }

    public Builder time(String time) {
      instance.time = time;
      return this;
    }

    public Builder timezone(String timezone) {
      instance.timezone = timezone;
      return this;
    }

    public TimeRaw build() {
      return instance;
    }
  }
}
