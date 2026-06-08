package com.android.systemui.keyguard.data.repository;

import android.os.Bundle;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAxisStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPreviewRepository$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ KeyguardPreviewRepository f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ClockAxisStyle clockAxisStyle = (ClockAxisStyle) obj;
        Bundle bundle = this.f$0.request.getBundle("clock_style");
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                str.getClass();
                clockAxisStyle.put(str, bundle.getFloat(str));
            }
        }
        return Unit.INSTANCE;
    }
}
