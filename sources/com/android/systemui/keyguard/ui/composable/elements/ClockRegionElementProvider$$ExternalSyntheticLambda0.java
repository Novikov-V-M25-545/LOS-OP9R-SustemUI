package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.ui.composable.elements.ClockRegionElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClockRegionElementProvider$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ClockRegionElementProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ClockRegionElementProvider clockRegionElementProvider = this.f$0;
        ClockRegionElementProvider.SmallClockRegionElement smallClockRegionElement = new ClockRegionElementProvider.SmallClockRegionElement();
        smallClockRegionElement.this$0 = clockRegionElementProvider;
        LockscreenElementKeys.Region.Clock clock = LockscreenElementKeys.Region.Clock.INSTANCE;
        smallClockRegionElement.key = clock.getSmall();
        smallClockRegionElement.context = clockRegionElementProvider.context;
        VarHandle.storeStoreFence();
        ClockRegionElementProvider.LargeClockRegionElement largeClockRegionElement = new ClockRegionElementProvider.LargeClockRegionElement();
        largeClockRegionElement.this$0 = clockRegionElementProvider;
        largeClockRegionElement.key = clock.getLarge();
        largeClockRegionElement.context = clockRegionElementProvider.context;
        VarHandle.storeStoreFence();
        return Arrays.asList(smallClockRegionElement, largeClockRegionElement);
    }
}
