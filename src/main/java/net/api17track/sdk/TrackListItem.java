package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

public final class TrackListItem implements Json.JsonSerializable {
  private String number;
  private String param;
  private TrackListItemParamType paramType;
  private String originCountry;
  private String shipDate;
  private String destinationPostalCode;
  private String destinationCountry;
  private String destinationCity;
  private String shipper;
  private String consignee;
  private String phoneNumberLast4;
  private String phoneNumber;
  private String cpfOrCnpj;
  private SpecialTrackingInfo specialTrackingInfo;
  private TrackListQueryDataOrigin dataOrigin;
  private Long carrier;
  private Long finalCarrier;
  private LatestStatusStatus packageStatus;
  private String shippingCountry;
  private String recipientCountry;
  private String registerTime;
  private TrackListQueryTrackingStatus trackingStatus;
  private Boolean syncStatus;
  private String trackTime;
  private String pushTime;
  private TrackListQueryPushStatus pushStatus;
  private Long pushStatusCode;
  private String stopTrackTime;
  private TrackListItemStopTrackReason stopTrackReason;
  private Boolean isRetracked;
  private Long carrierChangeCount;
  private String tag;
  private String orderNo;
  private String orderTime;
  private String email;
  private String lang;
  private String remark;
  private String latestEventTime;
  private String latestEventInfo;
  private Long daysAfterOrder;
  private Long daysAfterLastUpdate;
  private Long daysOfTransit;
  private Long daysOfTransitDone;
  private String delieveryTime;
  private String pickupTime;

  public String number() {
    return number;
  }

  public String param() {
    return param;
  }

  public TrackListItemParamType paramType() {
    return paramType;
  }

  public String originCountry() {
    return originCountry;
  }

  public String shipDate() {
    return shipDate;
  }

  public String destinationPostalCode() {
    return destinationPostalCode;
  }

  public String destinationCountry() {
    return destinationCountry;
  }

  public String destinationCity() {
    return destinationCity;
  }

  public String shipper() {
    return shipper;
  }

  public String consignee() {
    return consignee;
  }

  public String phoneNumberLast4() {
    return phoneNumberLast4;
  }

  public String phoneNumber() {
    return phoneNumber;
  }

  public String cpfOrCnpj() {
    return cpfOrCnpj;
  }

  public SpecialTrackingInfo specialTrackingInfo() {
    return specialTrackingInfo;
  }

  public TrackListQueryDataOrigin dataOrigin() {
    return dataOrigin;
  }

  public Long carrier() {
    return carrier;
  }

  public Long finalCarrier() {
    return finalCarrier;
  }

  public LatestStatusStatus packageStatus() {
    return packageStatus;
  }

  public String shippingCountry() {
    return shippingCountry;
  }

  public String recipientCountry() {
    return recipientCountry;
  }

  public String registerTime() {
    return registerTime;
  }

  public TrackListQueryTrackingStatus trackingStatus() {
    return trackingStatus;
  }

  public Boolean syncStatus() {
    return syncStatus;
  }

  public String trackTime() {
    return trackTime;
  }

  public String pushTime() {
    return pushTime;
  }

  public TrackListQueryPushStatus pushStatus() {
    return pushStatus;
  }

  public Long pushStatusCode() {
    return pushStatusCode;
  }

  public String stopTrackTime() {
    return stopTrackTime;
  }

  public TrackListItemStopTrackReason stopTrackReason() {
    return stopTrackReason;
  }

  public Boolean isRetracked() {
    return isRetracked;
  }

  public Long carrierChangeCount() {
    return carrierChangeCount;
  }

  public String tag() {
    return tag;
  }

  public String orderNo() {
    return orderNo;
  }

  public String orderTime() {
    return orderTime;
  }

  public String email() {
    return email;
  }

  public String lang() {
    return lang;
  }

  public String remark() {
    return remark;
  }

  public String latestEventTime() {
    return latestEventTime;
  }

  public String latestEventInfo() {
    return latestEventInfo;
  }

  public Long daysAfterOrder() {
    return daysAfterOrder;
  }

  public Long daysAfterLastUpdate() {
    return daysAfterLastUpdate;
  }

  public Long daysOfTransit() {
    return daysOfTransit;
  }

  public Long daysOfTransitDone() {
    return daysOfTransitDone;
  }

