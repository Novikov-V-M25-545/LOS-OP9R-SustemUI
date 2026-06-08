package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.ui.composable.elements.IndicationAreaElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IndicationAreaElementProvider$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ IndicationAreaElementProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        IndicationAreaElementProvider indicationAreaElementProvider = this.f$0;
        IndicationAreaElementProvider.IndicationAreaElement indicationAreaElement = new IndicationAreaElementProvider.IndicationAreaElement();
        indicationAreaElement.this$0 = indicationAreaElementProvider;
        indicationAreaElement.key = LockscreenElementKeys.INSTANCE.getIndicationArea();
        indicationAreaElement.context = indicationAreaElementProvider.context;
        VarHandle.storeStoreFence();
        return Collections.singletonList(indicationAreaElement);
    }
}
