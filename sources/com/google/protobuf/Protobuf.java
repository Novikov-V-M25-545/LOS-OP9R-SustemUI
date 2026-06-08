package com.google.protobuf;

import com.google.protobuf.ListFieldSchema;
import com.google.protobuf.ManifestSchemaFactory;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class Protobuf {
    public static final Protobuf INSTANCE;
    public ConcurrentMap schemaCache;
    public ManifestSchemaFactory schemaFactory;

    static {
        MessageInfoFactory messageInfoFactory;
        Protobuf protobuf = new Protobuf();
        protobuf.schemaCache = new ConcurrentHashMap();
        try {
            Class[] clsArr = new Class[0];
            messageInfoFactory = (MessageInfoFactory) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            messageInfoFactory = ManifestSchemaFactory.EMPTY_FACTORY;
        }
        MessageInfoFactory[] messageInfoFactoryArr = {GeneratedMessageInfoFactory.instance, messageInfoFactory};
        ManifestSchemaFactory.CompositeMessageInfoFactory compositeMessageInfoFactory = new ManifestSchemaFactory.CompositeMessageInfoFactory();
        compositeMessageInfoFactory.factories = messageInfoFactoryArr;
        ManifestSchemaFactory manifestSchemaFactory = new ManifestSchemaFactory();
        Charset charset = Internal.UTF_8;
        manifestSchemaFactory.messageInfoFactory = compositeMessageInfoFactory;
        VarHandle.storeStoreFence();
        protobuf.schemaFactory = manifestSchemaFactory;
        VarHandle.storeStoreFence();
        INSTANCE = protobuf;
    }

    public final Schema schemaFor(Class cls) {
        Schema schemaNewSchema;
        Class cls2;
        Internal.checkNotNull(cls, "messageType");
        Schema schema = (Schema) this.schemaCache.get(cls);
        if (schema != null) {
            return schema;
        }
        ManifestSchemaFactory manifestSchemaFactory = this.schemaFactory;
        manifestSchemaFactory.getClass();
        Class cls3 = SchemaUtil.GENERATED_MESSAGE_CLASS;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = SchemaUtil.GENERATED_MESSAGE_CLASS) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
        RawMessageInfo rawMessageInfoMessageInfoFor = manifestSchemaFactory.messageInfoFactory.messageInfoFor(cls);
        int i = rawMessageInfoMessageInfoFor.flags;
        MessageLite messageLite = rawMessageInfoMessageInfoFor.defaultInstance;
        if ((i & 2) == 2) {
            if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
                UnknownFieldSetLiteSchema unknownFieldSetLiteSchema = SchemaUtil.UNKNOWN_FIELD_SET_LITE_SCHEMA;
                ExtensionSchemaLite extensionSchemaLite = ExtensionSchemas.LITE_SCHEMA;
                MessageSetSchema messageSetSchema = new MessageSetSchema();
                messageSetSchema.unknownFieldSchema = unknownFieldSetLiteSchema;
                messageSetSchema.extensionSchema = extensionSchemaLite;
                messageSetSchema.defaultInstance = messageLite;
                VarHandle.storeStoreFence();
                schemaNewSchema = messageSetSchema;
            } else {
                UnknownFieldSetLiteSchema unknownFieldSetLiteSchema2 = SchemaUtil.UNKNOWN_FIELD_SET_FULL_SCHEMA;
                ExtensionSchemaLite extensionSchemaLite2 = ExtensionSchemas.FULL_SCHEMA;
                if (extensionSchemaLite2 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                MessageSetSchema messageSetSchema2 = new MessageSetSchema();
                messageSetSchema2.unknownFieldSchema = unknownFieldSetLiteSchema2;
                messageSetSchema2.extensionSchema = extensionSchemaLite2;
                messageSetSchema2.defaultInstance = messageLite;
                VarHandle.storeStoreFence();
                schemaNewSchema = messageSetSchema2;
            }
        } else if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            schemaNewSchema = rawMessageInfoMessageInfoFor.getSyntax().ordinal() != 1 ? MessageSchema.newSchema(rawMessageInfoMessageInfoFor, NewInstanceSchemas.LITE_SCHEMA, ListFieldSchema.LITE_INSTANCE, SchemaUtil.UNKNOWN_FIELD_SET_LITE_SCHEMA, ExtensionSchemas.LITE_SCHEMA, MapFieldSchemas.LITE_SCHEMA) : MessageSchema.newSchema(rawMessageInfoMessageInfoFor, NewInstanceSchemas.LITE_SCHEMA, ListFieldSchema.LITE_INSTANCE, SchemaUtil.UNKNOWN_FIELD_SET_LITE_SCHEMA, null, MapFieldSchemas.LITE_SCHEMA);
        } else if (rawMessageInfoMessageInfoFor.getSyntax().ordinal() != 1) {
            NewInstanceSchemaLite newInstanceSchemaLite = NewInstanceSchemas.FULL_SCHEMA;
            ListFieldSchema.ListFieldSchemaFull listFieldSchemaFull = ListFieldSchema.FULL_INSTANCE;
            UnknownFieldSetLiteSchema unknownFieldSetLiteSchema3 = SchemaUtil.UNKNOWN_FIELD_SET_FULL_SCHEMA;
            ExtensionSchemaLite extensionSchemaLite3 = ExtensionSchemas.FULL_SCHEMA;
            if (extensionSchemaLite3 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            schemaNewSchema = MessageSchema.newSchema(rawMessageInfoMessageInfoFor, newInstanceSchemaLite, listFieldSchemaFull, unknownFieldSetLiteSchema3, extensionSchemaLite3, MapFieldSchemas.FULL_SCHEMA);
        } else {
            schemaNewSchema = MessageSchema.newSchema(rawMessageInfoMessageInfoFor, NewInstanceSchemas.FULL_SCHEMA, ListFieldSchema.FULL_INSTANCE, SchemaUtil.UNKNOWN_FIELD_SET_FULL_SCHEMA, null, MapFieldSchemas.FULL_SCHEMA);
        }
        Schema schema2 = (Schema) ((ConcurrentHashMap) this.schemaCache).putIfAbsent(cls, schemaNewSchema);
        return schema2 != null ? schema2 : schemaNewSchema;
    }
}
