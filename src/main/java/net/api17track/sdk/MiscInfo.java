package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.Map;

/** Supplementary physical parcel metadata and last-mile carrier references. */
public final class MiscInfo implements Json.JsonSerializable {
  private Long riskFactor;
  private String serviceType;
  private String weightRaw;
  private String weightKg;
  private String pieces;
  private String dimensions;
  private String customerNumber;
  private String referenceNumber;
  private String localNumber;
  private String localProvider;
  private Long localKey;

  public Long riskFactor() {
    return riskFactor;
  }

  public String serviceType() {
    return serviceType;
  }

  public String weightRaw() {
    return weightRaw;
  }

  public String weightKg() {
    return weightKg;
  }

  public String pieces() {
    return pieces;
  }

  public String dimensions() {
    return dimensions;
  }

  public String customerNumber() {
    return customerNumber;
  }

  public String referenceNumber() {
    return referenceNumber;
  }

  public String localNumber() {
    return localNumber;
  }

  public String localProvider() {
    return localProvider;
  }

  public Long localKey() {
    return localKey;
  }

  public static MiscInfo fromJson(Object json) {
    if (json == null) {
      return null;
    }
    @SuppressWarnings("unchecked")
    Map<String, Object> map = (Map<String, Object>) json;
    MiscInfo out = new MiscInfo();
    out.riskFactor = Json.asLong(map.get("risk_factor"));
    out.serviceType = Json.asString(map.get("service_type"));
    out.weightRaw = Json.asString(map.get("weight_raw"));
    out.weightKg = Json.asString(map.get("weight_kg"));
    out.pieces = Json.asString(map.get("pieces"));
    out.dimensions = Json.asString(map.get("dimensions"));
    out.customerNumber = Json.asString(map.get("customer_number"));
    out.referenceNumber = Json.asString(map.get("reference_number"));
    out.localNumber = Json.asString(map.get("local_number"));
    out.localProvider = Json.asString(map.get("local_provider"));
    out.localKey = Json.asLong(map.get("local_key"));
    return out;
  }

  @Override
  public Map<String, Object> toJsonMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    if (riskFactor != null) {
      map.put("risk_factor", riskFactor);
    }
    if (serviceType != null) {
      map.put("service_type", serviceType);
    }
    if (weightRaw != null) {
      map.put("weight_raw", weightRaw);
    }
    if (weightKg != null) {
      map.put("weight_kg", weightKg);
    }
    if (pieces != null) {
      map.put("pieces", pieces);
    }
    if (dimensions != null) {
      map.put("dimensions", dimensions);
    }
    if (customerNumber != null) {
      map.put("customer_number", customerNumber);
    }
    if (referenceNumber != null) {
      map.put("reference_number", referenceNumber);
    }
    if (localNumber != null) {
      map.put("local_number", localNumber);
    }
    if (localProvider != null) {
      map.put("local_provider", localProvider);
    }
    if (localKey != null) {
      map.put("local_key", localKey);
    }
    return map;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private final MiscInfo instance = new MiscInfo();

    public Builder riskFactor(Long riskFactor) {
      instance.riskFactor = riskFactor;
      return this;
    }

    public Builder serviceType(String serviceType) {
      instance.serviceType = serviceType;
      return this;
    }

    public Builder weightRaw(String weightRaw) {
      instance.weightRaw = weightRaw;
      return this;
    }

    public Builder weightKg(String weightKg) {
      instance.weightKg = weightKg;
      return this;
    }

    public Builder pieces(String pieces) {
      instance.pieces = pieces;
      return this;
    }

    public Builder dimensions(String dimensions) {
      instance.dimensions = dimensions;
      return this;
    }

    public Builder customerNumber(String customerNumber) {
      instance.customerNumber = customerNumber;
      return this;
    }

    public Builder referenceNumber(String referenceNumber) {
      instance.referenceNumber = referenceNumber;
      return this;
    }

    public Builder localNumber(String localNumber) {
      instance.localNumber = localNumber;
      return this;
    }

    public Builder localProvider(String localProvider) {
      instance.localProvider = localProvider;
      return this;
    }

    public Builder localKey(Long localKey) {
      instance.localKey = localKey;
      return this;
    }

    public MiscInfo build() {
      return instance;
    }
  }
}
