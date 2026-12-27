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
 * A file of a Liveboard schedule run and where it was stored.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.12.0")
public class WebhookLiveboardScheduleStoredFile implements Serializable {
  private static final long serialVersionUID = 1L;

  public static final String SERIALIZED_NAME_FILENAME = "filename";
  @SerializedName(SERIALIZED_NAME_FILENAME)
  @javax.annotation.Nonnull
  private String filename;

  public static final String SERIALIZED_NAME_CONTENT_TYPE = "contentType";
  @SerializedName(SERIALIZED_NAME_CONTENT_TYPE)
  @javax.annotation.Nonnull
  private String contentType;

  public static final String SERIALIZED_NAME_SIZE = "size";
  @SerializedName(SERIALIZED_NAME_SIZE)
  @javax.annotation.Nonnull
  private Long size;

  public static final String SERIALIZED_NAME_PROVIDER = "provider";
  @SerializedName(SERIALIZED_NAME_PROVIDER)
  @javax.annotation.Nonnull
  private String provider;

  public static final String SERIALIZED_NAME_BUCKET_NAME = "bucketName";
  @SerializedName(SERIALIZED_NAME_BUCKET_NAME)
  @javax.annotation.Nullable
  private String bucketName;

  public static final String SERIALIZED_NAME_REGION = "region";
  @SerializedName(SERIALIZED_NAME_REGION)
  @javax.annotation.Nullable
  private String region;

  public static final String SERIALIZED_NAME_OBJECT_KEY = "objectKey";
  @SerializedName(SERIALIZED_NAME_OBJECT_KEY)
  @javax.annotation.Nullable
  private String objectKey;

  /**
   * Whether the file was uploaded.
   */
  @JsonAdapter(UploadStatusEnum.Adapter.class)
  public enum UploadStatusEnum {
    SUCCESS("SUCCESS"),
    
    FAILED("FAILED");

    private String value;

    UploadStatusEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static UploadStatusEnum fromValue(String value) {
      for (UploadStatusEnum b : UploadStatusEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }

    public static class Adapter extends TypeAdapter<UploadStatusEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final UploadStatusEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public UploadStatusEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return UploadStatusEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      UploadStatusEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_UPLOAD_STATUS = "uploadStatus";
  @SerializedName(SERIALIZED_NAME_UPLOAD_STATUS)
  @javax.annotation.Nonnull
  private UploadStatusEnum uploadStatus;

  public static final String SERIALIZED_NAME_ERROR_MESSAGE = "errorMessage";
  @SerializedName(SERIALIZED_NAME_ERROR_MESSAGE)
  @javax.annotation.Nullable
  private String errorMessage;

  public static final String SERIALIZED_NAME_UPLOADED_AT = "uploadedAt";
  @SerializedName(SERIALIZED_NAME_UPLOADED_AT)
  @javax.annotation.Nonnull
  private String uploadedAt;

  public WebhookLiveboardScheduleStoredFile() {
  }

  public WebhookLiveboardScheduleStoredFile filename(@javax.annotation.Nonnull String filename) {
    this.filename = filename;
    return this;
  }

  /**
   * Name of the file.
   * @return filename
   */
  @javax.annotation.Nonnull
  public String getFilename() {
    return filename;
  }

  public void setFilename(@javax.annotation.Nonnull String filename) {
    this.filename = filename;
  }


  public WebhookLiveboardScheduleStoredFile contentType(@javax.annotation.Nonnull String contentType) {
    this.contentType = contentType;
    return this;
  }

  /**
   * MIME type of the file, such as &#x60;application/pdf&#x60;.
   * @return contentType
   */
  @javax.annotation.Nonnull
  public String getContentType() {
    return contentType;
  }

  public void setContentType(@javax.annotation.Nonnull String contentType) {
    this.contentType = contentType;
  }


  public WebhookLiveboardScheduleStoredFile size(@javax.annotation.Nonnull Long size) {
    this.size = size;
    return this;
  }

  /**
   * Size of the file in bytes.
   * @return size
   */
  @javax.annotation.Nonnull
  public Long getSize() {
    return size;
  }

  public void setSize(@javax.annotation.Nonnull Long size) {
    this.size = size;
  }


  public WebhookLiveboardScheduleStoredFile provider(@javax.annotation.Nonnull String provider) {
    this.provider = provider;
    return this;
  }

  /**
   * Storage provider of the destination. Currently &#x60;AWS_S3&#x60; or &#x60;GCP_GCS&#x60;; more values may be added as ThoughtSpot supports more storage providers.
   * @return provider
   */
  @javax.annotation.Nonnull
  public String getProvider() {
    return provider;
  }

  public void setProvider(@javax.annotation.Nonnull String provider) {
    this.provider = provider;
  }


  public WebhookLiveboardScheduleStoredFile bucketName(@javax.annotation.Nullable String bucketName) {
    this.bucketName = bucketName;
    return this;
  }

  /**
   * Bucket the file was written to. Sent only for successful uploads.
   * @return bucketName
   */
  @javax.annotation.Nullable
  public String getBucketName() {
    return bucketName;
  }

  public void setBucketName(@javax.annotation.Nullable String bucketName) {
    this.bucketName = bucketName;
  }


  public WebhookLiveboardScheduleStoredFile region(@javax.annotation.Nullable String region) {
    this.region = region;
    return this;
  }

  /**
   * AWS region of the bucket. Sent only for successful AWS S3 uploads.
   * @return region
   */
  @javax.annotation.Nullable
  public String getRegion() {
    return region;
  }

  public void setRegion(@javax.annotation.Nullable String region) {
    this.region = region;
  }


  public WebhookLiveboardScheduleStoredFile objectKey(@javax.annotation.Nullable String objectKey) {
    this.objectKey = objectKey;
    return this;
  }

  /**
   * Object key of the file in the bucket. Sent only for successful uploads.
   * @return objectKey
   */
  @javax.annotation.Nullable
  public String getObjectKey() {
    return objectKey;
  }

  public void setObjectKey(@javax.annotation.Nullable String objectKey) {
    this.objectKey = objectKey;
  }


  public WebhookLiveboardScheduleStoredFile uploadStatus(@javax.annotation.Nonnull UploadStatusEnum uploadStatus) {
    this.uploadStatus = uploadStatus;
    return this;
  }

  /**
   * Whether the file was uploaded.
   * @return uploadStatus
   */
  @javax.annotation.Nonnull
  public UploadStatusEnum getUploadStatus() {
    return uploadStatus;
  }

  public void setUploadStatus(@javax.annotation.Nonnull UploadStatusEnum uploadStatus) {
    this.uploadStatus = uploadStatus;
  }


  public WebhookLiveboardScheduleStoredFile errorMessage(@javax.annotation.Nullable String errorMessage) {
    this.errorMessage = errorMessage;
    return this;
  }

  /**
   * Why the upload failed. Sent only when &#x60;uploadStatus&#x60; is &#x60;FAILED&#x60;.
   * @return errorMessage
   */
  @javax.annotation.Nullable
  public String getErrorMessage() {
    return errorMessage;
  }

  public void setErrorMessage(@javax.annotation.Nullable String errorMessage) {
    this.errorMessage = errorMessage;
  }


  public WebhookLiveboardScheduleStoredFile uploadedAt(@javax.annotation.Nonnull String uploadedAt) {
    this.uploadedAt = uploadedAt;
    return this;
  }

  /**
   * When the file was uploaded, as an RFC 3339 string in UTC. For failed uploads this is &#x60;0001-01-01T00:00:00Z&#x60;.
   * @return uploadedAt
   */
  @javax.annotation.Nonnull
  public String getUploadedAt() {
    return uploadedAt;
  }

  public void setUploadedAt(@javax.annotation.Nonnull String uploadedAt) {
    this.uploadedAt = uploadedAt;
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
   * @return the WebhookLiveboardScheduleStoredFile instance itself
   */
  public WebhookLiveboardScheduleStoredFile putAdditionalProperty(String key, Object value) {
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
    WebhookLiveboardScheduleStoredFile webhookLiveboardScheduleStoredFile = (WebhookLiveboardScheduleStoredFile) o;
    return Objects.equals(this.filename, webhookLiveboardScheduleStoredFile.filename) &&
        Objects.equals(this.contentType, webhookLiveboardScheduleStoredFile.contentType) &&
        Objects.equals(this.size, webhookLiveboardScheduleStoredFile.size) &&
        Objects.equals(this.provider, webhookLiveboardScheduleStoredFile.provider) &&
        Objects.equals(this.bucketName, webhookLiveboardScheduleStoredFile.bucketName) &&
        Objects.equals(this.region, webhookLiveboardScheduleStoredFile.region) &&
        Objects.equals(this.objectKey, webhookLiveboardScheduleStoredFile.objectKey) &&
        Objects.equals(this.uploadStatus, webhookLiveboardScheduleStoredFile.uploadStatus) &&
        Objects.equals(this.errorMessage, webhookLiveboardScheduleStoredFile.errorMessage) &&
        Objects.equals(this.uploadedAt, webhookLiveboardScheduleStoredFile.uploadedAt)&&
        Objects.equals(this.additionalProperties, webhookLiveboardScheduleStoredFile.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(filename, contentType, size, provider, bucketName, region, objectKey, uploadStatus, errorMessage, uploadedAt, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class WebhookLiveboardScheduleStoredFile {\n");
    sb.append("    filename: ").append(toIndentedString(filename)).append("\n");
    sb.append("    contentType: ").append(toIndentedString(contentType)).append("\n");
    sb.append("    size: ").append(toIndentedString(size)).append("\n");
    sb.append("    provider: ").append(toIndentedString(provider)).append("\n");
    sb.append("    bucketName: ").append(toIndentedString(bucketName)).append("\n");
    sb.append("    region: ").append(toIndentedString(region)).append("\n");
    sb.append("    objectKey: ").append(toIndentedString(objectKey)).append("\n");
    sb.append("    uploadStatus: ").append(toIndentedString(uploadStatus)).append("\n");
    sb.append("    errorMessage: ").append(toIndentedString(errorMessage)).append("\n");
    sb.append("    uploadedAt: ").append(toIndentedString(uploadedAt)).append("\n");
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
    openapiFields.add("filename");
    openapiFields.add("contentType");
    openapiFields.add("size");
    openapiFields.add("provider");
    openapiFields.add("bucketName");
    openapiFields.add("region");
    openapiFields.add("objectKey");
    openapiFields.add("uploadStatus");
    openapiFields.add("errorMessage");
    openapiFields.add("uploadedAt");

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>();
    openapiRequiredFields.add("filename");
    openapiRequiredFields.add("contentType");
    openapiRequiredFields.add("size");
    openapiRequiredFields.add("provider");
    openapiRequiredFields.add("uploadStatus");
    openapiRequiredFields.add("uploadedAt");
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to WebhookLiveboardScheduleStoredFile
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!WebhookLiveboardScheduleStoredFile.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in WebhookLiveboardScheduleStoredFile is not found in the empty JSON string", WebhookLiveboardScheduleStoredFile.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : WebhookLiveboardScheduleStoredFile.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("filename").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `filename` to be a primitive type in the JSON string but got `%s`", jsonObj.get("filename").toString()));
      }
      if (!jsonObj.get("contentType").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `contentType` to be a primitive type in the JSON string but got `%s`", jsonObj.get("contentType").toString()));
      }
      if (!jsonObj.get("provider").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `provider` to be a primitive type in the JSON string but got `%s`", jsonObj.get("provider").toString()));
      }
      if ((jsonObj.get("bucketName") != null && !jsonObj.get("bucketName").isJsonNull()) && !jsonObj.get("bucketName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `bucketName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("bucketName").toString()));
      }
      if ((jsonObj.get("region") != null && !jsonObj.get("region").isJsonNull()) && !jsonObj.get("region").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `region` to be a primitive type in the JSON string but got `%s`", jsonObj.get("region").toString()));
      }
      if ((jsonObj.get("objectKey") != null && !jsonObj.get("objectKey").isJsonNull()) && !jsonObj.get("objectKey").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `objectKey` to be a primitive type in the JSON string but got `%s`", jsonObj.get("objectKey").toString()));
      }
      if (!jsonObj.get("uploadStatus").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `uploadStatus` to be a primitive type in the JSON string but got `%s`", jsonObj.get("uploadStatus").toString()));
      }
      // validate the required field `uploadStatus`
      UploadStatusEnum.validateJsonElement(jsonObj.get("uploadStatus"));
      if ((jsonObj.get("errorMessage") != null && !jsonObj.get("errorMessage").isJsonNull()) && !jsonObj.get("errorMessage").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `errorMessage` to be a primitive type in the JSON string but got `%s`", jsonObj.get("errorMessage").toString()));
      }
      if (!jsonObj.get("uploadedAt").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `uploadedAt` to be a primitive type in the JSON string but got `%s`", jsonObj.get("uploadedAt").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!WebhookLiveboardScheduleStoredFile.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'WebhookLiveboardScheduleStoredFile' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<WebhookLiveboardScheduleStoredFile> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(WebhookLiveboardScheduleStoredFile.class));

       return (TypeAdapter<T>) new TypeAdapter<WebhookLiveboardScheduleStoredFile>() {
           @Override
           public void write(JsonWriter out, WebhookLiveboardScheduleStoredFile value) throws IOException {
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
           public WebhookLiveboardScheduleStoredFile read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             WebhookLiveboardScheduleStoredFile instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of WebhookLiveboardScheduleStoredFile given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of WebhookLiveboardScheduleStoredFile
   * @throws IOException if the JSON string is invalid with respect to WebhookLiveboardScheduleStoredFile
   */
  public static WebhookLiveboardScheduleStoredFile fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, WebhookLiveboardScheduleStoredFile.class);
  }

  /**
   * Convert an instance of WebhookLiveboardScheduleStoredFile to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

