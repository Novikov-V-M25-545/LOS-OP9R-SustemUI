package com.android.systemui.brightness.ui.compose;

import android.content.Context;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class BrightnessSliderKt$BrightnessSliderContainer$4$2$1 extends FunctionReferenceImpl implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return ((BrightnessSliderViewModel) this.receiver).loadImage(((Number) obj).intValue(), (Context) obj2, (Continuation) obj3);
    }
}
