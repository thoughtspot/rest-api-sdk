# ThoughtSpot.RestApi.Sdk.Model.WebhookLiveboardScheduleStoredFile
A file of a Liveboard schedule run and where it was stored.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Filename** | **string** | Name of the file. | 
**ContentType** | **string** | MIME type of the file, such as &#x60;application/pdf&#x60;. | 
**Size** | **long** | Size of the file in bytes. | 
**Provider** | **string** | Storage provider of the destination. Currently &#x60;AWS_S3&#x60; or &#x60;GCP_GCS&#x60;; more values may be added as ThoughtSpot supports more storage providers. | 
**BucketName** | **string** | Bucket the file was written to. Sent only for successful uploads. | [optional] 
**Region** | **string** | AWS region of the bucket. Sent only for successful AWS S3 uploads. | [optional] 
**ObjectKey** | **string** | Object key of the file in the bucket. Sent only for successful uploads. | [optional] 
**UploadStatus** | **string** | Whether the file was uploaded. | 
**ErrorMessage** | **string** | Why the upload failed. Sent only when &#x60;uploadStatus&#x60; is &#x60;FAILED&#x60;. | [optional] 
**UploadedAt** | **string** | When the file was uploaded, as an RFC 3339 string in UTC. For failed uploads this is &#x60;0001-01-01T00:00:00Z&#x60;. | 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

