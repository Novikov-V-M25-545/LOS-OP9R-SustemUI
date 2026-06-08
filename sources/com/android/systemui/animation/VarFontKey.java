package com.android.systemui.animation;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class VarFontKey {
    public int index;
    public List sortedAxes;
    public int sourceId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VarFontKey)) {
            return false;
        }
        VarFontKey varFontKey = (VarFontKey) obj;
        return this.sourceId == varFontKey.sourceId && this.index == varFontKey.index && Intrinsics.areEqual(this.sortedAxes, varFontKey.sortedAxes);
    }

    public final int hashCode() {
        return this.sortedAxes.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.index, Integer.hashCode(this.sourceId) * 31, 31);
    }

    public final String toString() {
        int i = this.sourceId;
        int i2 = this.index;
        List list = this.sortedAxes;
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "VarFontKey(sourceId=", ", index=", ", sortedAxes=");
        sbM.append(list);
        sbM.append(")");
        return sbM.toString();
    }
}
