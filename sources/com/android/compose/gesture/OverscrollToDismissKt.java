package com.android.compose.gesture;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class OverscrollToDismissKt {
    public static final Modifier overscrollToDismiss(Modifier.Companion companion, boolean z, Function0 function0) {
        Orientation orientation = Orientation.Horizontal;
        OverscrollToDismissElement overscrollToDismissElement = new OverscrollToDismissElement();
        overscrollToDismissElement.orientation = orientation;
        overscrollToDismissElement.enabled = z;
        overscrollToDismissElement.onDismissed = function0;
        VarHandle.storeStoreFence();
        companion.getClass();
        return overscrollToDismissElement;
    }
}
