package com.android.systemui.accessibility;

import android.util.Size;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowMagnificationFrameSpec {
    public int index;
    public Size size;

    public static final WindowMagnificationFrameSpec deserialize(String str) {
        int iIndexOf$default = StringsKt.indexOf$default(str, ',', 0, 6);
        if (iIndexOf$default < 0) {
            throw new NumberFormatException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Invalid WindowMagnificationFrameSpec: \"", str, "\""));
        }
        try {
            int i = Integer.parseInt(str.substring(0, iIndexOf$default));
            Size size = Size.parseSize(str.substring(iIndexOf$default + 1));
            WindowMagnificationFrameSpec windowMagnificationFrameSpec = new WindowMagnificationFrameSpec();
            windowMagnificationFrameSpec.index = i;
            windowMagnificationFrameSpec.size = size;
            VarHandle.storeStoreFence();
            return windowMagnificationFrameSpec;
        } catch (NumberFormatException unused) {
            throw new NumberFormatException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Invalid WindowMagnificationFrameSpec: \"", str, "\""));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowMagnificationFrameSpec)) {
            return false;
        }
        WindowMagnificationFrameSpec windowMagnificationFrameSpec = (WindowMagnificationFrameSpec) obj;
        return this.index == windowMagnificationFrameSpec.index && Intrinsics.areEqual(this.size, windowMagnificationFrameSpec.size);
    }

    public final int hashCode() {
        return this.size.hashCode() + (Integer.hashCode(this.index) * 31);
    }

    public final String toString() {
        return "WindowMagnificationFrameSpec(index=" + this.index + ", size=" + this.size + ")";
    }
}
