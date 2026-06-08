package androidx.compose.foundation.internal;

import android.os.Parcel;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EncodeHelper {
    public Parcel parcel;

    public final void encode(byte b) {
        this.parcel.writeByte(b);
    }

    /* JADX INFO: renamed from: encode--R2X_6o, reason: not valid java name */
    public final void m95encodeR2X_6o(long j) {
        long jM767getTypeUIouoOA = TextUnit.m767getTypeUIouoOA(j);
        byte b = 0;
        if (!TextUnitType.m773equalsimpl0(jM767getTypeUIouoOA, 0L)) {
            if (TextUnitType.m773equalsimpl0(jM767getTypeUIouoOA, 4294967296L)) {
                b = 1;
            } else if (TextUnitType.m773equalsimpl0(jM767getTypeUIouoOA, 8589934592L)) {
                b = 2;
            }
        }
        encode(b);
        if (TextUnitType.m773equalsimpl0(TextUnit.m767getTypeUIouoOA(j), 0L)) {
            return;
        }
        encode(TextUnit.m768getValueimpl(j));
    }

    public final void encode(float f) {
        this.parcel.writeFloat(f);
    }
}
