# ThoughtSpot.RestApi.Sdk.Model.VersionControlBrokenReferenceIssue
One file the commit would leave referring to a removed column or a missing table.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Kind** | **string** | What is broken. | 
**ObjId** | **string** | Object ID of the file&#39;s object. | 
**Type** | **string** | Type of the file&#39;s object. | [optional] 
**FileName** | **string** | Repository path of the file. | 
**InCommit** | **bool** | True when the file is part of this commit. | 
**ReferencedObject** | [**VersionControlBrokenReferenceTarget**](VersionControlBrokenReferenceTarget.md) |  | 
**MissingNames** | **List&lt;string&gt;** | Column names the commit renames or removes that the file still uses. STALE_DEPENDENT only, and absent when the referenced object is deleted. | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

