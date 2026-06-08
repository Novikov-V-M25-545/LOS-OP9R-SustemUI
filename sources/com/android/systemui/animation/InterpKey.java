package com.android.systemui.animation;

import android.graphics.fonts.Font;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InterpKey {
    public Font end;
    public int frame;
    public Font start;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterpKey)) {
            return false;
        }
        InterpKey interpKey = (InterpKey) obj;
        return Intrinsics.areEqual(this.start, interpKey.start) && Intrinsics.areEqual(this.end, interpKey.end) && this.frame == interpKey.frame;
    }

    public final int hashCode() {
        Font font = this.start;
        int iHashCode = (font == null ? 0 : font.hashCode()) * 31;
        Font font2 = this.end;
        return Integer.hashCode(this.frame) + ((iHashCode + (font2 != null ? font2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        Font font = this.start;
        Font font2 = this.end;
        int i = this.frame;
        StringBuilder sb = new StringBuilder("InterpKey(start=");
        sb.append(font);
        sb.append(", end=");
        sb.append(font2);
        sb.append(", frame=");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, i, ")");
    }
}
