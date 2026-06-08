package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl;
import com.android.systemui.statusbar.pipeline.shared.ui.composable.StackedMobileIconKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackedMobileIconBinder$bind$2$1$1$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ StackedMobileIconViewModelImpl f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        StackedMobileIconViewModelImpl stackedMobileIconViewModelImpl = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder.bind.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StackedMobileIconBinder.kt:81)");
            }
            StackedMobileIconKt.StackedMobileIcon(stackedMobileIconViewModelImpl, null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
