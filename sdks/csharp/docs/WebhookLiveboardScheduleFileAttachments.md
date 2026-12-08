# ThoughtSpot.RestApi.Sdk.Model.WebhookLiveboardScheduleFileAttachments
Where ThoughtSpot stored the files of a Liveboard schedule run, sent as JSON in the `file_attachments` field of the request when the webhook has a storage destination. If some files fail to upload, the event is still sent: check `uploadStatus` on each file.   Version: 26.3.0.cl or later 

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Files** | [**List&lt;WebhookLiveboardScheduleStoredFile&gt;**](WebhookLiveboardScheduleStoredFile.md) | One entry per file. Empty when the run has no files or the storage destination could not be used. | 
**Error** | **string** | Sent when every upload failed or the storage destination could not be used. | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

