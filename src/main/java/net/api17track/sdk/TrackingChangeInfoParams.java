package net.api17track.sdk;

import java.util.Optional;

/** Parameters for changeInfo: Modify supplementary tracking info (`tag` and `param`) for a registered tracking number in v1. Note: v1 /changeinfo accepts a single JSON object. */
public final class TrackingChangeInfoParams {
  private final String number;
  private final Long carrier;
  private final ChangeInfoItemV1Items items;

  private TrackingChangeInfoParams(Builder builder) {
    this.number = builder.number;
    this.carrier = builder.carrier;
    this.items = builder.items;
  }

  public static Builder builder() {
    return new Builder();
  }

  public String number() {
    return number;
  }

  public Optional<Long> carrier() {
    return Optional.ofNullable(carrier);
  }

  public ChangeInfoItemV1Items items() {
    return items;
  }

  public static final class Builder {
    private String number;
    private Long carrier;
    private ChangeInfoItemV1Items items;

    public Builder number(String number) {
      this.number = number;
      return this;
    }

    public Builder carrier(Long carrier) {
      this.carrier = carrier;
      return this;
    }

    public Builder items(ChangeInfoItemV1Items items) {
      this.items = items;
      return this;
    }

    public TrackingChangeInfoParams build() {
      if (number == null) {
        throw new IllegalStateException("number is required");
      }
      if (items == null) {
        throw new IllegalStateException("items is required");
      }
      return new TrackingChangeInfoParams(this);
    }
  }
}
