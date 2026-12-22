/*
 * NOTE: This class is auto generated. Do not edit the class manually.
 */

package com.thoughtspot.client.model;

import java.util.Objects;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Arrays;
import java.io.Serializable;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.thoughtspot.client.JSON;

/**
 * Export settings of the schedule. Only the top-level fields are typed: the nested parameter objects follow ThoughtSpot export options and can gain fields between releases.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.12.0")
public class WebhookLiveboardScheduleExportRequest implements Serializable {
  private static final long serialVersionUID = 1L;

  public static final String SERIALIZED_NAME_OBJECT_TYPE = "object_type";
  @SerializedName(SERIALIZED_NAME_OBJECT_TYPE)
  @javax.annotation.Nullable
  private String objectType;

  public static final String SERIALIZED_NAME_REQUEST_TYPE = "request_type";
  @SerializedName(SERIALIZED_NAME_REQUEST_TYPE)
  @javax.annotation.Nullable
  private String requestType;

  public static final String SERIALIZED_NAME_OUTPUT_TYPE = "output_type";
  @SerializedName(SERIALIZED_NAME_OUTPUT_TYPE)
  @javax.annotation.Nullable
  private String outputType;

  public static final String SERIALIZED_NAME_PDF_PARAMS = "pdf_params";
  @SerializedName(SERIALIZED_NAME_PDF_PARAMS)
  @javax.annotation.Nullable
  private Object pdfParams = null;

  public static final String SERIALIZED_NAME_LIVEBOARD_PARAMS = "liveboard_params";
  @SerializedName(SERIALIZED_NAME_LIVEBOARD_PARAMS)
  @javax.annotation.Nullable
  private Object liveboardParams = null;

  public WebhookLiveboardScheduleExportRequest() {
  }

  public WebhookLiveboardScheduleExportRequest objectType(@javax.annotation.Nullable String objectType) {
    this.objectType = objectType;
    return this;
  }

  /**
   * Type of object exported. &#x60;LIVEBOARD&#x60; for Liveboard schedules.
   * @return objectType
   */
  @javax.annotation.Nullable
  public String getObjectType() {
    return objectType;
  }

  public void setObjectType(@javax.annotation.Nullable String objectType) {
    this.objectType = objectType;
  }


  public WebhookLiveboardScheduleExportRequest requestType(@javax.annotation.Nullable String requestType) {
    this.requestType = requestType;
    return this;
  }

  /**
   * Type of export request. &#x60;SCHEDULE&#x60; for scheduled exports.
   * @return requestType
   */
  @javax.annotation.Nullable
  public String getRequestType() {
    return requestType;
  }

  public void setRequestType(@javax.annotation.Nullable String requestType) {
    this.requestType = requestType;
  }


  public WebhookLiveboardScheduleExportRequest outputType(@javax.annotation.Nullable String outputType) {
    this.outputType = outputType;
    return this;
  }

  /**
   * Format of the exported files, such as &#x60;PDF&#x60;, &#x60;CSV&#x60; or &#x60;XLSX&#x60;. More values may be added as ThoughtSpot supports more export formats.
   * @return outputType
   */
  @javax.annotation.Nullable
  public String getOutputType() {
    return outputType;
  }

  public void setOutputType(@javax.annotation.Nullable String outputType) {
    this.outputType = outputType;
  }


  public WebhookLiveboardScheduleExportRequest pdfParams(@javax.annotation.Nullable Object pdfParams) {
    this.pdfParams = pdfParams;
    return this;
  }

  /**
   * PDF options, such as &#x60;orientation&#x60; and &#x60;page_size&#x60;. Sent for PDF exports.
   * @return pdfParams
   */
  @javax.annotation.Nullable
  public Object getPdfParams() {
    return pdfParams;
  }

  public void setPdfParams(@javax.annotation.Nullable Object pdfParams) {
    this.pdfParams = pdfParams;
  }


  public WebhookLiveboardScheduleExportRequest liveboardParams(@javax.annotation.Nullable Object liveboardParams) {
    this.liveboardParams = liveboardParams;
    return this;
  }

  /**
   * Liveboard options, such as &#x60;layout_type&#x60;, &#x60;liveboard_viz_selection&#x60; and &#x60;print_document_params&#x60;.
   * @return liveboardParams
   */
  @javax.annotation.Nullable
  public Object getLiveboardParams() {
    return liveboardParams;
  }

  public void setLiveboardParams(@javax.annotation.Nullable Object liveboardParams) {
    this.liveboardParams = liveboardParams;
  }

  /**
   * A container for additional, undeclared properties.
   * This is a holder for any undeclared properties as specified with
   * the 'additionalProperties' keyword in the OAS document.
   */
  private Map<String, Object> additionalProperties;

  /**
   * Set the additional (undeclared) property with the specified name and value.
   * If the property does not already exist, create it otherwise replace it.
   *
   * @param key name of the property
   * @param value value of the property
   * @return the WebhookLiveboardScheduleExportRequest instance itself
   */
  public WebhookLiveboardScheduleExportRequest putAdditionalProperty(String key, Object value) {
    if (this.additionalProperties == null) {
        this.additionalProperties = new HashMap<String, Object>();
    }
    this.additionalProperties.put(key, value);
    return this;
  }

  /**
   * Return the additional (undeclared) property.
   *
   * @return a map of objects
   */
  public Map<String, Object> getAdditionalProperties() {
    return additionalProperties;
  }

  /**
   * Return the additional (undeclared) property with the specified name.
   *
   * @param key name of the property
   * @return an object
   */
  public Object getAdditionalProperty(String key) {
    if (this.additionalProperties == null) {
        return null;
    }
    return this.additionalProperties.get(key);
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    WebhookLiveboardScheduleExportRequest webhookLiveboardScheduleExportRequest = (WebhookLiveboardScheduleExportRequest) o;
    return Objects.equals(this.objectType, webhookLiveboardScheduleExportRequest.objectType) &&
        Objects.equals(this.requestType, webhookLiveboardScheduleExportRequest.requestType) &&
        Objects.equals(this.outputType, webhookLiveboardScheduleExportRequest.outputType) &&
        Objects.equals(this.pdfParams, webhookLiveboardScheduleExportRequest.pdfParams) &&
        Objects.equals(this.liveboardParams, webhookLiveboardScheduleExportRequest.liveboardParams)&&
        Objects.equals(this.additionalProperties, webhookLiveboardScheduleExportRequest.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(objectType, requestType, outputType, pdfParams, liveboardParams, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class WebhookLiveboardScheduleExportRequest {\n");
    sb.append("    objectType: ").append(toIndentedString(objectType)).append("\n");
    sb.append("    requestType: ").append(toIndentedString(requestType)).append("\n");
    sb.append("    outputType: ").append(toIndentedString(outputType)).append("\n");
    sb.append("    pdfParams: ").append(toIndentedString(pdfParams)).append("\n");
    sb.append("    liveboardParams: ").append(toIndentedString(liveboardParams)).append("\n");
    sb.append("    additionalProperties: ").append(toIndentedString(additionalProperties)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }


  public static HashSet<String> openapiFields;
  public static HashSet<String> openapiRequiredFields;

  static {
    // a set of all properties/fields (JSON key names)
    openapiFields = new HashSet<String>();
    openapiFields.add("object_type");
    openapiFields.add("request_type");
    openapiFields.add("output_type");
    openapiFields.add("pdf_params");
    openapiFields.add("liveboard_params");

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>();
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to WebhookLiveboardScheduleExportRequest
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!WebhookLiveboardScheduleExportRequest.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in WebhookLiveboardScheduleExportRequest is not found in the empty JSON string", WebhookLiveboardScheduleExportRequest.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("object_type") != null && !jsonObj.get("object_type").isJsonNull()) && !jsonObj.get("object_type").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `object_type` to be a primitive type in the JSON string but got `%s`", jsonObj.get("object_type").toString()));
      }
      if ((jsonObj.get("request_type") != null && !jsonObj.get("request_type").isJsonNull()) && !jsonObj.get("request_type").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `request_type` to be a primitive type in the JSON string but got `%s`", jsonObj.get("request_type").toString()));
      }
      if ((jsonObj.get("output_type") != null && !jsonObj.get("output_type").isJsonNull()) && !jsonObj.get("output_type").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `output_type` to be a primitive type in the JSON string but got `%s`", jsonObj.get("output_type").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!WebhookLiveboardScheduleExportRequest.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'WebhookLiveboardScheduleExportRequest' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<WebhookLiveboardScheduleExportRequest> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(WebhookLiveboardScheduleExportRequest.class));

       return (TypeAdapter<T>) new TypeAdapter<WebhookLiveboardScheduleExportRequest>() {
           @Override
           public void write(JsonWriter out, WebhookLiveboardScheduleExportRequest value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             obj.remove("additionalProperties");
             // serialize additional properties
             if (value.getAdditionalProperties() != null) {
               for (Map.Entry<String, Object> entry : value.getAdditionalProperties().entrySet()) {
                 if (entry.getValue() instanceof String)
                   obj.addProperty(entry.getKey(), (String) entry.getValue());
                 else if (entry.getValue() instanceof Number)
                   obj.addProperty(entry.getKey(), (Number) entry.getValue());
                 else if (entry.getValue() instanceof Boolean)
                   obj.addProperty(entry.getKey(), (Boolean) entry.getValue());
                 else if (entry.getValue() instanceof Character)
                   obj.addProperty(entry.getKey(), (Character) entry.getValue());
                 else {
                   JsonElement jsonElement = gson.toJsonTree(entry.getValue());
                   if (jsonElement.isJsonArray()) {
                     obj.add(entry.getKey(), jsonElement.getAsJsonArray());
                   } else {
                     obj.add(entry.getKey(), jsonElement.getAsJsonObject());
                   }
                 }
               }
             }
             elementAdapter.write(out, obj);
           }

           @Override
           public WebhookLiveboardScheduleExportRequest read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             WebhookLiveboardScheduleExportRequest instance = thisAdapter.fromJsonTree(jsonObj);
             for (Map.Entry<String, JsonElement> entry : jsonObj.entrySet()) {
               if (!openapiFields.contains(entry.getKey())) {
                 if (entry.getValue().isJsonPrimitive()) { // primitive type
                   if (entry.getValue().getAsJsonPrimitive().isString())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsString());
                   else if (entry.getValue().getAsJsonPrimitive().isNumber())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsNumber());
                   else if (entry.getValue().getAsJsonPrimitive().isBoolean())
                     instance.putAdditionalProperty(entry.getKey(), entry.getValue().getAsBoolean());
                   else
                     throw new IllegalArgumentException(String.format("The field `%s` has unknown primitive type. Value: %s", entry.getKey(), entry.getValue().toString()));
                 } else if (entry.getValue().isJsonArray()) {
                     instance.putAdditionalProperty(entry.getKey(), gson.fromJson(entry.getValue(), List.class));
                 } else { // JSON object
                     instance.putAdditionalProperty(entry.getKey(), gson.fromJson(entry.getValue(), HashMap.class));
                 }
               }
             }
             return instance;
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of WebhookLiveboardScheduleExportRequest given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of WebhookLiveboardScheduleExportRequest
   * @throws IOException if the JSON string is invalid with respect to WebhookLiveboardScheduleExportRequest
   */
  public static WebhookLiveboardScheduleExportRequest fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, WebhookLiveboardScheduleExportRequest.class);
  }

  /**
   * Convert an instance of WebhookLiveboardScheduleExportRequest to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

