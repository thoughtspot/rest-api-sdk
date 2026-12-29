# ThoughtSpot.RestApi.Sdk.Model.ExportOntologyRequest

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**ModelIdentifiers** | **List&lt;string&gt;** | GUIDs or obj_ids of the models whose ontology to export. Exports the entities each model owns: entities scoped to that model, or to several models that are all selected. | [optional] 
**AnalystIdentifiers** | **List&lt;string&gt;** | IDs of the Spotter analysts whose ontology to export. Exports every entity that names only selected analysts, whichever models it also names. | [optional] 
**IncludeAnalystModels** | **bool?** | When &#x60;true&#x60;, also selects every model the selected analysts use. The file lists those models, so importing it replaces exactly them. | [optional] [default to false]
**IncludeOrgLevelOntology** | **bool?** | When &#x60;true&#x60;, also selects the org-level ontology: entities that name no model and no analyst and apply to every question in the Org. Requires the &#x60;ADMINISTRATION&#x60; privilege. | [optional] [default to false]
**ExportAllOrgOntology** | **bool?** | When &#x60;true&#x60;, selects everything in the Org: every model, every analyst and the org-level ontology. Must be used on its own. Importing the resulting file replaces the target Org&#39;s whole ontology. Requires the &#x60;ADMINISTRATION&#x60; privilege. | [optional] [default to false]

[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)

