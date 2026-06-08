package androidx.compose.foundation.internal;

import android.os.Parcel;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DecodeHelper {
    public Parcel parcel;

    /* JADX INFO: renamed from: decodeColor-0d7_KjU, reason: not valid java name */
    public final long m93decodeColor0d7_KjU() {
        int i = Color.$r8$clinit;
        long j = this.parcel.readLong();
        long j2 = 63 & j;
        return j2 < 16 ? j : (j & (-64)) | (j2 + 1);
    }

    /* JADX INFO: renamed from: decodeTextUnit-XSAIIZE, reason: not valid java name */
    public final long m94decodeTextUnitXSAIIZE() {
        byte b = this.parcel.readByte();
        long j = b == 1 ? 4294967296L : b == 2 ? 8589934592L : 0L;
        return TextUnitType.m773equalsimpl0(j, 0L) ? TextUnit.Unspecified : TextUnitKt.pack(this.parcel.readFloat(), j);
    }
}
