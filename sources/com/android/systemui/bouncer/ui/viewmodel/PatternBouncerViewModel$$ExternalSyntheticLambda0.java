package com.android.systemui.bouncer.ui.viewmodel;

import android.R;
import android.util.TypedValue;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PatternBouncerViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PatternBouncerViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PatternBouncerViewModel patternBouncerViewModel = this.f$0;
        TypedValue typedValue = new TypedValue();
        patternBouncerViewModel.applicationContext.getResources().getValue(R.dimen.messaging_image_extra_spacing, typedValue, true);
        return Float.valueOf(Math.max(Math.min(typedValue.getFloat(), 1.0f), 0.2f));
    }
}
