package com.android.systemui.customization.clocks;

import com.android.systemui.customization.clocks.DefaultClockFaceLayout;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DefaultClockFaceLayout$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ DefaultClockFaceLayout f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DefaultClockFaceLayout defaultClockFaceLayout = this.f$0;
        if (defaultClockFaceLayout.view.getId() == ClockViewIds.INSTANCE.getLOCKSCREEN_CLOCK_VIEW_LARGE()) {
            DefaultClockFaceLayout.LargeClockElement largeClockElement = new DefaultClockFaceLayout.LargeClockElement();
            largeClockElement.this$0 = defaultClockFaceLayout;
            largeClockElement.key = LockscreenElementKeys.Clock.INSTANCE.getLarge();
            largeClockElement.context = defaultClockFaceLayout.view.getContext();
            VarHandle.storeStoreFence();
            return Collections.singletonList(largeClockElement);
        }
        DefaultClockFaceLayout.SmallClockElement smallClockElement = new DefaultClockFaceLayout.SmallClockElement();
        smallClockElement.this$0 = defaultClockFaceLayout;
        smallClockElement.key = LockscreenElementKeys.Clock.INSTANCE.getSmall();
        smallClockElement.context = defaultClockFaceLayout.view.getContext();
        VarHandle.storeStoreFence();
        return Collections.singletonList(smallClockElement);
    }
}
