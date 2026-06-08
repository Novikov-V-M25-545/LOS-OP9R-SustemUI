package com.android.systemui.brightness.ui.compose;

import android.view.View;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda21 implements Function0 {
    public /* synthetic */ View f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ CoroutineScope f$2;
    public /* synthetic */ Function1 f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        View view = this.f$0;
        int i = this.f$1;
        CoroutineScope coroutineScope = this.f$2;
        Function1 function1 = this.f$3;
        view.performHapticFeedback(i);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new BrightnessSliderKt$drawAutoBrightnessButton$2$1$1(null, function1), 7);
        return Unit.INSTANCE;
    }
}
