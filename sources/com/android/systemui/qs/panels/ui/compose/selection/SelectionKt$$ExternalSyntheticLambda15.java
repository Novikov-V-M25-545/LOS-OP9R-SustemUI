package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.runtime.State;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SelectionKt$$ExternalSyntheticLambda15 implements Function1 {
    public /* synthetic */ State f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state = this.f$0;
        State state2 = this.f$1;
        float fMin = Math.min(Float.intBitsToFloat((int) (((Size) state.getValue()).packedValue >> 32)), Float.intBitsToFloat((int) (((Size) state.getValue()).packedValue & 4294967295L))) / 2.0f;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMin)) & 4294967295L) | (Float.floatToRawIntBits(fMin) << 32);
        AndroidPath androidPathPath = AndroidPath_androidKt.Path();
        SelectionKt$$ExternalSyntheticLambda19 selectionKt$$ExternalSyntheticLambda19 = new SelectionKt$$ExternalSyntheticLambda19();
        selectionKt$$ExternalSyntheticLambda19.f$0 = jFloatToRawIntBits;
        selectionKt$$ExternalSyntheticLambda19.f$1 = androidPathPath;
        selectionKt$$ExternalSyntheticLambda19.f$2 = state;
        selectionKt$$ExternalSyntheticLambda19.f$3 = state2;
        VarHandle.storeStoreFence();
        return ((CacheDrawScope) obj).onDrawWithContent(selectionKt$$ExternalSyntheticLambda19);
    }
}
