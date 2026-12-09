package net.api17track.sdk;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TrackingService {
  private final Transport transport;

  TrackingService(Transport transport) {
    this.transport = transport;
  }

  /** Query registered tracking numbers filtered by number list (up to 200 comma-separated), carrier, upload source, package status, tracking status, push status, and UTC time windows. Returns 1 page of up to 40 records; does not initiate a carrier fetch. */
  public TrackListResponse list(TrackingListParams params) {
    Transport.Request request = new Transport.Request("POST", "/gettracklist");
    Map<String, Object> body = new LinkedHashMap<>();
    params.number().ifPresent(value -> body.put("number", value));
    params.carrier().ifPresent(value -> body.put("carrier", value));
    params.dataOrigin().ifPresent(value -> body.put("data_origin", value));
    params.packageStatus().ifPresent(value -> body.put("package_status", value));
    params.registerTimeFrom().ifPresent(value -> body.put("register_time_from", value));
    params.registerTimeTo().ifPresent(value -> body.put("register_time_to", value));
    params.trackingStatus().ifPresent(value -> body.put("tracking_status", value));
    params.syncStatus().ifPresent(value -> body.put("sync_status", value));
    params.trackTimeFrom().ifPresent(value -> body.put("track_time_from", value));
    params.trackTimeTo().ifPresent(value -> body.put("track_time_to", value));
    params.pushTimeFrom().ifPresent(value -> body.put("push_time_from", value));
    params.pushTimeTo().ifPresent(value -> body.put("push_time_to", value));
    params.pushStatus().ifPresent(value -> body.put("push_status", value));
    params.pushStatusCode().ifPresent(value -> body.put("push_status_code", value));
    params.stopTrackTimeFrom().ifPresent(value -> body.put("stop_track_time_from", value));
    params.stopTrackTimeTo().ifPresent(value -> body.put("stop_track_time_to", value));
    params.pageNo().ifPresent(value -> body.put("page_no", value));
    params.orderBy().ifPresent(value -> body.put("order_by", value));
    request.body(body);
    return TrackListResponse.fromJson(transport.execute(request));
  }

  /** Permanently delete up to 40 registered tracking numbers from your account. Deletion cannot be undone; re-registering a deleted number consumes a new quota. */
  public BatchOperationResponse delete(List<TrackNumberRef> body) {
    Transport.Request request = new Transport.Request("POST", "/deletetrack");
    request.body(body);
    return BatchOperationResponse.fromJson(transport.execute(request));
  }

  /** Reassign the primary or last-mile carrier code for up to 40 actively tracked shipments. Each tracking number may change carriers at most 5 times. */
  public ChangeCarrierResponse changeCarrier(List<ChangeCarrierItem> body) {
    Transport.Request request = new Transport.Request("POST", "/changecarrier");
    request.body(body);
    return ChangeCarrierResponse.fromJson(transport.execute(request));
  }

  /** Update attached registration metadata (tag, additional tracking fields, lang, translation_mode, remark, order_no, order_time) for up to 40 registered tracking numbers. */
  public BatchOperationResponse changeInfo(List<ChangeInfoItem> body) {
    Transport.Request request = new Transport.Request("POST", "/changeinfo");
    request.body(body);
    return BatchOperationResponse.fromJson(transport.execute(request));
  }

  /** Retrieve the latest standardized status, 9-stage milestone timeline, shipping addresses, timeliness metrics, misc parcel info, and full carrier event history for up to 40 registered tracking numbers. Does not initiate a new carrier fetch. */
  public TrackInfoResponse getInfo(List<TrackNumberRef> body) {
    Transport.Request request = new Transport.Request("POST", "/gettrackinfo");
    request.body(body);
    return TrackInfoResponse.fromJson(transport.execute(request));
  }

  /** Synchronously query tracking details for 1 tracking number per request (maximum timeout: 30 seconds). Unregistered numbers are not saved to your account; registered numbers trigger a webhook if tracking data changes. Supports cacheLevel=0 (Standard, 3h cache, default, 1 quota) and cacheLevel=1 (Instant, live carrier fetch, 10 quotas). Unsupported carriers: USPS (21051), Royal Mail (11031), Australia Post (1151), Direct Freight Express (101066), DHL eCommerce US (7047), and DHL Global Forwarding (100766). */
  public TrackInfoResponse getRealTimeInfo(List<RealTimeTrackItem> body) {
    Transport.Request request = new Transport.Request("POST", "/getRealTimeTrackInfo");
    request.body(body);
    return TrackInfoResponse.fromJson(transport.execute(request));
  }

  /** Queue up to 40 registered tracking numbers for manual webhook delivery through the universal push scheduler. */
  public BatchOperationResponse push(List<TrackNumberRef> body) {
    Transport.Request request = new Transport.Request("POST", "/push");
    request.body(body);
    return BatchOperationResponse.fromJson(transport.execute(request));
  }

  /** Submit up to 40 tracking numbers per batch (~400,000 numbers/hour capacity) for automated background tracking. Pass all known additional fields (destination postal code, ship date, etc.) and 17TRACK automatically selects what each carrier requires. */
  public RegisterResponse register(List<RegisterItem> body) {
    Transport.Request request = new Transport.Request("POST", "/register");
    request.body(body);
    return RegisterResponse.fromJson(transport.execute(request));
  }

  /** Restart automatic background tracking for up to 40 stopped tracking numbers. Each tracking number can only be restarted once. */
  public BatchOperationResponse retrack(List<TrackNumberRef> body) {
    Transport.Request request = new Transport.Request("POST", "/retrack");
    request.body(body);
    return BatchOperationResponse.fromJson(transport.execute(request));
  }

  /** Stop automatic background tracking and webhook notifications for up to 40 actively tracked shipments. Opposite of /retrack. */
  public BatchOperationResponse stop(List<TrackNumberRef> body) {
    Transport.Request request = new Transport.Request("POST", "/stoptrack");
    request.body(body);
    return BatchOperationResponse.fromJson(transport.execute(request));
  }
}
