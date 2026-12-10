

# WebhookLiveboardScheduleEvent

Event that ThoughtSpot sends to a webhook subscribed to `LIVEBOARD_SCHEDULE` each time a scheduled Liveboard runs. ThoughtSpot sends one event for each ThoughtSpot user on the schedule and one event for all external email recipients together.  How the event arrives depends on the webhook configuration and the run: - No storage destination, no files: the request body is this object, sent as `application/json`. - No storage destination, with files: a `multipart/form-data` request. The `payload` field holds this object as JSON, and each file is a part named after its extension: `pdf_files`, `csv_files`, `xlsx_files` or `other_files`. - Storage destination (AWS S3 or GCP GCS) configured: always a `multipart/form-data` request, even when the run has no files. The `payload` field holds this object and the `file_attachments` field holds a `WebhookLiveboardScheduleFileAttachments` object as JSON. The files are written to the bucket and are not in the request.  If signature verification is configured, the request has a header (default `X-Webhook-Signature`) with the value `sha256=<signature>,t=<timestamp>`. `signature` is the hex-encoded HMAC-SHA256, keyed with the webhook secret, of `<timestamp>.` followed by the raw request body.   Version: 10.14.0.cl or later 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**eventId** | **String** | Unique identifier of the event. |  |
|**timestamp** | **String** | Time ThoughtSpot sent the event, as an RFC 3339 string in UTC. |  |
|**eventType** | [**EventTypeEnum**](#EventTypeEnum) | Type of the event. Always &#x60;LIVEBOARD_SCHEDULE&#x60; for this payload. |  |
|**schemaVersion** | **String** | Version of the payload format. Currently &#x60;1.0&#x60;. |  |
|**source** | [**WebhookEventSource**](WebhookEventSource.md) | ThoughtSpot instance and Org that sent the event. |  |
|**actor** | [**WebhookEventActor**](WebhookEventActor.md) | Who triggered the event. Always the system for schedules. |  |
|**metadataObject** | [**WebhookEventMetadataObject**](WebhookEventMetadataObject.md) | Liveboard the schedule exported. |  |
|**data** | [**WebhookLiveboardScheduleData**](WebhookLiveboardScheduleData.md) | Details of the schedule run and its recipients. |  |



## Enum: EventTypeEnum

| Name | Value |
|---- | -----|
| LIVEBOARD_SCHEDULE | &quot;LIVEBOARD_SCHEDULE&quot; |


## Implemented Interfaces

* Serializable


