# ThoughtSpot.RestApi.Sdk.Model.UpdateObjIdInput
Input for updating object ID of a metadata object.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**MetadataIdentifier** | **string** | GUID or name of the metadata object. A visualization must be identified by GUID. | [optional] 
**Type** | **string** | Type of metadata. Required if metadata_identifier is name of the object. | [optional] 
**CurrentObjId** | **string** | Current object ID value. | [optional] 
**NewObjId** | **string** | New object ID value to set. | 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

