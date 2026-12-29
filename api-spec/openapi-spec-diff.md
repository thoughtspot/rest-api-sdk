# API Changelog - app_ib_dev vs. 27.2.0.cl


## API Changes

### POST /api/rest/2.0/customization/email
-  added the new optional request property `template_properties/allOf[#/components/schemas/Template_Properties_Input_Create]/replacement_value_for_analyst`
-  added the new optional request property `template_properties/allOf[#/components/schemas/Template_Properties_Input_Create]/replacement_value_for_spotter`


### POST /api/rest/2.0/customization/email/update
-  added the new optional request property `template_properties/allOf[#/components/schemas/Template_Properties_Input_Create]/replacement_value_for_analyst`
-  added the new optional request property `template_properties/allOf[#/components/schemas/Template_Properties_Input_Create]/replacement_value_for_spotter`


### POST /api/rest/2.0/semantic-integrations/create
-  added the new optional request property `conversion_type`
-  added the optional property `conversion_type` to the response with the `200` status


### POST /api/rest/2.0/semantic-integrations/search
-  added the optional property `items/conversion_type` to the response with the `200` status


### POST /api/rest/2.0/semantic-integrations/{semantic_integration_identifier}/delete
-  added the non-success response with the status `409`


### POST /api/rest/2.0/semantic-integrations/{semantic_integration_identifier}/import
-  added the non-success response with the status `409`
-  added the optional property `conversion_type` to the response with the `200` status






