

# WebhookLiveboardScheduleStoredFile

A file of a Liveboard schedule run and where it was stored.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**filename** | **String** | Name of the file. |  |
|**contentType** | **String** | MIME type of the file, such as &#x60;application/pdf&#x60;. |  |
|**size** | **Long** | Size of the file in bytes. |  |
|**provider** | **String** | Storage provider of the destination. Currently &#x60;AWS_S3&#x60; or &#x60;GCP_GCS&#x60;; more values may be added as ThoughtSpot supports more storage providers. |  |
|**bucketName** | **String** | Bucket the file was written to. Sent only for successful uploads. |  [optional] |
|**region** | **String** | AWS region of the bucket. Sent only for successful AWS S3 uploads. |  [optional] |
|**objectKey** | **String** | Object key of the file in the bucket. Sent only for successful uploads. |  [optional] |
|**uploadStatus** | [**UploadStatusEnum**](#UploadStatusEnum) | Whether the file was uploaded. |  |
|**errorMessage** | **String** | Why the upload failed. Sent only when &#x60;uploadStatus&#x60; is &#x60;FAILED&#x60;. |  [optional] |
|**uploadedAt** | **String** | When the file was uploaded, as an RFC 3339 string in UTC. For failed uploads this is &#x60;0001-01-01T00:00:00Z&#x60;. |  |



## Enum: UploadStatusEnum

| Name | Value |
|---- | -----|
| SUCCESS | &quot;SUCCESS&quot; |
| FAILED | &quot;FAILED&quot; |


## Implemented Interfaces

* Serializable


