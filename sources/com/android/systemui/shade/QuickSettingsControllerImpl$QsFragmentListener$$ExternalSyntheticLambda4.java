package com.android.systemui.shade;

import android.graphics.Rect;
import com.android.systemui.shade.QuickSettingsControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ QuickSettingsControllerImpl.QsFragmentListener f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.this$0.mQs.getHeaderBoundsOnScreen((Rect) obj);
        return Unit.INSTANCE;
    }
}
