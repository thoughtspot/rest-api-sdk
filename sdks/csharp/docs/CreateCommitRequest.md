# ThoughtSpot.RestApi.Sdk.Model.CreateCommitRequest

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Objects** | [**List&lt;VersionControlCommitObjectInput&gt;**](VersionControlCommitObjectInput.md) | Objects to version in this run, each named by GUID, object ID, or name with its type. Every object must already exist in your Org, must have an object ID, and must be a Liveboard, an Answer, or a table, Model, view or SQL view. An object named more than once is versioned once. A run carries at most 50. | 
**CommitMessage** | **string** | Message for the single Git commit this run produces. Omit this to let ThoughtSpot generate one. | [optional] 
**PruneDeletedObjectFiles** | **bool?** | Also check every file on the branch against the objects in your Org, and remove the file of any object that no longer exists there, so the branch stops carrying deleted content. This is not limited to the objects in this request. | [optional] [default to false]
**BrokenReferencePolicy** | **string** | What the run does when this commit would leave files on the branch referring to columns it renames or removes or to Models or tables it deletes, or would add joins to tables missing from the branch. WARN, the default, pushes the commit; FAIL fails the run, not the request, so nothing is committed or pushed. Either way the run&#39;s broken_references in run search names those files. A refused commit shows there as a FAILED run with no revision, whose message is the refusal, starting with \&quot;Not committed:\&quot;; every object the commit would have written is FAILED with that message, while an object that had already failed export or was skipped keeps its own outcome; and broken_references has policy FAIL and status ISSUES_FOUND. FAIL refuses only what the check finds: a check that does not finish (NOT_CHECKED) lets the commit through, and files counted in unchecked_count are not checked.    Version: 27.2.0.cl or later  | [optional] [default to BrokenReferencePolicyEnum.WARN]

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

