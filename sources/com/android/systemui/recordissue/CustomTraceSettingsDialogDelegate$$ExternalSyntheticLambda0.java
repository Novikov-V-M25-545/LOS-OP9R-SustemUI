package com.android.systemui.recordissue;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.widget.Switch;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CustomTraceSettingsDialogDelegate$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CustomTraceSettingsDialogDelegate f$0;
    public /* synthetic */ Switch f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CustomTraceSettingsDialogDelegate customTraceSettingsDialogDelegate = this.f$0;
        Context context = this.f$1.getContext();
        customTraceSettingsDialogDelegate.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        float f = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        return Float.valueOf(f);
    }
}
