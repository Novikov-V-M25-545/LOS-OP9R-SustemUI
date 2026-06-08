package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SelectionKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return Float.valueOf(((Number) ((State) obj).getValue()).floatValue());
            case 1:
                return Float.valueOf(((Number) ((State) obj).getValue()).floatValue());
            case 2:
                return Offset.m379boximpl(((Offset) ((State) obj).getValue()).packedValue);
            default:
                float fProgress = ((ResizingState) obj).progress();
                return Boolean.valueOf(fProgress == 0.0f || fProgress == 1.0f);
        }
    }
}
