# ThoughtSpot.RestApi.Sdk.Model.VersionControlBrokenReferences
What a commit's broken-reference check found. It compares the Models and tables the commit changes or deletes with the files already on the branch, through the column uses recorded when each file was committed.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**Policy** | **string** | The policy the run used. | 
**Status** | **string** | Outcome of the check. | 
**Message** | **string** | A summary, or why the check did not run. | 
**UncheckedCount** | **int** | How many files on the branch could use what the commit changes but were not checked, having no recorded column uses: committed before the check existed, from an older cluster, or edited by hand. Committing them records them. | 
**IssueCount** | **int** | How many issues the check found in all, including any beyond the 100 in issues. | 
**Issues** | [**List&lt;VersionControlBrokenReferenceIssue&gt;**](VersionControlBrokenReferenceIssue.md) | The files the commit would leave broken, sorted by file name: at most 100. issue_count holds the total. | [optional] 

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