  public String delieveryTime() {
    return delieveryTime;
  }

  public String pickupTime() {
    return pickupTime;
  }

  public static TrackListItem fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    TrackListItem out = new TrackListItem();
    out.number = Json.asString(map.get("number"));
    out.param = Json.asString(map.get("param"));
    out.paramType = TrackListItemParamType.fromJson(map.get("param_type"));
    out.originCountry = Json.asString(map.get("origin_country"));
    out.shipDate = Json.asString(map.get("ship_date"));
    out.destinationPostalCode = Json.asString(map.get("destination_postal_code"));
    out.destinationCountry = Json.asString(map.get("destination_country"));
    out.destinationCity = Json.asString(map.get("destination_city"));
    out.shipper = Json.asString(map.get("shipper"));
    out.consignee = Json.asString(map.get("consignee"));
    out.phoneNumberLast4 = Json.asString(map.get("phone_number_last_4"));
    out.phoneNumber = Json.asString(map.get("phone_number"));
    out.cpfOrCnpj = Json.asString(map.get("cpf_or_cnpj"));
    out.specialTrackingInfo = SpecialTrackingInfo.fromJson(map.get("special_tracking_info"));
    out.dataOrigin = TrackListQueryDataOrigin.fromJson(map.get("data_origin"));
    out.carrier = Json.asLong(map.get("carrier"));
    out.finalCarrier = Json.asLong(map.get("final_carrier"));
    out.packageStatus = LatestStatusStatus.fromJson(map.get("package_status"));
    out.shippingCountry = Json.asString(map.get("shipping_country"));
    out.recipientCountry = Json.asString(map.get("recipient_country"));
    out.registerTime = Json.asString(map.get("register_time"));
    out.trackingStatus = TrackListQueryTrackingStatus.fromJson(map.get("tracking_status"));
    out.syncStatus = Json.asBoolean(map.get("sync_status"));
    out.trackTime = Json.asString(map.get("track_time"));
    out.pushTime = Json.asString(map.get("push_time"));
    out.pushStatus = TrackListQueryPushStatus.fromJson(map.get("push_status"));
    out.pushStatusCode = Json.asLong(map.get("push_status_code"));
    out.stopTrackTime = Json.asString(map.get("stop_track_time"));
    out.stopTrackReason = TrackListItemStopTrackReason.fromJson(map.get("stop_track_reason"));
    out.isRetracked = Json.asBoolean(map.get("is_retracked"));
    out.carrierChangeCount = Json.asLong(map.get("carrier_change_count"));
    out.tag = Json.asString(map.get("tag"));
    out.orderNo = Json.asString(map.get("order_no"));
    out.orderTime = Json.asString(map.get("order_time"));
    out.email = Json.asString(map.get("email"));
    out.lang = Json.asString(map.get("lang"));
    out.remark = Json.asString(map.get("remark"));
    out.latestEventTime = Json.asString(map.get("latest_event_time"));
    out.latestEventInfo = Json.asString(map.get("latest_event_info"));
    out.daysAfterOrder = Json.asLong(map.get("days_after_order"));
    out.daysAfterLastUpdate = Json.asLong(map.get("days_after_last_update"));
    out.daysOfTransit = Json.asLong(map.get("days_of_transit"));
    out.daysOfTransitDone = Json.asLong(map.get("days_of_transit_done"));
    out.delieveryTime = Json.asString(map.get("delievery_time"));
    out.pickupTime = Json.asString(map.get("pickup_time"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (number != null) {
      map.put("number", number);
    }
    if (param != null) {
      map.put("param", param);
    }
    if (paramType != null) {
      map.put("param_type", paramType);
    }
    if (originCountry != null) {
      map.put("origin_country", originCountry);
    }
    if (shipDate != null) {
      map.put("ship_date", shipDate);
    }
    if (destinationPostalCode != null) {
      map.put("destination_postal_code", destinationPostalCode);
    }
    if (destinationCountry != null) {
      map.put("destination_country", destinationCountry);
    }
    if (destinationCity != null) {
      map.put("destination_city", destinationCity);
    }
    if (shipper != null) {
      map.put("shipper", shipper);
    }
    if (consignee != null) {
      map.put("consignee", consignee);
    }
    if (phoneNumberLast4 != null) {
      map.put("phone_number_last_4", phoneNumberLast4);
    }
    if (phoneNumber != null) {
      map.put("phone_number", phoneNumber);
    }
    if (cpfOrCnpj != null) {
      map.put("cpf_or_cnpj", cpfOrCnpj);
    }
    if (specialTrackingInfo != null) {
      map.put("special_tracking_info", specialTrackingInfo);
    }
    if (dataOrigin != null) {
      map.put("data_origin", dataOrigin);
    }
    if (carrier != null) {
      map.put("carrier", carrier);
    }
    if (finalCarrier != null) {
      map.put("final_carrier", finalCarrier);
    }
    if (packageStatus != null) {
      map.put("package_status", packageStatus);
    }
    if (shippingCountry != null) {
      map.put("shipping_country", shippingCountry);
    }
    if (recipientCountry != null) {
      map.put("recipient_country", recipientCountry);
    }
    if (registerTime != null) {
      map.put("register_time", registerTime);
    }
    if (trackingStatus != null) {
      map.put("tracking_status", trackingStatus);
    }
    if (syncStatus != null) {
      map.put("sync_status", syncStatus);
    }
    if (trackTime != null) {
      map.put("track_time", trackTime);
    }
    if (pushTime != null) {
      map.put("push_time", pushTime);
    }
    if (pushStatus != null) {
      map.put("push_status", pushStatus);
    }
    if (pushStatusCode != null) {
      map.put("push_status_code", pushStatusCode);
    }
    if (stopTrackTime != null) {
      map.put("stop_track_time", stopTrackTime);
    }
    if (stopTrackReason != null) {
      map.put("stop_track_reason", stopTrackReason);
    }
    if (isRetracked != null) {
      map.put("is_retracked", isRetracked);
    }
    if (carrierChangeCount != null) {
      map.put("carrier_change_count", carrierChangeCount);
    }
    if (tag != null) {
      map.put("tag", tag);
    }
    if (orderNo != null) {
      map.put("order_no", orderNo);
    }
    if (orderTime != null) {
      map.put("order_time", orderTime);
    }
    if (email != null) {
      map.put("email", email);
    }
    if (lang != null) {
      map.put("lang", lang);
    }
    if (remark != null) {
      map.put("remark", remark);
    }
    if (latestEventTime != null) {
      map.put("latest_event_time", latestEventTime);
    }
    if (latestEventInfo != null) {
      map.put("latest_event_info", latestEventInfo);
    }
    if (daysAfterOrder != null) {
      map.put("days_after_order", daysAfterOrder);
    }
    if (daysAfterLastUpdate != null) {
      map.put("days_after_last_update", daysAfterLastUpdate);
    }
    if (daysOfTransit != null) {
      map.put("days_of_transit", daysOfTransit);
    }
    if (daysOfTransitDone != null) {
      map.put("days_of_transit_done", daysOfTransitDone);
    }
    if (delieveryTime != null) {
      map.put("delievery_time", delieveryTime);
    }
    if (pickupTime != null) {
      map.put("pickup_time", pickupTime);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final TrackListItem instance = new TrackListItem();

    public Builder number(String number) {
      instance.number = number;
      return this;
    }

    public Builder param(String param) {
      instance.param = param;
      return this;
    }

    public Builder paramType(TrackListItemParamType paramType) {
      instance.paramType = paramType;
      return this;
    }

    public Builder originCountry(String originCountry) {
      instance.originCountry = originCountry;
      return this;
    }

    public Builder shipDate(String shipDate) {
      instance.shipDate = shipDate;
      return this;
    }

    public Builder destinationPostalCode(String destinationPostalCode) {
      instance.destinationPostalCode = destinationPostalCode;
      return this;
    }

    public Builder destinationCountry(String destinationCountry) {
      instance.destinationCountry = destinationCountry;
      return this;
    }

    public Builder destinationCity(String destinationCity) {
      instance.destinationCity = destinationCity;
      return this;
    }

    public Builder shipper(String shipper) {
      instance.shipper = shipper;
      return this;
    }

    public Builder consignee(String consignee) {
      instance.consignee = consignee;
      return this;
    }

    public Builder phoneNumberLast4(String phoneNumberLast4) {
      instance.phoneNumberLast4 = phoneNumberLast4;
      return this;
    }

    public Builder phoneNumber(String phoneNumber) {
      instance.phoneNumber = phoneNumber;
      return this;
    }

    public Builder cpfOrCnpj(String cpfOrCnpj) {
      instance.cpfOrCnpj = cpfOrCnpj;
      return this;
    }

    public Builder specialTrackingInfo(SpecialTrackingInfo specialTrackingInfo) {
      instance.specialTrackingInfo = specialTrackingInfo;
      return this;
    }

    public Builder dataOrigin(TrackListQueryDataOrigin dataOrigin) {
      instance.dataOrigin = dataOrigin;
      return this;
    }

    public Builder carrier(Long carrier) {
      instance.carrier = carrier;
      return this;
    }

    public Builder finalCarrier(Long finalCarrier) {
      instance.finalCarrier = finalCarrier;
      return this;
    }

    public Builder packageStatus(LatestStatusStatus packageStatus) {
      instance.packageStatus = packageStatus;
      return this;
    }

    public Builder shippingCountry(String shippingCountry) {
      instance.shippingCountry = shippingCountry;
      return this;
    }

    public Builder recipientCountry(String recipientCountry) {
      instance.recipientCountry = recipientCountry;
      return this;
    }

    public Builder registerTime(String registerTime) {
      instance.registerTime = registerTime;
      return this;
    }

    public Builder trackingStatus(TrackListQueryTrackingStatus trackingStatus) {
      instance.trackingStatus = trackingStatus;
      return this;
    }

    public Builder syncStatus(Boolean syncStatus) {
      instance.syncStatus = syncStatus;
      return this;
    }

    public Builder trackTime(String trackTime) {
      instance.trackTime = trackTime;
      return this;
    }

    public Builder pushTime(String pushTime) {
      instance.pushTime = pushTime;
      return this;
    }

    public Builder pushStatus(TrackListQueryPushStatus pushStatus) {
      instance.pushStatus = pushStatus;
      return this;
    }

    public Builder pushStatusCode(Long pushStatusCode) {
      instance.pushStatusCode = pushStatusCode;
      return this;
    }

    public Builder stopTrackTime(String stopTrackTime) {
      instance.stopTrackTime = stopTrackTime;
      return this;
    }

    public Builder stopTrackReason(TrackListItemStopTrackReason stopTrackReason) {
      instance.stopTrackReason = stopTrackReason;
      return this;
    }

    public Builder isRetracked(Boolean isRetracked) {
      instance.isRetracked = isRetracked;
      return this;
    }

    public Builder carrierChangeCount(Long carrierChangeCount) {
      instance.carrierChangeCount = carrierChangeCount;
      return this;
    }

    public Builder tag(String tag) {
      instance.tag = tag;
      return this;
    }

    public Builder orderNo(String orderNo) {
      instance.orderNo = orderNo;
      return this;
    }

    public Builder orderTime(String orderTime) {
      instance.orderTime = orderTime;
      return this;
    }

    public Builder email(String email) {
      instance.email = email;
      return this;
    }

    public Builder lang(String lang) {
      instance.lang = lang;
      return this;
    }

    public Builder remark(String remark) {
      instance.remark = remark;
      return this;
    }

    public Builder latestEventTime(String latestEventTime) {
      instance.latestEventTime = latestEventTime;
      return this;
    }

    public Builder latestEventInfo(String latestEventInfo) {
      instance.latestEventInfo = latestEventInfo;
      return this;
    }

    public Builder daysAfterOrder(Long daysAfterOrder) {
      instance.daysAfterOrder = daysAfterOrder;
      return this;
    }

    public Builder daysAfterLastUpdate(Long daysAfterLastUpdate) {
      instance.daysAfterLastUpdate = daysAfterLastUpdate;
      return this;
    }

    public Builder daysOfTransit(Long daysOfTransit) {
      instance.daysOfTransit = daysOfTransit;
      return this;
    }

    public Builder daysOfTransitDone(Long daysOfTransitDone) {
      instance.daysOfTransitDone = daysOfTransitDone;
      return this;
    }

    public Builder delieveryTime(String delieveryTime) {
      instance.delieveryTime = delieveryTime;
      return this;
    }

    public Builder pickupTime(String pickupTime) {
      instance.pickupTime = pickupTime;
      return this;
    }

    public TrackListItem build() {
      return instance;
    }
  }
}
