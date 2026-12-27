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
import com.thoughtspot.client.model.VersionControlBrokenReferenceTarget;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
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
 * One file the commit would leave referring to a removed column or a missing table.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", comments = "Generator version: 7.12.0")
public class VersionControlBrokenReferenceIssue implements Serializable {
  private static final long serialVersionUID = 1L;

  /**
   * What is broken.
   */
  @JsonAdapter(KindEnum.Adapter.class)
  public enum KindEnum {
    STALE_DEPENDENT("STALE_DEPENDENT"),
    
    MISSING_JOIN_TARGET("MISSING_JOIN_TARGET");

    private String value;

    KindEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static KindEnum fromValue(String value) {
      for (KindEnum b : KindEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }

    public static class Adapter extends TypeAdapter<KindEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final KindEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public KindEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return KindEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      KindEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_KIND = "kind";
  @SerializedName(SERIALIZED_NAME_KIND)
  @javax.annotation.Nonnull
  private KindEnum kind;

  public static final String SERIALIZED_NAME_OBJ_ID = "obj_id";
  @SerializedName(SERIALIZED_NAME_OBJ_ID)
  @javax.annotation.Nonnull
  private String objId;

  /**
   * Type of the file&#39;s object.
   */
  @JsonAdapter(TypeEnum.Adapter.class)
  public enum TypeEnum {
    LIVEBOARD("LIVEBOARD"),
    
    ANSWER("ANSWER"),
    
    LOGICAL_TABLE("LOGICAL_TABLE"),
    
    LOGICAL_COLUMN("LOGICAL_COLUMN"),
    
    TEMPLATE_VARIABLE("TEMPLATE_VARIABLE");

    private String value;

    TypeEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static TypeEnum fromValue(String value) {
      for (TypeEnum b : TypeEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      return null;
    }

    public static class Adapter extends TypeAdapter<TypeEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final TypeEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public TypeEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return TypeEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      TypeEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_TYPE = "type";
  @SerializedName(SERIALIZED_NAME_TYPE)
  @javax.annotation.Nullable
  private TypeEnum type;

  public static final String SERIALIZED_NAME_FILE_NAME = "file_name";
  @SerializedName(SERIALIZED_NAME_FILE_NAME)
  @javax.annotation.Nonnull
  private String fileName;

  public static final String SERIALIZED_NAME_IN_COMMIT = "in_commit";
  @SerializedName(SERIALIZED_NAME_IN_COMMIT)
  @javax.annotation.Nonnull
  private Boolean inCommit;

  public static final String SERIALIZED_NAME_REFERENCED_OBJECT = "referenced_object";
  @SerializedName(SERIALIZED_NAME_REFERENCED_OBJECT)
  @javax.annotation.Nonnull
  private VersionControlBrokenReferenceTarget referencedObject;

  public static final String SERIALIZED_NAME_MISSING_NAMES = "missing_names";
  @SerializedName(SERIALIZED_NAME_MISSING_NAMES)
  @javax.annotation.Nullable
  private List<String> missingNames;

  public VersionControlBrokenReferenceIssue() {
  }

  public VersionControlBrokenReferenceIssue kind(@javax.annotation.Nonnull KindEnum kind) {
    this.kind = kind;
    return this;
  }

  /**
   * What is broken.
   * @return kind
   */
  @javax.annotation.Nonnull
  public KindEnum getKind() {
    return kind;
  }

  public void setKind(@javax.annotation.Nonnull KindEnum kind) {
    this.kind = kind;
  }


  public VersionControlBrokenReferenceIssue objId(@javax.annotation.Nonnull String objId) {
    this.objId = objId;
    return this;
  }

  /**
   * Object ID of the file&#39;s object.
   * @return objId
   */
  @javax.annotation.Nonnull
  public String getObjId() {
    return objId;
  }

  public void setObjId(@javax.annotation.Nonnull String objId) {
    this.objId = objId;
  }


  public VersionControlBrokenReferenceIssue type(@javax.annotation.Nullable TypeEnum type) {
    this.type = type;
    return this;
  }

  /**
   * Type of the file&#39;s object.
   * @return type
   */
  @javax.annotation.Nullable
  public TypeEnum getType() {
    return type;
  }

  public void setType(@javax.annotation.Nullable TypeEnum type) {
    this.type = type;
  }


  public VersionControlBrokenReferenceIssue fileName(@javax.annotation.Nonnull String fileName) {
    this.fileName = fileName;
    return this;
  }

  /**
   * Repository path of the file.
   * @return fileName
   */
  @javax.annotation.Nonnull
  public String getFileName() {
    return fileName;
  }

  public void setFileName(@javax.annotation.Nonnull String fileName) {
    this.fileName = fileName;
  }


  public VersionControlBrokenReferenceIssue inCommit(@javax.annotation.Nonnull Boolean inCommit) {
    this.inCommit = inCommit;
    return this;
  }

  /**
   * True when the file is part of this commit.
   * @return inCommit
   */
  @javax.annotation.Nonnull
  public Boolean getInCommit() {
    return inCommit;
  }

  public void setInCommit(@javax.annotation.Nonnull Boolean inCommit) {
    this.inCommit = inCommit;
  }


  public VersionControlBrokenReferenceIssue referencedObject(@javax.annotation.Nonnull VersionControlBrokenReferenceTarget referencedObject) {
    this.referencedObject = referencedObject;
    return this;
  }

  /**
   * Get referencedObject
   * @return referencedObject
   */
  @javax.annotation.Nonnull
  public VersionControlBrokenReferenceTarget getReferencedObject() {
    return referencedObject;
  }

  public void setReferencedObject(@javax.annotation.Nonnull VersionControlBrokenReferenceTarget referencedObject) {
    this.referencedObject = referencedObject;
  }


  public VersionControlBrokenReferenceIssue missingNames(@javax.annotation.Nullable List<String> missingNames) {
    this.missingNames = missingNames;
    return this;
  }

  public VersionControlBrokenReferenceIssue addMissingNamesItem(String missingNamesItem) {
    if (this.missingNames == null) {
      this.missingNames = new ArrayList<>();
    }
    this.missingNames.add(missingNamesItem);
    return this;
  }

  /**
   * Column names the commit renames or removes that the file still uses. STALE_DEPENDENT only, and absent when the referenced object is deleted.
   * @return missingNames
   */
  @javax.annotation.Nullable
  public List<String> getMissingNames() {
    return missingNames;
  }

  public void setMissingNames(@javax.annotation.Nullable List<String> missingNames) {
    this.missingNames = missingNames;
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
   * @return the VersionControlBrokenReferenceIssue instance itself
   */
  public VersionControlBrokenReferenceIssue putAdditionalProperty(String key, Object value) {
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
    VersionControlBrokenReferenceIssue versionControlBrokenReferenceIssue = (VersionControlBrokenReferenceIssue) o;
    return Objects.equals(this.kind, versionControlBrokenReferenceIssue.kind) &&
        Objects.equals(this.objId, versionControlBrokenReferenceIssue.objId) &&
        Objects.equals(this.type, versionControlBrokenReferenceIssue.type) &&
        Objects.equals(this.fileName, versionControlBrokenReferenceIssue.fileName) &&
        Objects.equals(this.inCommit, versionControlBrokenReferenceIssue.inCommit) &&
        Objects.equals(this.referencedObject, versionControlBrokenReferenceIssue.referencedObject) &&
        Objects.equals(this.missingNames, versionControlBrokenReferenceIssue.missingNames)&&
        Objects.equals(this.additionalProperties, versionControlBrokenReferenceIssue.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(kind, objId, type, fileName, inCommit, referencedObject, missingNames, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VersionControlBrokenReferenceIssue {\n");
    sb.append("    kind: ").append(toIndentedString(kind)).append("\n");
    sb.append("    objId: ").append(toIndentedString(objId)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    fileName: ").append(toIndentedString(fileName)).append("\n");
    sb.append("    inCommit: ").append(toIndentedString(inCommit)).append("\n");
    sb.append("    referencedObject: ").append(toIndentedString(referencedObject)).append("\n");
    sb.append("    missingNames: ").append(toIndentedString(missingNames)).append("\n");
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
    openapiFields.add("kind");
    openapiFields.add("obj_id");
    openapiFields.add("type");
    openapiFields.add("file_name");
    openapiFields.add("in_commit");
    openapiFields.add("referenced_object");
    openapiFields.add("missing_names");

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>();
    openapiRequiredFields.add("kind");
    openapiRequiredFields.add("obj_id");
    openapiRequiredFields.add("file_name");
    openapiRequiredFields.add("in_commit");
    openapiRequiredFields.add("referenced_object");
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to VersionControlBrokenReferenceIssue
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!VersionControlBrokenReferenceIssue.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in VersionControlBrokenReferenceIssue is not found in the empty JSON string", VersionControlBrokenReferenceIssue.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : VersionControlBrokenReferenceIssue.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("kind").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `kind` to be a primitive type in the JSON string but got `%s`", jsonObj.get("kind").toString()));
      }
      // validate the required field `kind`
      KindEnum.validateJsonElement(jsonObj.get("kind"));
      if (!jsonObj.get("obj_id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `obj_id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("obj_id").toString()));
      }
      if ((jsonObj.get("type") != null && !jsonObj.get("type").isJsonNull()) && !jsonObj.get("type").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `type` to be a primitive type in the JSON string but got `%s`", jsonObj.get("type").toString()));
      }
      // validate the optional field `type`
      if (jsonObj.get("type") != null && !jsonObj.get("type").isJsonNull()) {
        TypeEnum.validateJsonElement(jsonObj.get("type"));
      }
      if (!jsonObj.get("file_name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `file_name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("file_name").toString()));
      }
      // validate the required field `referenced_object`
      VersionControlBrokenReferenceTarget.validateJsonElement(jsonObj.get("referenced_object"));
      // ensure the optional json data is an array if present
      if (jsonObj.get("missing_names") != null && !jsonObj.get("missing_names").isJsonNull() && !jsonObj.get("missing_names").isJsonArray()) {
        throw new IllegalArgumentException(String.format("Expected the field `missing_names` to be an array in the JSON string but got `%s`", jsonObj.get("missing_names").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!VersionControlBrokenReferenceIssue.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'VersionControlBrokenReferenceIssue' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<VersionControlBrokenReferenceIssue> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(VersionControlBrokenReferenceIssue.class));

       return (TypeAdapter<T>) new TypeAdapter<VersionControlBrokenReferenceIssue>() {
           @Override
           public void write(JsonWriter out, VersionControlBrokenReferenceIssue value) throws IOException {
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
           public VersionControlBrokenReferenceIssue read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             JsonObject jsonObj = jsonElement.getAsJsonObject();
             // store additional fields in the deserialized instance
             VersionControlBrokenReferenceIssue instance = thisAdapter.fromJsonTree(jsonObj);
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
   * Create an instance of VersionControlBrokenReferenceIssue given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of VersionControlBrokenReferenceIssue
   * @throws IOException if the JSON string is invalid with respect to VersionControlBrokenReferenceIssue
   */
  public static VersionControlBrokenReferenceIssue fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, VersionControlBrokenReferenceIssue.class);
  }

  /**
   * Convert an instance of VersionControlBrokenReferenceIssue to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}

