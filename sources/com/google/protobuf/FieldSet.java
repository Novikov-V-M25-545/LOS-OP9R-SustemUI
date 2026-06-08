package com.google.protobuf;

import com.android.app.viewcapture.data.ViewNode;
import com.google.protobuf.Internal;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FieldSet {
    public static final /* synthetic */ int $r8$clinit = 0;
    public SmallSortedMap$1 fields;
    public boolean isImmutable;

    static {
        SmallSortedMap$1 smallSortedMap$1NewFieldMap = SmallSortedMap$1.newFieldMap(0);
        FieldSet fieldSet = new FieldSet();
        fieldSet.fields = smallSortedMap$1NewFieldMap;
        fieldSet.makeImmutable();
        fieldSet.makeImmutable();
        VarHandle.storeStoreFence();
    }

    public static void writeElement(CodedOutputStream codedOutputStream, WireFormat$FieldType wireFormat$FieldType, int i, Object obj) {
        if (wireFormat$FieldType == WireFormat$FieldType.GROUP) {
            codedOutputStream.writeTag(i, 3);
            ((GeneratedMessageLite) ((MessageLite) obj)).writeTo(codedOutputStream);
            codedOutputStream.writeTag(i, 4);
        }
        codedOutputStream.writeTag(i, wireFormat$FieldType.getWireType());
        switch (wireFormat$FieldType.ordinal()) {
            case 0:
                codedOutputStream.writeFixed64NoTag(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                codedOutputStream.writeFixed32NoTag(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                codedOutputStream.writeUInt64NoTag(((Long) obj).longValue());
                break;
            case 3:
                codedOutputStream.writeUInt64NoTag(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.writeInt32NoTag(((Integer) obj).intValue());
                break;
            case 5:
                codedOutputStream.writeFixed64NoTag(((Long) obj).longValue());
                break;
            case 6:
                codedOutputStream.writeFixed32NoTag(((Integer) obj).intValue());
                break;
            case 7:
                codedOutputStream.write(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.writeStringNoTag((String) obj);
                } else {
                    codedOutputStream.writeBytesNoTag((ByteString) obj);
                }
                break;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                ((GeneratedMessageLite) ((MessageLite) obj)).writeTo(codedOutputStream);
                break;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                codedOutputStream.writeMessageNoTag((MessageLite) obj);
                break;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                if (!(obj instanceof ByteString)) {
                    byte[] bArr = (byte[]) obj;
                    codedOutputStream.writeByteArrayNoTag(bArr.length, bArr);
                } else {
                    codedOutputStream.writeBytesNoTag((ByteString) obj);
                }
                break;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                codedOutputStream.writeUInt32NoTag(((Integer) obj).intValue());
                break;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                if (!(obj instanceof Internal.EnumLite)) {
                    codedOutputStream.writeInt32NoTag(((Integer) obj).intValue());
                } else {
                    codedOutputStream.writeInt32NoTag(((Internal.EnumLite) obj).getNumber());
                }
                break;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                codedOutputStream.writeFixed32NoTag(((Integer) obj).intValue());
                break;
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                codedOutputStream.writeFixed64NoTag(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                codedOutputStream.writeUInt32NoTag((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                long jLongValue = ((Long) obj).longValue();
                codedOutputStream.writeUInt64NoTag((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final Object clone() {
        FieldSet fieldSet = new FieldSet();
        fieldSet.fields = SmallSortedMap$1.newFieldMap(16);
        SmallSortedMap$1 smallSortedMap$1 = this.fields;
        if (smallSortedMap$1.entryList.size() > 0) {
            Map.Entry arrayEntryAt = smallSortedMap$1.getArrayEntryAt(0);
            if (arrayEntryAt.getKey() != null) {
                throw new ClassCastException();
            }
            arrayEntryAt.getValue();
            throw null;
        }
        Iterator it = smallSortedMap$1.getOverflowEntries().iterator();
        if (!it.hasNext()) {
            return fieldSet;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            throw new ClassCastException();
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FieldSet) {
            return this.fields.equals(((FieldSet) obj).fields);
        }
        return false;
    }

    public final int hashCode() {
        return this.fields.hashCode();
    }

    public final void makeImmutable() {
        SmallSortedMap$1 smallSortedMap$1 = this.fields;
        if (this.isImmutable) {
            return;
        }
        for (int i = 0; i < smallSortedMap$1.entryList.size(); i++) {
            Map.Entry arrayEntryAt = smallSortedMap$1.getArrayEntryAt(i);
            if (arrayEntryAt.getValue() instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) arrayEntryAt.getValue();
                generatedMessageLite.getClass();
                Protobuf protobuf = Protobuf.INSTANCE;
                protobuf.getClass();
                protobuf.schemaFor(generatedMessageLite.getClass()).makeImmutable(generatedMessageLite);
                generatedMessageLite.markImmutable();
            }
        }
        if (!smallSortedMap$1.isImmutable) {
            if (smallSortedMap$1.entryList.size() > 0) {
                smallSortedMap$1.getArrayEntryAt(0).getKey().getClass();
                throw new ClassCastException();
            }
            Iterator it = smallSortedMap$1.getOverflowEntries().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!smallSortedMap$1.isImmutable) {
            smallSortedMap$1.overflowEntries = smallSortedMap$1.overflowEntries.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(smallSortedMap$1.overflowEntries);
            smallSortedMap$1.overflowEntriesDescending = smallSortedMap$1.overflowEntriesDescending.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(smallSortedMap$1.overflowEntriesDescending);
            smallSortedMap$1.isImmutable = true;
        }
        this.isImmutable = true;
    }
}
