package androidx.datastore.preferences.protobuf;

import androidx.activity.result.ActivityResultRegistry$register$3$$ExternalSyntheticOutline0;
import androidx.datastore.preferences.protobuf.Internal;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.MapEntryLite;
import androidx.datastore.preferences.protobuf.UnsafeUtil;
import com.android.app.viewcapture.data.ViewNode;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import lineageos.hardware.LineageHardwareManager;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MessageSchema implements Schema {
    public static final int[] EMPTY_INT_ARRAY = new int[0];
    public static final Unsafe UNSAFE;
    public int[] buffer;
    public int checkInitializedCount;
    public MessageLite defaultInstance;
    public int[] intArray;
    public ListFieldSchemaLite listFieldSchema;
    public boolean lite;
    public MapFieldSchemaLite mapFieldSchema;
    public int maxFieldNumber;
    public int minFieldNumber;
    public NewInstanceSchemaLite newInstanceSchema;
    public Object[] objects;
    public int repeatedFieldOffsetStart;
    public UnknownFieldSetLiteSchema unknownFieldSchema;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new UnsafeUtil.AnonymousClass1());
        } catch (Throwable unused) {
            unsafe = null;
        }
        UNSAFE = unsafe;
    }

    public static boolean isMutable(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).isMutable();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0383  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.datastore.preferences.protobuf.MessageSchema newSchema(androidx.datastore.preferences.protobuf.RawMessageInfo r33, androidx.datastore.preferences.protobuf.NewInstanceSchemaLite r34, androidx.datastore.preferences.protobuf.ListFieldSchemaLite r35, androidx.datastore.preferences.protobuf.UnknownFieldSetLiteSchema r36, androidx.datastore.preferences.protobuf.ExtensionSchemaLite r37, androidx.datastore.preferences.protobuf.MapFieldSchemaLite r38) {
        /*
            Method dump skipped, instruction units count: 1046
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.newSchema(androidx.datastore.preferences.protobuf.RawMessageInfo, androidx.datastore.preferences.protobuf.NewInstanceSchemaLite, androidx.datastore.preferences.protobuf.ListFieldSchemaLite, androidx.datastore.preferences.protobuf.UnknownFieldSetLiteSchema, androidx.datastore.preferences.protobuf.ExtensionSchemaLite, androidx.datastore.preferences.protobuf.MapFieldSchemaLite):androidx.datastore.preferences.protobuf.MessageSchema");
    }

    public static long offset(int i) {
        return i & 1048575;
    }

    public static int oneofIntAt(long j, Object obj) {
        return ((Integer) UnsafeUtil.getObject(j, obj)).intValue();
    }

    public static long oneofLongAt(long j, Object obj) {
        return ((Long) UnsafeUtil.getObject(j, obj)).longValue();
    }

    public static Field reflectField(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbM = ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("Field ", str, " for ");
            sbM.append(cls.getName());
            sbM.append(" not found. Known fields are ");
            sbM.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbM.toString());
        }
    }

    public static int type(int i) {
        return (i & 267386880) >>> 20;
    }

    public final boolean arePresentForEquals(GeneratedMessageLite generatedMessageLite, GeneratedMessageLite generatedMessageLite2, int i) {
        return isFieldPresent(i, generatedMessageLite) == isFieldPresent(i, generatedMessageLite2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    @Override // androidx.datastore.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(androidx.datastore.preferences.protobuf.GeneratedMessageLite r13, androidx.datastore.preferences.protobuf.GeneratedMessageLite r14) {
        /*
            Method dump skipped, instruction units count: 624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.equals(androidx.datastore.preferences.protobuf.GeneratedMessageLite, androidx.datastore.preferences.protobuf.GeneratedMessageLite):boolean");
    }

    public final void filterMapUnknownEnumValues(int i, Object obj, Object obj2) {
        int i2 = this.buffer[i];
        if (UnsafeUtil.getObject(typeAndOffsetAt(i) & 1048575, obj) == null) {
            return;
        }
        getEnumFieldVerifier(i);
    }

    public final void getEnumFieldVerifier(int i) {
        if (this.objects[((i / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    public final Schema getMessageFieldSchema(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.objects;
        Schema schema = (Schema) objArr[i2];
        if (schema != null) {
            return schema;
        }
        Schema schemaSchemaFor = Protobuf.INSTANCE.schemaFor((Class) objArr[i2 + 1]);
        objArr[i2] = schemaSchemaFor;
        return schemaSchemaFor;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x01d7  */
    @Override // androidx.datastore.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int getSerializedSize(androidx.datastore.preferences.protobuf.GeneratedMessageLite r19) {
        /*
            Method dump skipped, instruction units count: 1896
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.getSerializedSize(androidx.datastore.preferences.protobuf.GeneratedMessageLite):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d7 A[PHI: r3
  0x00d7: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x01f0, B:41:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode(androidx.datastore.preferences.protobuf.GeneratedMessageLite r12) {
        /*
            Method dump skipped, instruction units count: 746
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.hashCode(androidx.datastore.preferences.protobuf.GeneratedMessageLite):int");
    }

    public final boolean isFieldPresent(int i, Object obj) {
        int i2 = this.buffer[i + 2];
        long j = i2 & 1048575;
        if (j == 1048575) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i);
            long j2 = iTypeAndOffsetAt & 1048575;
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    if (Double.doubleToRawLongBits(UnsafeUtil.MEMORY_ACCESSOR.getDouble(j2, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(UnsafeUtil.MEMORY_ACCESSOR.getFloat(j2, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (UnsafeUtil.getLong(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (UnsafeUtil.getLong(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (UnsafeUtil.getInt(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (UnsafeUtil.getLong(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (UnsafeUtil.getInt(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return UnsafeUtil.MEMORY_ACCESSOR.getBoolean(j2, obj);
                case 8:
                    Object object = UnsafeUtil.getObject(j2, obj);
                    if (object instanceof String) {
                        return !((String) object).isEmpty();
                    }
                    if (object instanceof ByteString) {
                        return !ByteString.EMPTY.equals(object);
                    }
                    throw new IllegalArgumentException();
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                    if (UnsafeUtil.getObject(j2, obj) == null) {
                        return false;
                    }
                    break;
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    return !ByteString.EMPTY.equals(UnsafeUtil.getObject(j2, obj));
                case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                    if (UnsafeUtil.getInt(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                    if (UnsafeUtil.getInt(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                    if (UnsafeUtil.getInt(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                    if (UnsafeUtil.getLong(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                    if (UnsafeUtil.getInt(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (UnsafeUtil.getLong(j2, obj) == 0) {
                        return false;
                    }
                    break;
                case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                    if (UnsafeUtil.getObject(j2, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i2 >>> 20)) & UnsafeUtil.getInt(j, obj)) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public final boolean isInitialized(Object obj) {
        int i;
        int i2;
        int i3;
        int[] iArr = this.buffer;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.checkInitializedCount) {
            int i7 = this.intArray[i6];
            int i8 = iArr[i7];
            int iTypeAndOffsetAt = typeAndOffsetAt(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = UNSAFE.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i5;
                i = i10;
            } else {
                int i12 = i5;
                i = i4;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & iTypeAndOffsetAt) == 0 || isFieldPresent(obj, i2, i, i3, i11)) {
                int iType = type(iTypeAndOffsetAt);
                if (iType != 9 && iType != 17) {
                    if (iType != 27) {
                        if (iType == 60 || iType == 68) {
                            if (!isOneofPresent(i8, i2, obj) || getMessageFieldSchema(i2).isInitialized(UnsafeUtil.getObject(iTypeAndOffsetAt & 1048575, obj))) {
                                i6++;
                                i4 = i;
                                i5 = i3;
                            }
                        } else if (iType != 49) {
                            if (iType != 50) {
                                continue;
                            } else {
                                MapFieldSchemaLite mapFieldSchemaLite = this.mapFieldSchema;
                                Object object = UnsafeUtil.getObject(iTypeAndOffsetAt & 1048575, obj);
                                mapFieldSchemaLite.getClass();
                                MapFieldLite mapFieldLite = (MapFieldLite) object;
                                if (!mapFieldLite.isEmpty() && ((MapEntryLite) this.objects[(i2 / 3) * 2]).metadata.valueType.getJavaType() == WireFormat$JavaType.MESSAGE) {
                                    Schema schemaSchemaFor = null;
                                    for (Object obj2 : mapFieldLite.values()) {
                                        if (schemaSchemaFor == null) {
                                            schemaSchemaFor = Protobuf.INSTANCE.schemaFor(obj2.getClass());
                                        }
                                        if (!schemaSchemaFor.isInitialized(obj2)) {
                                        }
                                    }
                                }
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        }
                    }
                    List list = (List) UnsafeUtil.getObject(iTypeAndOffsetAt & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        Schema messageFieldSchema = getMessageFieldSchema(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (messageFieldSchema.isInitialized(list.get(i13))) {
                            }
                        }
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                } else if (!isFieldPresent(obj, i2, i, i3, i11) || getMessageFieldSchema(i2).isInitialized(UnsafeUtil.getObject(iTypeAndOffsetAt & 1048575, obj))) {
                    i6++;
                    i4 = i;
                    i5 = i3;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean isOneofPresent(int i, int i2, Object obj) {
        return UnsafeUtil.getInt((long) (this.buffer[i2 + 2] & 1048575), obj) == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    @Override // androidx.datastore.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void makeImmutable(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.makeImmutable(java.lang.Object):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    @Override // androidx.datastore.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mergeFrom(java.lang.Object r11, java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 634
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.mergeFrom(java.lang.Object, java.lang.Object):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x009c, code lost:
    
        r7.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009f, code lost:
    
        r10.popLimit(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a2, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mergeMap(java.lang.Object r8, int r9, java.lang.Object r10, androidx.datastore.preferences.protobuf.ExtensionRegistryLite r11, androidx.datastore.preferences.protobuf.CodedInputStreamReader r12) throws androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException {
        /*
            r7 = this;
            androidx.datastore.preferences.protobuf.MapFieldSchemaLite r0 = r7.mapFieldSchema
            int r7 = r7.typeAndOffsetAt(r9)
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r7 = r7 & r9
            long r1 = (long) r7
            java.lang.Object r7 = androidx.datastore.preferences.protobuf.UnsafeUtil.getObject(r1, r8)
            if (r7 != 0) goto L1e
            r0.getClass()
            androidx.datastore.preferences.protobuf.MapFieldLite r7 = androidx.datastore.preferences.protobuf.MapFieldLite.EMPTY_MAP_FIELD
            androidx.datastore.preferences.protobuf.MapFieldLite r7 = r7.mutableCopy()
            androidx.datastore.preferences.protobuf.UnsafeUtil.putObject(r1, r8, r7)
            goto L37
        L1e:
            r0.getClass()
            r9 = r7
            androidx.datastore.preferences.protobuf.MapFieldLite r9 = (androidx.datastore.preferences.protobuf.MapFieldLite) r9
            boolean r9 = r9.isMutable()
            if (r9 != 0) goto L37
            androidx.datastore.preferences.protobuf.MapFieldLite r9 = androidx.datastore.preferences.protobuf.MapFieldLite.EMPTY_MAP_FIELD
            androidx.datastore.preferences.protobuf.MapFieldLite r9 = r9.mutableCopy()
            androidx.datastore.preferences.protobuf.MapFieldSchemaLite.mergeFrom(r9, r7)
            androidx.datastore.preferences.protobuf.UnsafeUtil.putObject(r1, r8, r9)
            r7 = r9
        L37:
            r0.getClass()
            androidx.datastore.preferences.protobuf.MapFieldLite r7 = (androidx.datastore.preferences.protobuf.MapFieldLite) r7
            androidx.datastore.preferences.protobuf.MapEntryLite r10 = (androidx.datastore.preferences.protobuf.MapEntryLite) r10
            androidx.datastore.preferences.protobuf.MapEntryLite$Metadata r8 = r10.metadata
            r9 = 2
            r12.requireWireType(r9)
            androidx.datastore.preferences.protobuf.CodedInputStream r10 = r12.input
            int r0 = r10.readUInt32()
            int r0 = r10.pushLimit(r0)
            r8.getClass()
            androidx.datastore.preferences.PreferencesProto$Value r1 = r8.defaultValue
            java.lang.String r2 = ""
            r3 = r1
        L56:
            int r4 = r12.getFieldNumber()     // Catch: java.lang.Throwable -> L7a
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L9c
            boolean r5 = r10.isAtEnd()     // Catch: java.lang.Throwable -> L7a
            if (r5 == 0) goto L66
            goto L9c
        L66:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L87
            if (r4 == r9) goto L7c
            boolean r4 = r12.skipField()     // Catch: java.lang.Throwable -> L7a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L8f
            if (r4 == 0) goto L74
            goto L56
        L74:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r4 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L7a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L8f
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L7a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L8f
            throw r4     // Catch: java.lang.Throwable -> L7a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L8f
        L7a:
            r7 = move-exception
            goto La3
        L7c:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r4 = r8.valueType     // Catch: java.lang.Throwable -> L7a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L8f
            java.lang.Class r5 = r1.getClass()     // Catch: java.lang.Throwable -> L7a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L8f
            java.lang.Object r3 = r12.readField(r4, r5, r11)     // Catch: java.lang.Throwable -> L7a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L8f
            goto L56
        L87:
            androidx.datastore.preferences.protobuf.WireFormat$FieldType r4 = r8.keyType     // Catch: java.lang.Throwable -> L7a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L8f
            r5 = 0
            java.lang.Object r2 = r12.readField(r4, r5, r5)     // Catch: java.lang.Throwable -> L7a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L8f
            goto L56
        L8f:
            boolean r4 = r12.skipField()     // Catch: java.lang.Throwable -> L7a
            if (r4 == 0) goto L96
            goto L56
        L96:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r7 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L7a
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L7a
            throw r7     // Catch: java.lang.Throwable -> L7a
        L9c:
            r7.put(r2, r3)     // Catch: java.lang.Throwable -> L7a
            r10.popLimit(r0)
            return
        La3:
            r10.popLimit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.mergeMap(java.lang.Object, int, java.lang.Object, androidx.datastore.preferences.protobuf.ExtensionRegistryLite, androidx.datastore.preferences.protobuf.CodedInputStreamReader):void");
    }

    public final void mergeMessage(int i, Object obj, Object obj2) {
        if (isFieldPresent(i, obj2)) {
            long jTypeAndOffsetAt = typeAndOffsetAt(i) & 1048575;
            Unsafe unsafe = UNSAFE;
            Object object = unsafe.getObject(obj2, jTypeAndOffsetAt);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.buffer[i] + " is present but null: " + obj2);
            }
            Schema messageFieldSchema = getMessageFieldSchema(i);
            if (!isFieldPresent(i, obj)) {
                if (isMutable(object)) {
                    GeneratedMessageLite generatedMessageLiteNewInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(generatedMessageLiteNewInstance, object);
                    unsafe.putObject(obj, jTypeAndOffsetAt, generatedMessageLiteNewInstance);
                } else {
                    unsafe.putObject(obj, jTypeAndOffsetAt, object);
                }
                setFieldPresent(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jTypeAndOffsetAt);
            if (!isMutable(object2)) {
                GeneratedMessageLite generatedMessageLiteNewInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(generatedMessageLiteNewInstance2, object2);
                unsafe.putObject(obj, jTypeAndOffsetAt, generatedMessageLiteNewInstance2);
                object2 = generatedMessageLiteNewInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
        }
    }

    public final void mergeOneofMessage(int i, Object obj, Object obj2) {
        int[] iArr = this.buffer;
        int i2 = iArr[i];
        if (isOneofPresent(i2, i, obj2)) {
            long jTypeAndOffsetAt = typeAndOffsetAt(i) & 1048575;
            Unsafe unsafe = UNSAFE;
            Object object = unsafe.getObject(obj2, jTypeAndOffsetAt);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2);
            }
            Schema messageFieldSchema = getMessageFieldSchema(i);
            if (!isOneofPresent(i2, i, obj)) {
                if (isMutable(object)) {
                    GeneratedMessageLite generatedMessageLiteNewInstance = messageFieldSchema.newInstance();
                    messageFieldSchema.mergeFrom(generatedMessageLiteNewInstance, object);
                    unsafe.putObject(obj, jTypeAndOffsetAt, generatedMessageLiteNewInstance);
                } else {
                    unsafe.putObject(obj, jTypeAndOffsetAt, object);
                }
                setOneofPresent(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jTypeAndOffsetAt);
            if (!isMutable(object2)) {
                GeneratedMessageLite generatedMessageLiteNewInstance2 = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(generatedMessageLiteNewInstance2, object2);
                unsafe.putObject(obj, jTypeAndOffsetAt, generatedMessageLiteNewInstance2);
                object2 = generatedMessageLiteNewInstance2;
            }
            messageFieldSchema.mergeFrom(object2, object);
        }
    }

    public final Object mutableMessageFieldForMerge(int i, Object obj) {
        Schema messageFieldSchema = getMessageFieldSchema(i);
        long jTypeAndOffsetAt = typeAndOffsetAt(i) & 1048575;
        if (!isFieldPresent(i, obj)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(obj, jTypeAndOffsetAt);
        if (isMutable(object)) {
            return object;
        }
        GeneratedMessageLite generatedMessageLiteNewInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(generatedMessageLiteNewInstance, object);
        }
        return generatedMessageLiteNewInstance;
    }

    public final Object mutableOneofMessageFieldForMerge(int i, int i2, Object obj) {
        Schema messageFieldSchema = getMessageFieldSchema(i2);
        if (!isOneofPresent(i, i2, obj)) {
            return messageFieldSchema.newInstance();
        }
        Object object = UNSAFE.getObject(obj, typeAndOffsetAt(i2) & 1048575);
        if (isMutable(object)) {
            return object;
        }
        GeneratedMessageLite generatedMessageLiteNewInstance = messageFieldSchema.newInstance();
        if (object != null) {
            messageFieldSchema.mergeFrom(generatedMessageLiteNewInstance, object);
        }
        return generatedMessageLiteNewInstance;
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public final GeneratedMessageLite newInstance() {
        NewInstanceSchemaLite newInstanceSchemaLite = this.newInstanceSchema;
        MessageLite messageLite = this.defaultInstance;
        newInstanceSchemaLite.getClass();
        return ((GeneratedMessageLite) messageLite).newMutableInstance$1();
    }

    public final int positionForFieldNumber(int i) {
        if (i >= this.minFieldNumber && i <= this.maxFieldNumber) {
            int[] iArr = this.buffer;
            int length = (iArr.length / 3) - 1;
            int i2 = 0;
            while (i2 <= length) {
                int i3 = (length + i2) >>> 1;
                int i4 = i3 * 3;
                int i5 = iArr[i4];
                if (i == i5) {
                    return i4;
                }
                if (i < i5) {
                    length = i3 - 1;
                } else {
                    i2 = i3 + 1;
                }
            }
        }
        return -1;
    }

    public final void readGroupList(Object obj, long j, CodedInputStreamReader codedInputStreamReader, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int tag;
        this.listFieldSchema.getClass();
        Internal.ProtobufList protobufListMutableListAt = ListFieldSchemaLite.mutableListAt(j, obj);
        CodedInputStream codedInputStream = codedInputStreamReader.input;
        int i = codedInputStreamReader.tag;
        if ((i & 7) != 3) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            GeneratedMessageLite generatedMessageLiteNewInstance = schema.newInstance();
            codedInputStreamReader.mergeGroupFieldInternal(generatedMessageLiteNewInstance, schema, extensionRegistryLite);
            schema.makeImmutable(generatedMessageLiteNewInstance);
            ((ProtobufArrayList) protobufListMutableListAt).add(generatedMessageLiteNewInstance);
            if (codedInputStream.isAtEnd() || codedInputStreamReader.nextTag != 0) {
                return;
            } else {
                tag = codedInputStream.readTag();
            }
        } while (tag == i);
        codedInputStreamReader.nextTag = tag;
    }

    public final void readMessageList(Object obj, int i, CodedInputStreamReader codedInputStreamReader, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int tag;
        this.listFieldSchema.getClass();
        Internal.ProtobufList protobufListMutableListAt = ListFieldSchemaLite.mutableListAt(i & 1048575, obj);
        CodedInputStream codedInputStream = codedInputStreamReader.input;
        int i2 = codedInputStreamReader.tag;
        if ((i2 & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            GeneratedMessageLite generatedMessageLiteNewInstance = schema.newInstance();
            codedInputStreamReader.mergeMessageFieldInternal(generatedMessageLiteNewInstance, schema, extensionRegistryLite);
            schema.makeImmutable(generatedMessageLiteNewInstance);
            ((ProtobufArrayList) protobufListMutableListAt).add(generatedMessageLiteNewInstance);
            if (codedInputStream.isAtEnd() || codedInputStreamReader.nextTag != 0) {
                return;
            } else {
                tag = codedInputStream.readTag();
            }
        } while (tag == i2);
        codedInputStreamReader.nextTag = tag;
    }

    public final void readString(int i, CodedInputStreamReader codedInputStreamReader, Object obj) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((536870912 & i) != 0) {
            codedInputStreamReader.requireWireType(2);
            UnsafeUtil.putObject(i & 1048575, obj, codedInputStreamReader.input.readStringRequireUtf8());
        } else if (!this.lite) {
            UnsafeUtil.putObject(i & 1048575, obj, codedInputStreamReader.readBytes());
        } else {
            codedInputStreamReader.requireWireType(2);
            UnsafeUtil.putObject(i & 1048575, obj, codedInputStreamReader.input.readString());
        }
    }

    public final void readStringList(int i, CodedInputStreamReader codedInputStreamReader, Object obj) throws InvalidProtocolBufferException.InvalidWireTypeException {
        ListFieldSchemaLite listFieldSchemaLite = this.listFieldSchema;
        if ((536870912 & i) != 0) {
            listFieldSchemaLite.getClass();
            codedInputStreamReader.readStringListInternal(ListFieldSchemaLite.mutableListAt(i & 1048575, obj), true);
        } else {
            listFieldSchemaLite.getClass();
            codedInputStreamReader.readStringListInternal(ListFieldSchemaLite.mutableListAt(i & 1048575, obj), false);
        }
    }

    public final void setFieldPresent(int i, Object obj) {
        int i2 = this.buffer[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        UnsafeUtil.putInt(obj, j, (1 << (i2 >>> 20)) | UnsafeUtil.getInt(j, obj));
    }

    public final void setOneofPresent(int i, int i2, Object obj) {
        UnsafeUtil.putInt(obj, this.buffer[i2 + 2] & 1048575, i);
    }

    public final int typeAndOffsetAt(int i) {
        return this.buffer[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.Schema
    public final void writeTo(Object obj, CodedOutputStreamWriter codedOutputStreamWriter) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        MessageSchema messageSchema = this;
        codedOutputStreamWriter.getClass();
        CodedOutputStream codedOutputStream = codedOutputStreamWriter.output;
        int[] iArr = messageSchema.buffer;
        int length = iArr.length;
        Unsafe unsafe = UNSAFE;
        int i6 = 1048575;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            int iTypeAndOffsetAt = messageSchema.typeAndOffsetAt(i8);
            int i10 = iArr[i8];
            int iType = type(iTypeAndOffsetAt);
            if (iType <= 17) {
                int i11 = iArr[i8 + 2];
                i = 1;
                int i12 = i11 & i6;
                if (i12 != i7) {
                    i9 = i12 == i6 ? 0 : unsafe.getInt(obj, i12);
                    i7 = i12;
                }
                i2 = iTypeAndOffsetAt;
                i3 = 1 << (i11 >>> 20);
            } else {
                i = 1;
                i2 = iTypeAndOffsetAt;
                i3 = 0;
            }
            long j = i2 & i6;
            switch (iType) {
                case 0:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        codedOutputStream.writeFixed64(i10, Double.doubleToRawLongBits(UnsafeUtil.MEMORY_ACCESSOR.getDouble(j, obj)));
                    }
                    break;
                case 1:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        codedOutputStream.writeFixed32(i10, Float.floatToRawIntBits(UnsafeUtil.MEMORY_ACCESSOR.getFloat(j, obj)));
                    }
                    messageSchema = this;
                    break;
                case 2:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        codedOutputStream.writeUInt64(i10, unsafe.getLong(obj, j));
                    }
                    messageSchema = this;
                    break;
                case 3:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        codedOutputStream.writeUInt64(i10, unsafe.getLong(obj, j));
                    }
                    messageSchema = this;
                    break;
                case 4:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        codedOutputStream.writeInt32(i10, unsafe.getInt(obj, j));
                    }
                    messageSchema = this;
                    break;
                case 5:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        codedOutputStream.writeFixed64(i10, unsafe.getLong(obj, j));
                    }
                    messageSchema = this;
                    break;
                case 6:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        codedOutputStream.writeFixed32(i10, unsafe.getInt(obj, j));
                    }
                    messageSchema = this;
                    break;
                case 7:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        codedOutputStream.writeBool(i10, UnsafeUtil.MEMORY_ACCESSOR.getBoolean(j, obj));
                    }
                    messageSchema = this;
                    break;
                case 8:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            codedOutputStream.writeString(i10, (String) object);
                        } else {
                            codedOutputStream.writeBytes(i10, (ByteString) object);
                        }
                    }
                    messageSchema = this;
                    break;
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        codedOutputStream.writeMessage(i10, (MessageLite) unsafe.getObject(obj, j), messageSchema.getMessageFieldSchema(i8));
                    }
                    break;
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        codedOutputStream.writeBytes(i10, (ByteString) unsafe.getObject(obj, j));
                    }
                    messageSchema = this;
                    break;
                case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        codedOutputStream.writeUInt32(i10, unsafe.getInt(obj, j));
                    }
                    messageSchema = this;
                    break;
                case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        codedOutputStream.writeInt32(i10, unsafe.getInt(obj, j));
                    }
                    messageSchema = this;
                    break;
                case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        codedOutputStream.writeFixed32(i10, unsafe.getInt(obj, j));
                    }
                    messageSchema = this;
                    break;
                case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        codedOutputStream.writeFixed64(i10, unsafe.getLong(obj, j));
                    }
                    messageSchema = this;
                    break;
                case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        int i13 = unsafe.getInt(obj, j);
                        codedOutputStream.writeUInt32(i10, (i13 >> 31) ^ (i13 << 1));
                    }
                    messageSchema = this;
                    break;
                case 16:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        long j2 = unsafe.getLong(obj, j);
                        codedOutputStream.writeUInt64(i10, (j2 >> 63) ^ (j2 << 1));
                    }
                    messageSchema = this;
                    break;
                case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                    if (messageSchema.isFieldPresent(obj, i8, i7, i9, i3)) {
                        codedOutputStreamWriter.writeGroup(i10, unsafe.getObject(obj, j), messageSchema.getMessageFieldSchema(i8));
                    }
                    break;
                case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                    i4 = i7;
                    SchemaUtil.writeDoubleList(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, false);
                    i7 = i4;
                    break;
                case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                    i4 = i7;
                    SchemaUtil.writeFloatList(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, false);
                    i7 = i4;
                    break;
                case 20:
                    i4 = i7;
                    SchemaUtil.writeInt64List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, false);
                    i7 = i4;
                    break;
                case 21:
                    i4 = i7;
                    SchemaUtil.writeUInt64List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, false);
                    i7 = i4;
                    break;
                case 22:
                    i4 = i7;
                    SchemaUtil.writeInt32List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, false);
                    i7 = i4;
                    break;
                case 23:
                    i4 = i7;
                    SchemaUtil.writeFixed64List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, false);
                    i7 = i4;
                    break;
                case 24:
                    i4 = i7;
                    SchemaUtil.writeFixed32List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, false);
                    i7 = i4;
                    break;
                case 25:
                    i4 = i7;
                    SchemaUtil.writeBoolList(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, false);
                    i7 = i4;
                    break;
                case 26:
                    i5 = i7;
                    int i14 = iArr[i8];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = SchemaUtil.GENERATED_MESSAGE_CLASS;
                    if (list != null && !list.isEmpty()) {
                        for (int i15 = 0; i15 < list.size(); i15++) {
                            codedOutputStream.writeString(i14, (String) list.get(i15));
                        }
                    }
                    i7 = i5;
                    break;
                case 27:
                    i5 = i7;
                    int i16 = iArr[i8];
                    List list2 = (List) unsafe.getObject(obj, j);
                    Schema messageFieldSchema = messageSchema.getMessageFieldSchema(i8);
                    Class cls2 = SchemaUtil.GENERATED_MESSAGE_CLASS;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            codedOutputStream.writeMessage(i16, (MessageLite) list2.get(i17), messageFieldSchema);
                        }
                    }
                    i7 = i5;
                    break;
                case 28:
                    i5 = i7;
                    int i18 = iArr[i8];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = SchemaUtil.GENERATED_MESSAGE_CLASS;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            codedOutputStream.writeBytes(i18, (ByteString) list3.get(i19));
                        }
                    }
                    i7 = i5;
                    break;
                case 29:
                    i4 = i7;
                    z = false;
                    SchemaUtil.writeUInt32List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, false);
                    i7 = i4;
                    break;
                case 30:
                    i4 = i7;
                    z = false;
                    SchemaUtil.writeEnumList(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, false);
                    i7 = i4;
                    break;
                case 31:
                    i4 = i7;
                    z = false;
                    SchemaUtil.writeSFixed32List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, false);
                    i7 = i4;
                    break;
                case LineageHardwareManager.FEATURE_KEY_DISABLE /* 32 */:
                    i4 = i7;
                    z = false;
                    SchemaUtil.writeSFixed64List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, false);
                    i7 = i4;
                    break;
                case 33:
                    i4 = i7;
                    z = false;
                    SchemaUtil.writeSInt32List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, false);
                    i7 = i4;
                    break;
                case 34:
                    i4 = i7;
                    z = false;
                    SchemaUtil.writeSInt64List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, false);
                    i7 = i4;
                    break;
                case 35:
                    i5 = i7;
                    SchemaUtil.writeDoubleList(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, i);
                    i7 = i5;
                    break;
                case 36:
                    i5 = i7;
                    SchemaUtil.writeFloatList(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, i);
                    i7 = i5;
                    break;
                case 37:
                    i5 = i7;
                    SchemaUtil.writeInt64List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, i);
                    i7 = i5;
                    break;
                case 38:
                    i5 = i7;
                    SchemaUtil.writeUInt64List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, i);
                    i7 = i5;
                    break;
                case 39:
                    i5 = i7;
                    SchemaUtil.writeInt32List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, i);
                    i7 = i5;
                    break;
                case 40:
                    i5 = i7;
                    SchemaUtil.writeFixed64List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, i);
                    i7 = i5;
                    break;
                case 41:
                    i5 = i7;
                    SchemaUtil.writeFixed32List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, i);
                    i7 = i5;
                    break;
                case 42:
                    i5 = i7;
                    SchemaUtil.writeBoolList(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, i);
                    i7 = i5;
                    break;
                case 43:
                    i5 = i7;
                    SchemaUtil.writeUInt32List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, i);
                    i7 = i5;
                    break;
                case 44:
                    i5 = i7;
                    SchemaUtil.writeEnumList(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, i);
                    i7 = i5;
                    break;
                case 45:
                    i5 = i7;
                    SchemaUtil.writeSFixed32List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, i);
                    i7 = i5;
                    break;
                case 46:
                    i5 = i7;
                    SchemaUtil.writeSFixed64List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, i);
                    i7 = i5;
                    break;
                case 47:
                    i5 = i7;
                    SchemaUtil.writeSInt32List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, i);
                    i7 = i5;
                    break;
                case 48:
                    i5 = i7;
                    SchemaUtil.writeSInt64List(iArr[i8], (List) unsafe.getObject(obj, j), codedOutputStreamWriter, true);
                    i7 = i5;
                    break;
                case 49:
                    i5 = i7;
                    int i20 = iArr[i8];
                    List list4 = (List) unsafe.getObject(obj, j);
                    Schema messageFieldSchema2 = messageSchema.getMessageFieldSchema(i8);
                    Class cls4 = SchemaUtil.GENERATED_MESSAGE_CLASS;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            codedOutputStreamWriter.writeGroup(i20, list4.get(i21), messageFieldSchema2);
                        }
                    }
                    i7 = i5;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    MapFieldSchemaLite mapFieldSchemaLite = messageSchema.mapFieldSchema;
                    if (object2 != null) {
                        int i22 = 2;
                        Object obj2 = messageSchema.objects[(i8 / 3) * 2];
                        mapFieldSchemaLite.getClass();
                        MapEntryLite.Metadata metadata = ((MapEntryLite) obj2).metadata;
                        for (Map.Entry entry : ((MapFieldLite) object2).entrySet()) {
                            codedOutputStream.writeTag(i10, i22);
                            codedOutputStream.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            FieldSet.writeElement(codedOutputStream, metadata.keyType, i, key);
                            FieldSet.writeElement(codedOutputStream, metadata.valueType, 2, value);
                            i22 = 2;
                            i7 = i7;
                            i = 1;
                        }
                    }
                    i5 = i7;
                    i7 = i5;
                    break;
                case 51:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        codedOutputStream.writeFixed64(i10, Double.doubleToRawLongBits(((Double) UnsafeUtil.getObject(j, obj)).doubleValue()));
                    }
                    break;
                case 52:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        codedOutputStream.writeFixed32(i10, Float.floatToRawIntBits(((Float) UnsafeUtil.getObject(j, obj)).floatValue()));
                    }
                    break;
                case 53:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        codedOutputStream.writeUInt64(i10, oneofLongAt(j, obj));
                    }
                    break;
                case 54:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        codedOutputStream.writeUInt64(i10, oneofLongAt(j, obj));
                    }
                    break;
                case 55:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        codedOutputStream.writeInt32(i10, oneofIntAt(j, obj));
                    }
                    break;
                case 56:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        codedOutputStream.writeFixed64(i10, oneofLongAt(j, obj));
                    }
                    break;
                case 57:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        codedOutputStream.writeFixed32(i10, oneofIntAt(j, obj));
                    }
                    break;
                case 58:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        codedOutputStream.writeBool(i10, ((Boolean) UnsafeUtil.getObject(j, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            codedOutputStream.writeString(i10, (String) object3);
                        } else {
                            codedOutputStream.writeBytes(i10, (ByteString) object3);
                        }
                    }
                    break;
                case 60:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        codedOutputStream.writeMessage(i10, (MessageLite) unsafe.getObject(obj, j), messageSchema.getMessageFieldSchema(i8));
                    }
                    break;
                case 61:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        codedOutputStream.writeBytes(i10, (ByteString) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        codedOutputStream.writeUInt32(i10, oneofIntAt(j, obj));
                    }
                    break;
                case 63:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        codedOutputStream.writeInt32(i10, oneofIntAt(j, obj));
                    }
                    break;
                case LineageHardwareManager.FEATURE_KEY_SWAP /* 64 */:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        codedOutputStream.writeFixed32(i10, oneofIntAt(j, obj));
                    }
                    break;
                case 65:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        codedOutputStream.writeFixed64(i10, oneofLongAt(j, obj));
                    }
                    break;
                case 66:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        int iOneofIntAt = oneofIntAt(j, obj);
                        codedOutputStream.writeUInt32(i10, (iOneofIntAt >> 31) ^ (iOneofIntAt << 1));
                    }
                    break;
                case 67:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        long jOneofLongAt = oneofLongAt(j, obj);
                        codedOutputStream.writeUInt64(i10, (jOneofLongAt << i) ^ (jOneofLongAt >> 63));
                    }
                    break;
                case 68:
                    if (messageSchema.isOneofPresent(i10, i8, obj)) {
                        codedOutputStreamWriter.writeGroup(i10, unsafe.getObject(obj, j), messageSchema.getMessageFieldSchema(i8));
                    }
                    break;
            }
            i8 += 3;
            i6 = 1048575;
        }
        messageSchema.unknownFieldSchema.getClass();
        ((GeneratedMessageLite) obj).unknownFields.writeTo(codedOutputStreamWriter);
    }

    public final boolean isFieldPresent(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return isFieldPresent(i, obj);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0707 A[Catch: all -> 0x0505, TryCatch #4 {all -> 0x0505, blocks: (B:142:0x0702, B:144:0x0707, B:145:0x070c, B:113:0x04f9, B:118:0x050f, B:119:0x052e, B:120:0x054c, B:121:0x056b, B:122:0x058d, B:123:0x05ac, B:124:0x05c5, B:125:0x05ef, B:126:0x0600, B:127:0x0621, B:128:0x0640, B:129:0x065e, B:130:0x067d, B:131:0x069c, B:132:0x06bb, B:133:0x06db, B:137:0x06fa), top: B:165:0x0702 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x072e A[LOOP:3: B:153:0x072c->B:154:0x072e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0713 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mergeFrom(java.lang.Object r21, androidx.datastore.preferences.protobuf.CodedInputStreamReader r22, androidx.datastore.preferences.protobuf.ExtensionRegistryLite r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2020
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.mergeFrom(java.lang.Object, androidx.datastore.preferences.protobuf.CodedInputStreamReader, androidx.datastore.preferences.protobuf.ExtensionRegistryLite):void");
    }
}
