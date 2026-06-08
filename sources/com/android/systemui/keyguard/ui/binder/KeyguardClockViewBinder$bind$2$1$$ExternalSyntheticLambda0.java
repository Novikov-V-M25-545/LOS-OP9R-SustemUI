package com.android.systemui.keyguard.ui.binder;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardClockViewBinder$bind$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ ConstraintLayout f$1;
    public /* synthetic */ KeyguardClockViewModel f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        ConstraintLayout constraintLayout = this.f$1;
        KeyguardClockViewModel keyguardClockViewModel = this.f$2;
        KeyguardClockViewBinder keyguardClockViewBinder = KeyguardClockViewBinder.INSTANCE;
        KeyguardClockViewBinder.cleanupClockViews((ClockController) ref$ObjectRef.element, constraintLayout, keyguardClockViewModel.burnInLayer);
        ref$ObjectRef.element = null;
        return Unit.INSTANCE;
    }
}
