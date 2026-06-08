package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.Internal;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import com.android.app.viewcapture.data.ViewNode;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CodedInputStreamReader {
    public int endGroupTag;
    public CodedInputStream input;
    public int nextTag;
    public int tag;

    public static CodedInputStreamReader forCodedInput(CodedInputStream codedInputStream) {
        CodedInputStreamReader codedInputStreamReader = codedInputStream.wrapper;
        if (codedInputStreamReader != null) {
            return codedInputStreamReader;
        }
        CodedInputStreamReader codedInputStreamReader2 = new CodedInputStreamReader();
        codedInputStreamReader2.nextTag = 0;
        Charset charset = Internal.UTF_8;
        codedInputStreamReader2.input = codedInputStream;
        codedInputStream.wrapper = codedInputStreamReader2;
        VarHandle.storeStoreFence();
        return codedInputStreamReader2;
    }

    public final int getFieldNumber() {
        int i = this.nextTag;
        if (i != 0) {
            this.tag = i;
            this.nextTag = 0;
        } else {
            this.tag = this.input.readTag();
        }
        int i2 = this.tag;
        if (i2 == 0 || i2 == this.endGroupTag) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    public final void mergeGroupFieldInternal(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) {
        int i = this.endGroupTag;
        this.endGroupTag = ((this.tag >>> 3) << 3) | 4;
        try {
            schema.mergeFrom(obj, this, extensionRegistryLite);
            if (this.tag == this.endGroupTag) {
            } else {
                throw new InvalidProtocolBufferException("Failed to parse the message.");
            }
        } finally {
            this.endGroupTag = i;
        }
    }

    public final void mergeMessageFieldInternal(Object obj, Schema schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStream = this.input;
        int uInt32 = codedInputStream.readUInt32();
        if (codedInputStream.recursionDepth >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iPushLimit = codedInputStream.pushLimit(uInt32);
        codedInputStream.recursionDepth++;
        schema.mergeFrom(obj, this, extensionRegistryLite);
        codedInputStream.checkLastTagWas(0);
        codedInputStream.recursionDepth--;
        codedInputStream.popLimit(iPushLimit);
    }

    public final void readBoolList(Internal.ProtobufList protobufList) throws InvalidProtocolBufferException {
        int tag;
        CodedInputStream codedInputStream = this.input;
        int i = this.tag & 7;
        if (i == 0) {
            do {
                ((ProtobufArrayList) protobufList).add(Boolean.valueOf(codedInputStream.readBool()));
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag = codedInputStream.readTag();
                }
            } while (tag == this.tag);
            this.nextTag = tag;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
        do {
            ((ProtobufArrayList) protobufList).add(Boolean.valueOf(codedInputStream.readBool()));
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
        requirePosition(totalBytesRead);
    }

    public final ByteString readBytes() throws InvalidProtocolBufferException.InvalidWireTypeException {
        requireWireType(2);
        return this.input.readBytes();
    }

    public final void readBytesList(Internal.ProtobufList protobufList) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int tag;
        CodedInputStream codedInputStream = this.input;
        if ((this.tag & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            ((ProtobufArrayList) protobufList).add(readBytes());
            if (codedInputStream.isAtEnd()) {
                return;
            } else {
                tag = codedInputStream.readTag();
            }
        } while (tag == this.tag);
        this.nextTag = tag;
    }

    public final void readDoubleList(Internal.ProtobufList protobufList) throws InvalidProtocolBufferException {
        int tag;
        CodedInputStream codedInputStream = this.input;
        int i = this.tag & 7;
        if (i == 1) {
            do {
                ((ProtobufArrayList) protobufList).add(Double.valueOf(codedInputStream.readDouble()));
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag = codedInputStream.readTag();
                }
            } while (tag == this.tag);
            this.nextTag = tag;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int uInt32 = codedInputStream.readUInt32();
        if ((uInt32 & 7) != 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
        int totalBytesRead = codedInputStream.getTotalBytesRead() + uInt32;
        do {
            ((ProtobufArrayList) protobufList).add(Double.valueOf(codedInputStream.readDouble()));
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
    }

    public final void readEnumList(Internal.ProtobufList protobufList) throws InvalidProtocolBufferException {
        int tag;
        CodedInputStream codedInputStream = this.input;
        int i = this.tag & 7;
        if (i == 0) {
            do {
                ((ProtobufArrayList) protobufList).add(Integer.valueOf(codedInputStream.readEnum()));
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag = codedInputStream.readTag();
                }
            } while (tag == this.tag);
            this.nextTag = tag;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
        do {
            ((ProtobufArrayList) protobufList).add(Integer.valueOf(codedInputStream.readEnum()));
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
        requirePosition(totalBytesRead);
    }

    public final Object readField(WireFormat$FieldType wireFormat$FieldType, Class cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        CodedInputStream codedInputStream = this.input;
        switch (wireFormat$FieldType.ordinal()) {
            case 0:
                requireWireType(1);
                return Double.valueOf(codedInputStream.readDouble());
            case 1:
                requireWireType(5);
                return Float.valueOf(codedInputStream.readFloat());
            case 2:
                requireWireType(0);
                return Long.valueOf(codedInputStream.readInt64());
            case 3:
                requireWireType(0);
                return Long.valueOf(codedInputStream.readUInt64());
            case 4:
                requireWireType(0);
                return Integer.valueOf(codedInputStream.readInt32());
            case 5:
                requireWireType(1);
                return Long.valueOf(codedInputStream.readFixed64());
            case 6:
                requireWireType(5);
                return Integer.valueOf(codedInputStream.readFixed32());
            case 7:
                requireWireType(0);
                return Boolean.valueOf(codedInputStream.readBool());
            case 8:
                requireWireType(2);
                return codedInputStream.readStringRequireUtf8();
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                requireWireType(2);
                Schema schemaSchemaFor = Protobuf.INSTANCE.schemaFor(cls);
                GeneratedMessageLite generatedMessageLiteNewInstance = schemaSchemaFor.newInstance();
                mergeMessageFieldInternal(generatedMessageLiteNewInstance, schemaSchemaFor, extensionRegistryLite);
                schemaSchemaFor.makeImmutable(generatedMessageLiteNewInstance);
                return generatedMessageLiteNewInstance;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return readBytes();
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                requireWireType(0);
                return Integer.valueOf(codedInputStream.readUInt32());
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                requireWireType(0);
                return Integer.valueOf(codedInputStream.readEnum());
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                requireWireType(5);
                return Integer.valueOf(codedInputStream.readSFixed32());
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                requireWireType(1);
                return Long.valueOf(codedInputStream.readSFixed64());
            case 16:
                requireWireType(0);
                return Integer.valueOf(codedInputStream.readSInt32());
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                requireWireType(0);
                return Long.valueOf(codedInputStream.readSInt64());
        }
    }

    public final void readFixed32List(Internal.ProtobufList protobufList) throws InvalidProtocolBufferException {
        int tag;
        CodedInputStream codedInputStream = this.input;
        int i = this.tag & 7;
        if (i == 2) {
            int uInt32 = codedInputStream.readUInt32();
            if ((uInt32 & 3) != 0) {
                throw new InvalidProtocolBufferException("Failed to parse the message.");
            }
            int totalBytesRead = codedInputStream.getTotalBytesRead() + uInt32;
            do {
                ((ProtobufArrayList) protobufList).add(Integer.valueOf(codedInputStream.readFixed32()));
            } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
            return;
        }
        if (i != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            ((ProtobufArrayList) protobufList).add(Integer.valueOf(codedInputStream.readFixed32()));
            if (codedInputStream.isAtEnd()) {
                return;
            } else {
                tag = codedInputStream.readTag();
            }
        } while (tag == this.tag);
        this.nextTag = tag;
    }

    public final void readFixed64List(Internal.ProtobufList protobufList) throws InvalidProtocolBufferException {
        int tag;
        CodedInputStream codedInputStream = this.input;
        int i = this.tag & 7;
        if (i == 1) {
            do {
                ((ProtobufArrayList) protobufList).add(Long.valueOf(codedInputStream.readFixed64()));
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag = codedInputStream.readTag();
                }
            } while (tag == this.tag);
            this.nextTag = tag;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int uInt32 = codedInputStream.readUInt32();
        if ((uInt32 & 7) != 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
        int totalBytesRead = codedInputStream.getTotalBytesRead() + uInt32;
        do {
            ((ProtobufArrayList) protobufList).add(Long.valueOf(codedInputStream.readFixed64()));
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
    }

    public final void readFloatList(Internal.ProtobufList protobufList) throws InvalidProtocolBufferException {
        int tag;
        CodedInputStream codedInputStream = this.input;
        int i = this.tag & 7;
        if (i == 2) {
            int uInt32 = codedInputStream.readUInt32();
            if ((uInt32 & 3) != 0) {
                throw new InvalidProtocolBufferException("Failed to parse the message.");
            }
            int totalBytesRead = codedInputStream.getTotalBytesRead() + uInt32;
            do {
                ((ProtobufArrayList) protobufList).add(Float.valueOf(codedInputStream.readFloat()));
            } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
            return;
        }
        if (i != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            ((ProtobufArrayList) protobufList).add(Float.valueOf(codedInputStream.readFloat()));
            if (codedInputStream.isAtEnd()) {
                return;
            } else {
                tag = codedInputStream.readTag();
            }
        } while (tag == this.tag);
        this.nextTag = tag;
    }

    public final void readInt32List(Internal.ProtobufList protobufList) throws InvalidProtocolBufferException {
        int tag;
        CodedInputStream codedInputStream = this.input;
        int i = this.tag & 7;
        if (i == 0) {
            do {
                ((ProtobufArrayList) protobufList).add(Integer.valueOf(codedInputStream.readInt32()));
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag = codedInputStream.readTag();
                }
            } while (tag == this.tag);
            this.nextTag = tag;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
        do {
            ((ProtobufArrayList) protobufList).add(Integer.valueOf(codedInputStream.readInt32()));
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
        requirePosition(totalBytesRead);
    }

    public final void readInt64List(Internal.ProtobufList protobufList) throws InvalidProtocolBufferException {
        int tag;
        CodedInputStream codedInputStream = this.input;
        int i = this.tag & 7;
        if (i == 0) {
            do {
                ((ProtobufArrayList) protobufList).add(Long.valueOf(codedInputStream.readInt64()));
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag = codedInputStream.readTag();
                }
            } while (tag == this.tag);
            this.nextTag = tag;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
        do {
            ((ProtobufArrayList) protobufList).add(Long.valueOf(codedInputStream.readInt64()));
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
        requirePosition(totalBytesRead);
    }

    public final void readSFixed32List(Internal.ProtobufList protobufList) throws InvalidProtocolBufferException {
        int tag;
        CodedInputStream codedInputStream = this.input;
        int i = this.tag & 7;
        if (i == 2) {
            int uInt32 = codedInputStream.readUInt32();
            if ((uInt32 & 3) != 0) {
                throw new InvalidProtocolBufferException("Failed to parse the message.");
            }
            int totalBytesRead = codedInputStream.getTotalBytesRead() + uInt32;
            do {
                ((ProtobufArrayList) protobufList).add(Integer.valueOf(codedInputStream.readSFixed32()));
            } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
            return;
        }
        if (i != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            ((ProtobufArrayList) protobufList).add(Integer.valueOf(codedInputStream.readSFixed32()));
            if (codedInputStream.isAtEnd()) {
                return;
            } else {
                tag = codedInputStream.readTag();
            }
        } while (tag == this.tag);
        this.nextTag = tag;
    }

    public final void readSFixed64List(Internal.ProtobufList protobufList) throws InvalidProtocolBufferException {
        int tag;
        CodedInputStream codedInputStream = this.input;
        int i = this.tag & 7;
        if (i == 1) {
            do {
                ((ProtobufArrayList) protobufList).add(Long.valueOf(codedInputStream.readSFixed64()));
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag = codedInputStream.readTag();
                }
            } while (tag == this.tag);
            this.nextTag = tag;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int uInt32 = codedInputStream.readUInt32();
        if ((uInt32 & 7) != 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
        int totalBytesRead = codedInputStream.getTotalBytesRead() + uInt32;
        do {
            ((ProtobufArrayList) protobufList).add(Long.valueOf(codedInputStream.readSFixed64()));
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
    }

    public final void readSInt32List(Internal.ProtobufList protobufList) throws InvalidProtocolBufferException {
        int tag;
        CodedInputStream codedInputStream = this.input;
        int i = this.tag & 7;
        if (i == 0) {
            do {
                ((ProtobufArrayList) protobufList).add(Integer.valueOf(codedInputStream.readSInt32()));
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag = codedInputStream.readTag();
                }
            } while (tag == this.tag);
            this.nextTag = tag;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
        do {
            ((ProtobufArrayList) protobufList).add(Integer.valueOf(codedInputStream.readSInt32()));
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
        requirePosition(totalBytesRead);
    }

    public final void readSInt64List(Internal.ProtobufList protobufList) throws InvalidProtocolBufferException {
        int tag;
        CodedInputStream codedInputStream = this.input;
        int i = this.tag & 7;
        if (i == 0) {
            do {
                ((ProtobufArrayList) protobufList).add(Long.valueOf(codedInputStream.readSInt64()));
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag = codedInputStream.readTag();
                }
            } while (tag == this.tag);
            this.nextTag = tag;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
        do {
            ((ProtobufArrayList) protobufList).add(Long.valueOf(codedInputStream.readSInt64()));
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
        requirePosition(totalBytesRead);
    }

    public final void readStringListInternal(Internal.ProtobufList protobufList, boolean z) throws InvalidProtocolBufferException.InvalidWireTypeException {
        String string;
        int tag;
        CodedInputStream codedInputStream = this.input;
        if ((this.tag & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            if (z) {
                requireWireType(2);
                string = codedInputStream.readStringRequireUtf8();
            } else {
                requireWireType(2);
                string = codedInputStream.readString();
            }
            ((ProtobufArrayList) protobufList).add(string);
            if (codedInputStream.isAtEnd()) {
                return;
            } else {
                tag = codedInputStream.readTag();
            }
        } while (tag == this.tag);
        this.nextTag = tag;
    }

    public final void readUInt32List(Internal.ProtobufList protobufList) throws InvalidProtocolBufferException {
        int tag;
        CodedInputStream codedInputStream = this.input;
        int i = this.tag & 7;
        if (i == 0) {
            do {
                ((ProtobufArrayList) protobufList).add(Integer.valueOf(codedInputStream.readUInt32()));
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag = codedInputStream.readTag();
                }
            } while (tag == this.tag);
            this.nextTag = tag;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
        do {
            ((ProtobufArrayList) protobufList).add(Integer.valueOf(codedInputStream.readUInt32()));
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
        requirePosition(totalBytesRead);
    }

    public final void readUInt64List(Internal.ProtobufList protobufList) throws InvalidProtocolBufferException {
        int tag;
        CodedInputStream codedInputStream = this.input;
        int i = this.tag & 7;
        if (i == 0) {
            do {
                ((ProtobufArrayList) protobufList).add(Long.valueOf(codedInputStream.readUInt64()));
                if (codedInputStream.isAtEnd()) {
                    return;
                } else {
                    tag = codedInputStream.readTag();
                }
            } while (tag == this.tag);
            this.nextTag = tag;
            return;
        }
        if (i != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int totalBytesRead = codedInputStream.getTotalBytesRead() + codedInputStream.readUInt32();
        do {
            ((ProtobufArrayList) protobufList).add(Long.valueOf(codedInputStream.readUInt64()));
        } while (codedInputStream.getTotalBytesRead() < totalBytesRead);
        requirePosition(totalBytesRead);
    }

    public final void requirePosition(int i) throws InvalidProtocolBufferException {
        if (this.input.getTotalBytesRead() != i) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public final void requireWireType(int i) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((this.tag & 7) != i) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    public final boolean skipField() {
        int i;
        CodedInputStream codedInputStream = this.input;
        if (codedInputStream.isAtEnd() || (i = this.tag) == this.endGroupTag) {
            return false;
        }
        return codedInputStream.skipField(i);
    }
}
