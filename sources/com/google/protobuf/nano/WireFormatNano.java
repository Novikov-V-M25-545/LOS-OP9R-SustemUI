package com.google.protobuf.nano;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WireFormatNano {
    public static final int getRepeatedFieldArrayLength(CodedInputByteBufferNano codedInputByteBufferNano) throws InvalidProtocolBufferNanoException {
        int i = codedInputByteBufferNano.bufferPos;
        int i2 = codedInputByteBufferNano.bufferStart;
        int i3 = i - i2;
        codedInputByteBufferNano.skipField(10);
        int i4 = 1;
        while (codedInputByteBufferNano.readTag() == 10) {
            codedInputByteBufferNano.skipField(10);
            i4++;
        }
        if (i3 > codedInputByteBufferNano.bufferPos - i2) {
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i3, "Position ", " is beyond current ");
            sbM.append(codedInputByteBufferNano.bufferPos - i2);
            throw new IllegalArgumentException(sbM.toString());
        }
        if (i3 < 0) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i3, "Bad position "));
        }
        codedInputByteBufferNano.bufferPos = i2 + i3;
        return i4;
    }
}
