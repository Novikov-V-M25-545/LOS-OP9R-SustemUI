package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CaptureTargetSelectorKt$$ExternalSyntheticLambda6 implements Function0 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function1 function1 = this.f$0;
        int i = this.f$1;
        this.f$2.setValue(Boolean.FALSE);
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }
}
