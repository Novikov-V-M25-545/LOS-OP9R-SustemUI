package com.android.systemui.keyguard.ui.binder;

import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController;
import com.android.systemui.shared.clocks.ClockRegistry;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ ClockRegistry f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        ClockRegistry clockRegistry = this.f$1;
        ClockController clockController = (ClockController) ref$ObjectRef.element;
        if (clockController != null) {
            ClockFaceController.Companion companion = ClockFaceController.Companion;
            ClockFaceController smallClock = clockController.getSmallClock();
            KeyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda1 keyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda1 = new KeyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda1(0);
            keyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda1.f$0 = clockRegistry;
            VarHandle.storeStoreFence();
            companion.updateTheme(smallClock, keyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda1);
            ClockFaceController largeClock = clockController.getLargeClock();
            KeyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda1 keyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda12 = new KeyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda1(1);
            keyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda12.f$0 = clockRegistry;
            VarHandle.storeStoreFence();
            companion.updateTheme(largeClock, keyguardPreviewClockViewBinder$bind$3$1$$ExternalSyntheticLambda12);
        }
        ref$ObjectRef.element = null;
        return Unit.INSTANCE;
    }
}
