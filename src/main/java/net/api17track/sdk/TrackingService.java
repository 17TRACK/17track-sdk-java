package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TrackingService {
  private final Transport transport;

  TrackingService(Transport transport) {
    this.transport = transport;
  }

  /** Search registered tracking numbers in v1 by carrier, integer package_state, push_state, tracking_state, and UTC time windows. Returns compact keys (`w1`, `w2`, `b`, `c`, `e`, `rt`, `tt`, `pt`, `ps`, `st`, `sr`, `ir`, `ts`, `mc`, `tag`). */
  public TrackListResponseV1 list(TrackingListParams params) {
    Transport.Request request = new Transport.Request("POST", "/gettracklist");
    Map<String, Object> body = new LinkedHashMap<>();
    params.number().ifPresent(value -> body.put("number", value));
    params.carrier().ifPresent(value -> body.put("carrier", value));
    params.registerTimeFrom().ifPresent(value -> body.put("register_time_from", value));
    params.registerTimeTo().ifPresent(value -> body.put("register_time_to", value));
    params.trackingTimeFrom().ifPresent(value -> body.put("tracking_time_from", value));
    params.trackingTimeTo().ifPresent(value -> body.put("tracking_time_to", value));
    params.pushTimeFrom().ifPresent(value -> body.put("push_time_from", value));
    params.pushTimeTo().ifPresent(value -> body.put("push_time_to", value));
    params.pushState().ifPresent(value -> body.put("push_state", value));
    params.stopTimeFrom().ifPresent(value -> body.put("stop_time_from", value));
    params.stopTimeTo().ifPresent(value -> body.put("stop_time_to", value));
    params.packageState().ifPresent(value -> body.put("package_state", value));
    params.trackingState().ifPresent(value -> body.put("tracking_state", value));
    params.pageNo().ifPresent(value -> body.put("page_no", value));
    request.body(body);
    return TrackListResponseV1.fromJson(transport.execute(request));
  }

  /** Delete registered tracking numbers from your account in v1. */
  public BatchResponseV1 delete(List<DeleteTrackItemV1> body) {
    Transport.Request request = new Transport.Request("POST", "/deleteTrack");
    request.body(body);
    return BatchResponseV1.fromJson(transport.execute(request));
  }

  /** Change the primary or last-mile carrier code for up to 40 registered tracking numbers in v1. */
  public BatchResponseV1 changeCarrier(List<ChangeCarrierItemV1> body) {
    Transport.Request request = new Transport.Request("POST", "/changecarrier");
    request.body(body);
    return BatchResponseV1.fromJson(transport.execute(request));
  }

  /** Modify supplementary tracking info (`tag` and `param`) for a registered tracking number in v1. Note: v1 /changeinfo accepts a single JSON object. */
  public BatchResponseV1 changeInfo(TrackingChangeInfoParams params) {
    Transport.Request request = new Transport.Request("POST", "/changeinfo");
    Map<String, Object> body = new LinkedHashMap<>();
    body.put("number", params.number());
    params.carrier().ifPresent(value -> body.put("carrier", value));
    body.put("items", params.items());
    request.body(body);
    return BatchResponseV1.fromJson(transport.execute(request));
  }

  /** Retrieve legacy v1 compact tracking information (`w1`, `w2`, `b`, `c`, `e`, `f`, `z0`, `z1`, `z2`, `z9`, `ygt*`, `ylt*`, `is*`, `ln*`, `hs`, `yt`, `zex`) for up to 40 registered tracking numbers. */
  public TrackInfoResponseV1 getInfo(List<TrackNumberRefV1> body) {
    Transport.Request request = new Transport.Request("POST", "/gettrackinfo");
    request.body(body);
    return TrackInfoResponseV1.fromJson(transport.execute(request));
  }

  /** Queue up to 40 registered tracking numbers for manual webhook push delivery in Tracking API v1. */
  public BatchResponseV1 push(List<TrackNumberRefV1> body) {
    Transport.Request request = new Transport.Request("POST", "/push");
    request.body(body);
    return BatchResponseV1.fromJson(transport.execute(request));
  }

  /** Submit up to 40 tracking numbers per batch for automatic tracking in Tracking API v1 (deprecated; migrate to v2.4). */
  public RegisterResponseV1 register(List<RegisterItemV1> body) {
    Transport.Request request = new Transport.Request("POST", "/register");
    request.body(body);
    return RegisterResponseV1.fromJson(transport.execute(request));
  }

  /** Reactivate automatic tracking for up to 40 stopped tracking numbers in v1 (each number can be re-tracked once). */
  public BatchResponseV1 retrack(List<TrackNumberRefV1> body) {
    Transport.Request request = new Transport.Request("POST", "/retrack");
    request.body(body);
    return BatchResponseV1.fromJson(transport.execute(request));
  }

  /** Stop automatic tracking for up to 40 tracking numbers in v1. */
  public BatchResponseV1 stop(List<TrackNumberRefV1> body) {
    Transport.Request request = new Transport.Request("POST", "/stoptrack");
    request.body(body);
    return BatchResponseV1.fromJson(transport.execute(request));
  }
}
