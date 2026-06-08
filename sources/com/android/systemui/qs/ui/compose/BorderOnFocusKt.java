package com.android.systemui.qs.ui.compose;

import androidx.compose.foundation.shape.CornerSize;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BorderOnFocusKt {
    /* JADX INFO: renamed from: borderOnFocus-POIbLQ4$default, reason: not valid java name */
    public static Modifier m2536borderOnFocusPOIbLQ4$default(Modifier modifier, long j, CornerSize cornerSize) {
        float fM739constructorimpl = Dp.m739constructorimpl(3);
        float fM739constructorimpl2 = Dp.m739constructorimpl(2);
        BorderOnFocusElement borderOnFocusElement = new BorderOnFocusElement();
        borderOnFocusElement.color = j;
        borderOnFocusElement.cornerSize = cornerSize;
        borderOnFocusElement.strokeWidth = fM739constructorimpl;
        borderOnFocusElement.padding = fM739constructorimpl2;
        VarHandle.storeStoreFence();
        return modifier.then(borderOnFocusElement);
    }
}
