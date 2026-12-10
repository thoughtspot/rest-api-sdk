# ThoughtSpot.RestApi.Sdk.Model.WebhookLiveboardScheduleEvent
Event that ThoughtSpot sends to a webhook subscribed to `LIVEBOARD_SCHEDULE` each time a scheduled Liveboard runs. ThoughtSpot sends one event for each ThoughtSpot user on the schedule and one event for all external email recipients together.  How the event arrives depends on the webhook configuration and the run: - No storage destination, no files: the request body is this object, sent as `application/json`. - No storage destination, with files: a `multipart/form-data` request. The `payload` field holds this object as JSON, and each file is a part named after its extension: `pdf_files`, `csv_files`, `xlsx_files` or `other_files`. - Storage destination (AWS S3 or GCP GCS) configured: always a `multipart/form-data` request, even when the run has no files. The `payload` field holds this object and the `file_attachments` field holds a `WebhookLiveboardScheduleFileAttachments` object as JSON. The files are written to the bucket and are not in the request.  If signature verification is configured, the request has a header (default `X-Webhook-Signature`) with the value `sha256=<signature>,t=<timestamp>`. `signature` is the hex-encoded HMAC-SHA256, keyed with the webhook secret, of `<timestamp>.` followed by the raw request body.   Version: 10.14.0.cl or later 

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**EventId** | **string** | Unique identifier of the event. | 
**Timestamp** | **string** | Time ThoughtSpot sent the event, as an RFC 3339 string in UTC. | 
**EventType** | **string** | Type of the event. Always &#x60;LIVEBOARD_SCHEDULE&#x60; for this payload. | 
**SchemaVersion** | **string** | Version of the payload format. Currently &#x60;1.0&#x60;. | 
**Source** | [**WebhookEventSource**](WebhookEventSource.md) | ThoughtSpot instance and Org that sent the event. | 
**Actor** | [**WebhookEventActor**](WebhookEventActor.md) | Who triggered the event. Always the system for schedules. | 
**MetadataObject** | [**WebhookEventMetadataObject**](WebhookEventMetadataObject.md) | Liveboard the schedule exported. | 
**Data** | [**WebhookLiveboardScheduleData**](WebhookLiveboardScheduleData.md) | Details of the schedule run and its recipients. | 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

