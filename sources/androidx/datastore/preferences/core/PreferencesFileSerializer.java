package androidx.datastore.preferences.core;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.Serializer;
import androidx.datastore.core.UncloseableOutputStream;
import androidx.datastore.preferences.PreferencesProto$PreferenceMap;
import androidx.datastore.preferences.PreferencesProto$StringSet;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.CodedOutputStream;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.Internal;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import com.android.app.viewcapture.data.ViewNode;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PreferencesFileSerializer implements Serializer {
    public static final PreferencesFileSerializer INSTANCE = new PreferencesFileSerializer();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PreferencesProto$Value.ValueCase.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[6] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[3] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[4] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[5] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[7] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[8] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // androidx.datastore.core.Serializer
    public final Object getDefaultValue() {
        return new MutablePreferences(true);
    }

    @Override // androidx.datastore.core.Serializer
    public final Object readFrom(InputStream inputStream) throws CorruptionException {
        byte[] bArr;
        try {
            PreferencesProto$PreferenceMap from = PreferencesProto$PreferenceMap.parseFrom(inputStream);
            MutablePreferences mutablePreferences = new MutablePreferences(false);
            Preferences$Pair[] preferences$PairArr = (Preferences$Pair[]) Arrays.copyOf(new Preferences$Pair[0], 0);
            mutablePreferences.checkNotFrozen$datastore_preferences_core();
            if (preferences$PairArr.length > 0) {
                Preferences$Pair preferences$Pair = preferences$PairArr[0];
                throw null;
            }
            for (Map.Entry entry : from.getPreferencesMap().entrySet()) {
                String str = (String) entry.getKey();
                PreferencesProto$Value preferencesProto$Value = (PreferencesProto$Value) entry.getValue();
                str.getClass();
                preferencesProto$Value.getClass();
                PreferencesProto$Value.ValueCase valueCase = preferencesProto$Value.getValueCase();
                switch (valueCase == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueCase.ordinal()]) {
                    case -1:
                        throw new CorruptionException("Value case is null.", null);
                    case 0:
                    default:
                        throw new NoWhenBranchMatchedException();
                    case 1:
                        mutablePreferences.setUnchecked$datastore_preferences_core(new Preferences$Key(str), Boolean.valueOf(preferencesProto$Value.getBoolean()));
                        break;
                    case 2:
                        mutablePreferences.setUnchecked$datastore_preferences_core(new Preferences$Key(str), Float.valueOf(preferencesProto$Value.getFloat()));
                        break;
                    case 3:
                        mutablePreferences.setUnchecked$datastore_preferences_core(new Preferences$Key(str), Double.valueOf(preferencesProto$Value.getDouble()));
                        break;
                    case 4:
                        mutablePreferences.setUnchecked$datastore_preferences_core(new Preferences$Key(str), Integer.valueOf(preferencesProto$Value.getInteger()));
                        break;
                    case 5:
                        mutablePreferences.setUnchecked$datastore_preferences_core(new Preferences$Key(str), Long.valueOf(preferencesProto$Value.getLong()));
                        break;
                    case 6:
                        mutablePreferences.setUnchecked$datastore_preferences_core(new Preferences$Key(str), preferencesProto$Value.getString());
                        break;
                    case 7:
                        mutablePreferences.setUnchecked$datastore_preferences_core(new Preferences$Key(str), CollectionsKt.toSet(preferencesProto$Value.getStringSet().getStringsList()));
                        break;
                    case 8:
                        Preferences$Key preferences$Key = new Preferences$Key(str);
                        ByteString bytes = preferencesProto$Value.getBytes();
                        int size = bytes.size();
                        if (size == 0) {
                            bArr = Internal.EMPTY_BYTE_ARRAY;
                        } else {
                            byte[] bArr2 = new byte[size];
                            bytes.copyToInternal(size, bArr2);
                            bArr = bArr2;
                        }
                        mutablePreferences.setUnchecked$datastore_preferences_core(preferences$Key, bArr);
                        break;
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        throw new CorruptionException("Value not set.", null);
                }
            }
            return new MutablePreferences(new LinkedHashMap(mutablePreferences.asMap()), true);
        } catch (InvalidProtocolBufferException e) {
            throw new CorruptionException("Unable to parse preferences proto.", e);
        }
    }

    @Override // androidx.datastore.core.Serializer
    public final void writeTo(Object obj, UncloseableOutputStream uncloseableOutputStream) throws IOException {
        GeneratedMessageLite generatedMessageLiteBuild;
        Map mapAsMap = ((MutablePreferences) obj).asMap();
        PreferencesProto$PreferenceMap.Builder builderNewBuilder = PreferencesProto$PreferenceMap.newBuilder();
        for (Map.Entry entry : mapAsMap.entrySet()) {
            Preferences$Key preferences$Key = (Preferences$Key) entry.getKey();
            Object value = entry.getValue();
            String str = preferences$Key.name;
            if (value instanceof Boolean) {
                PreferencesProto$Value.Builder builderNewBuilder2 = PreferencesProto$Value.newBuilder();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                builderNewBuilder2.copyOnWrite();
                PreferencesProto$Value.access$500((PreferencesProto$Value) builderNewBuilder2.instance, zBooleanValue);
                generatedMessageLiteBuild = builderNewBuilder2.build();
            } else if (value instanceof Float) {
                PreferencesProto$Value.Builder builderNewBuilder3 = PreferencesProto$Value.newBuilder();
                float fFloatValue = ((Number) value).floatValue();
                builderNewBuilder3.copyOnWrite();
                PreferencesProto$Value.access$700((PreferencesProto$Value) builderNewBuilder3.instance, fFloatValue);
                generatedMessageLiteBuild = builderNewBuilder3.build();
            } else if (value instanceof Double) {
                PreferencesProto$Value.Builder builderNewBuilder4 = PreferencesProto$Value.newBuilder();
                double dDoubleValue = ((Number) value).doubleValue();
                builderNewBuilder4.copyOnWrite();
                PreferencesProto$Value.access$1900((PreferencesProto$Value) builderNewBuilder4.instance, dDoubleValue);
                generatedMessageLiteBuild = builderNewBuilder4.build();
            } else if (value instanceof Integer) {
                PreferencesProto$Value.Builder builderNewBuilder5 = PreferencesProto$Value.newBuilder();
                int iIntValue = ((Number) value).intValue();
                builderNewBuilder5.copyOnWrite();
                PreferencesProto$Value.access$900((PreferencesProto$Value) builderNewBuilder5.instance, iIntValue);
                generatedMessageLiteBuild = builderNewBuilder5.build();
            } else if (value instanceof Long) {
                PreferencesProto$Value.Builder builderNewBuilder6 = PreferencesProto$Value.newBuilder();
                long jLongValue = ((Number) value).longValue();
                builderNewBuilder6.copyOnWrite();
                PreferencesProto$Value.access$1100((PreferencesProto$Value) builderNewBuilder6.instance, jLongValue);
                generatedMessageLiteBuild = builderNewBuilder6.build();
            } else if (value instanceof String) {
                PreferencesProto$Value.Builder builderNewBuilder7 = PreferencesProto$Value.newBuilder();
                builderNewBuilder7.copyOnWrite();
                PreferencesProto$Value.access$1300((PreferencesProto$Value) builderNewBuilder7.instance, (String) value);
                generatedMessageLiteBuild = builderNewBuilder7.build();
            } else if (value instanceof Set) {
                PreferencesProto$Value.Builder builderNewBuilder8 = PreferencesProto$Value.newBuilder();
                PreferencesProto$StringSet.Builder builderNewBuilder9 = PreferencesProto$StringSet.newBuilder();
                builderNewBuilder9.copyOnWrite();
                PreferencesProto$StringSet.access$2700((PreferencesProto$StringSet) builderNewBuilder9.instance, (Set) value);
                builderNewBuilder8.copyOnWrite();
                PreferencesProto$Value.access$1600((PreferencesProto$Value) builderNewBuilder8.instance, (PreferencesProto$StringSet) builderNewBuilder9.build());
                generatedMessageLiteBuild = builderNewBuilder8.build();
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                PreferencesProto$Value.Builder builderNewBuilder10 = PreferencesProto$Value.newBuilder();
                byte[] bArr = (byte[]) value;
                ByteString byteStringCopyFrom = ByteString.copyFrom(bArr, 0, bArr.length);
                builderNewBuilder10.copyOnWrite();
                PreferencesProto$Value.access$2100((PreferencesProto$Value) builderNewBuilder10.instance, byteStringCopyFrom);
                generatedMessageLiteBuild = builderNewBuilder10.build();
            }
            builderNewBuilder.getClass();
            str.getClass();
            builderNewBuilder.copyOnWrite();
            PreferencesProto$PreferenceMap.access$100((PreferencesProto$PreferenceMap) builderNewBuilder.instance).put(str, (PreferencesProto$Value) generatedMessageLiteBuild);
        }
        PreferencesProto$PreferenceMap preferencesProto$PreferenceMap = (PreferencesProto$PreferenceMap) builderNewBuilder.build();
        int serializedSize = preferencesProto$PreferenceMap.getSerializedSize(null);
        Logger logger = CodedOutputStream.logger;
        if (serializedSize > 4096) {
            serializedSize = 4096;
        }
        CodedOutputStream.OutputStreamEncoder outputStreamEncoder = new CodedOutputStream.OutputStreamEncoder();
        if (serializedSize < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int iMax = Math.max(serializedSize, 20);
        outputStreamEncoder.buffer = new byte[iMax];
        outputStreamEncoder.limit = iMax;
        outputStreamEncoder.out = uncloseableOutputStream;
        VarHandle.storeStoreFence();
        preferencesProto$PreferenceMap.writeTo(outputStreamEncoder);
        if (outputStreamEncoder.position > 0) {
            outputStreamEncoder.doFlush();
        }
    }
}
