

# CreateCommitRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**objects** | [**List&lt;VersionControlCommitObjectInput&gt;**](VersionControlCommitObjectInput.md) | Objects to version in this run, each named by GUID, object ID, or name with its type. Every object must already exist in your Org, must have an object ID, and must be a Liveboard, an Answer, or a table, Model, view or SQL view. An object named more than once is versioned once. A run carries at most 50. |  |
|**commitMessage** | **String** | Message for the single Git commit this run produces. Omit this to let ThoughtSpot generate one. |  [optional] |
|**pruneDeletedObjectFiles** | **Boolean** | Also check every file on the branch against the objects in your Org, and remove the file of any object that no longer exists there, so the branch stops carrying deleted content. This is not limited to the objects in this request. |  [optional] |
|**brokenReferencePolicy** | [**BrokenReferencePolicyEnum**](#BrokenReferencePolicyEnum) | What to do when this commit would leave broken references on the branch, such as to a column it removes. WARN, the default, pushes the commit; FAIL fails the run and pushes nothing. See broken_references in run search.    Version: 27.2.0.cl or later  |  [optional] |



## Enum: BrokenReferencePolicyEnum

| Name | Value |
|---- | -----|
| WARN | &quot;WARN&quot; |
| FAIL | &quot;FAIL&quot; |


## Implemented Interfaces

* Serializable


