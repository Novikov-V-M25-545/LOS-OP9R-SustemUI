package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.ManifestSchemaFactory;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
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
            messageInfoFactory = (MessageInfoFactory) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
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
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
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
            ExtensionSchemaLite extensionSchemaLite3 = null;
            NewInstanceSchemaLite newInstanceSchemaLite = NewInstanceSchemas.LITE_SCHEMA;
            ListFieldSchemaLite listFieldSchemaLite = ListFieldSchemas.LITE_SCHEMA;
            UnknownFieldSetLiteSchema unknownFieldSetLiteSchema3 = SchemaUtil.UNKNOWN_FIELD_SET_LITE_SCHEMA;
            if (rawMessageInfoMessageInfoFor.getSyntax().ordinal() != 1) {
                extensionSchemaLite3 = ExtensionSchemas.LITE_SCHEMA;
            }
            schemaNewSchema = MessageSchema.newSchema(rawMessageInfoMessageInfoFor, newInstanceSchemaLite, listFieldSchemaLite, unknownFieldSetLiteSchema3, extensionSchemaLite3, MapFieldSchemas.LITE_SCHEMA);
        } else {
            ExtensionSchemaLite extensionSchemaLite4 = null;
            NewInstanceSchemaLite newInstanceSchemaLite2 = NewInstanceSchemas.FULL_SCHEMA;
            ListFieldSchemaLite listFieldSchemaLite2 = ListFieldSchemas.FULL_SCHEMA;
            UnknownFieldSetLiteSchema unknownFieldSetLiteSchema4 = SchemaUtil.UNKNOWN_FIELD_SET_FULL_SCHEMA;
            if (rawMessageInfoMessageInfoFor.getSyntax().ordinal() != 1 && (extensionSchemaLite4 = ExtensionSchemas.FULL_SCHEMA) == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            schemaNewSchema = MessageSchema.newSchema(rawMessageInfoMessageInfoFor, newInstanceSchemaLite2, listFieldSchemaLite2, unknownFieldSetLiteSchema4, extensionSchemaLite4, MapFieldSchemas.FULL_SCHEMA);
        }
        Schema schema2 = (Schema) ((ConcurrentHashMap) this.schemaCache).putIfAbsent(cls, schemaNewSchema);
        return schema2 != null ? schema2 : schemaNewSchema;
    }
}
