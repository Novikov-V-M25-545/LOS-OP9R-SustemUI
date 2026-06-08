package com.android.systemui.util.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.MessageNano;
import java.io.IOException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ComponentNameProto extends MessageNano {
    public String className;
    public String packageName;

    public ComponentNameProto() {
        clear();
    }

    public ComponentNameProto clear() {
        this.packageName = "";
        this.className = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int iComputeStringSize = !this.packageName.equals("") ? CodedOutputByteBufferNano.computeStringSize(1, this.packageName) : 0;
        return !this.className.equals("") ? CodedOutputByteBufferNano.computeStringSize(2, this.className) + iComputeStringSize : iComputeStringSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.packageName.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.packageName);
        }
        if (this.className.equals("")) {
            return;
        }
        codedOutputByteBufferNano.writeString(2, this.className);
    }

    @Override // com.google.protobuf.nano.MessageNano
    public ComponentNameProto mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.packageName = codedInputByteBufferNano.readString();
            } else if (tag == 18) {
                this.className = codedInputByteBufferNano.readString();
            } else if (!codedInputByteBufferNano.skipField(tag)) {
                break;
            }
        }
        return this;
    }
}
