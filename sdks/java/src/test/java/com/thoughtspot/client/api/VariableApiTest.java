/*
 * NOTE: This class is auto generated. Do not edit the class manually.
 */

package com.thoughtspot.client.api;

import com.thoughtspot.client.ApiException;
import com.thoughtspot.client.model.CreateVariableRequest;
import com.thoughtspot.client.model.DeleteVariablesRequest;
import com.thoughtspot.client.model.ErrorResponse;
import com.thoughtspot.client.model.PutVariableValuesRequest;
import com.thoughtspot.client.model.SearchVariablesRequest;
import com.thoughtspot.client.model.UpdateVariableRequest;
import com.thoughtspot.client.model.UpdateVariableValuesRequest;
import com.thoughtspot.client.model.Variable;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.io.InputStream;

/**
 * API tests for VariableApi
 */
@Disabled
public class VariableApiTest {

    private final VariableApi api = new VariableApi();

    /**
     *  Create a variable which can be used for parameterizing metadata objects    Version: 26.4.0.cl or later   Allows creating a variable which can be used for parameterizing metadata objects in ThoughtSpot.  Variables hold values that can differ by user, group, Org, or model, such as each user&#39;s region, which row-level security (RLS) rules and formulas can use.  Requires ADMINISTRATION role and TENANT scope. The CAN_MANAGE_VARIABLES permission allows you to manage Formula Variables in the current organization scope.  The API endpoint supports the following types of variables: * CONNECTION_PROPERTY - For connection properties * TABLE_MAPPING - For table mappings * CONNECTION_PROPERTY_PER_PRINCIPAL - For connection properties per principal. In order to use this please contact support to enable this. * FORMULA_VARIABLE - For Formula variables, introduced in 10.15.0.cl  When creating a variable, you need to specify: * The variable type * A unique name for the variable * Whether the variable contains sensitive values (defaults to false) * The data type of the variable, only specify for formula variables (defaults to null)  The operation will fail if: * The user lacks required permissions * The variable name already exists * The variable type is invalid     
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createVariableTest() throws ApiException {
        CreateVariableRequest createVariableRequest = null;
        Variable response = api.createVariable(createVariableRequest);
        // TODO: test validations
    }

    /**
     *  Delete a variable    Version: 10.14.0.cl or later   **Note:** This API endpoint is deprecated and will be removed from ThoughtSpot in a future release. Use [POST /api/rest/2.0/template/variables/delete](/api/rest/2.0/template/variables/delete) instead.  Allows deleting a variable from ThoughtSpot.  Requires ADMINISTRATION role and TENANT scope. The CAN_MANAGE_VARIABLES permission allows you to manage Formula Variables in the current organization scope.  The API endpoint requires: * The variable identifier (ID or name)  The operation will fail if: * The user lacks required permissions * The variable doesn&#39;t exist * The variable is being used by other objects      
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void deleteVariableTest() throws ApiException {
        String identifier = null;
        api.deleteVariable(identifier);
        // TODO: test validations
    }

    /**
     *  Delete variable(s)    Version: 26.4.0.cl or later   Allows deleting multiple variables from ThoughtSpot.  Variables hold values that can differ by user, group, Org, or model, such as each user&#39;s region, which row-level security (RLS) rules and formulas can use.  Requires ADMINISTRATION role and TENANT scope. The CAN_MANAGE_VARIABLES permission allows you to manage Formula Variables in the current organization scope.  The API endpoint requires: * The variable identifiers (IDs or names)  The operation will fail if: * The user lacks required permissions * Any of the variables don&#39;t exist * Any of the variables are being used by other objects      
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void deleteVariablesTest() throws ApiException {
        DeleteVariablesRequest deleteVariablesRequest = null;
        api.deleteVariables(deleteVariablesRequest);
        // TODO: test validations
    }

    /**
     *  Update values for a variable    Version: 26.4.0.cl or later   Allows updating values for a specific variable in ThoughtSpot.  Variables hold values that can differ by user, group, Org, or model, such as each user&#39;s region, which row-level security (RLS) rules and formulas can use. Use this to set or change a user&#39;s values, for example the regions they can see.  Requires ADMINISTRATION role. The CAN_MANAGE_VARIABLES permission allows you to manage Formula Variables in the current organization scope.  The API endpoint allows: * Adding new values to the variable * Replacing existing values * Deleting values from the variable * Resetting the values in a scope  When updating variable values, you need to specify: * The variable identifier (ID or name) * The values to add/replace/remove * The operation to perform (ADD, REPLACE, REMOVE, RESET)  Behaviour based on operation type: * ADD - Adds values to the variable if this is a list type variable, else same as replace. * REPLACE - Replaces all values of a given set of constraints with the current set of values. * REMOVE - Removes any values which match the set of conditions of the variables if this is a list type variable, else clears value. * RESET - Deletes every value in the scope the assignment names: all of that org&#39;s values, narrowed to the principal, the model, or both, when given. An assignment naming no org applies to the caller&#39;s org; in the all-orgs context, specify org_identifier. The values sent do not change what is deleted, but they are still required and validated against the variable type. From 27.2.0.cl, RESET applies only to the named scope; earlier releases cleared every value of the variable.  Re-sending values that already match the stored values for the targeted scope is a no-op: the request succeeds without modifying any data. This does not apply to the RESET operation or to sensitive variables, which are always written.      
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void putVariableValuesTest() throws ApiException {
        String identifier = null;
        PutVariableValuesRequest putVariableValuesRequest = null;
        api.putVariableValues(identifier, putVariableValuesRequest);
        // TODO: test validations
    }

    /**
     *  Search variables    Version: 26.4.0.cl or later   Allows searching for variables in ThoughtSpot.  Variables hold values that can differ by user, group, Org, or model, such as each user&#39;s region, which row-level security (RLS) rules and formulas can use.  Requires ADMINISTRATION role. The CAN_MANAGE_VARIABLES permission allows you to manage Formula Variables in the current organization scope.  The API endpoint supports searching variables by: * Variable identifier (ID or name) * Variable type * Name pattern (case-insensitive, supports % for wildcard)  The search results can be formatted in three ways: * METADATA - Returns only variable metadata (default) * METADATA_AND_VALUES - Returns variable metadata and values  The values can be filtered by scope: * org_identifier * principal_identifier * model_identifier   **Warning**: Do not set &#x60;record_size&#x60; to &#x60;-1&#x60;. On ThoughtSpot instances with a large number of objects or users, this can lead to slow responses, excessive logging, and out-of-memory failures. Specify an explicit &#x60;record_size&#x60; and iterate through pages programmatically.      
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void searchVariablesTest() throws ApiException {
        SearchVariablesRequest searchVariablesRequest = null;
        List<Variable> response = api.searchVariables(searchVariablesRequest);
        // TODO: test validations
    }

    /**
     *  Update a variable&#39;s name    Version: 26.4.0.cl or later   Allows updating a variable&#39;s name in ThoughtSpot.  Variables hold values that can differ by user, group, Org, or model, such as each user&#39;s region, which row-level security (RLS) rules and formulas can use.  Requires ADMINISTRATION role and TENANT scope. The CAN_MANAGE_VARIABLES permission allows you to manage Formula Variables in the current organization scope.  The API endpoint allows updating: * The variable name     
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void updateVariableTest() throws ApiException {
        String identifier = null;
        UpdateVariableRequest updateVariableRequest = null;
        api.updateVariable(identifier, updateVariableRequest);
        // TODO: test validations
    }

    /**
     *  Update values for multiple variables    Version: 10.14.0.cl or later   **Note:** This API endpoint is deprecated and will be removed from ThoughtSpot in a future release. Use [POST /api/rest/2.0/template/variables/{identifier}/update-values](/api/rest/2.0/template/variables/%7Bidentifier%7D/update-values) instead.  Allows updating values for multiple variables in ThoughtSpot.  Requires ADMINISTRATION role. The CAN_MANAGE_VARIABLES permission allows you to manage Formula Variables in the current organization scope.  The API endpoint allows: * Adding new values to variables * Replacing existing values * Deleting values from variables  When updating variable values, you need to specify: * The variable identifiers * The values to add/replace/remove for each variable * The operation to perform (ADD, REPLACE, REMOVE, RESET)  Behaviour based on operation type: * ADD - Adds values to the variable if this is a list type variable, else same as replace. * REPLACE - Replaces all values of a given set of constraints with the current set of values. * REMOVE - Removes any values which match the set of conditions of the variables if this is a list type variable, else clears value. * RESET - Deletes every value in the scope each entry of variable_value_scope names: all of that org&#39;s values, narrowed to the principal, the model, or both, when given. The values sent do not change what is deleted, but they are still required and validated against the variable type. From 27.2.0.cl, RESET applies only to the named scope; earlier releases cleared every value of the variable.  Re-sending values that already match the stored values for the targeted scope is a no-op: the request succeeds without modifying any data. This does not apply to the RESET operation or to sensitive variables, which are always written.      
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void updateVariableValuesTest() throws ApiException {
        UpdateVariableValuesRequest updateVariableValuesRequest = null;
        api.updateVariableValues(updateVariableValuesRequest);
        // TODO: test validations
    }

}
