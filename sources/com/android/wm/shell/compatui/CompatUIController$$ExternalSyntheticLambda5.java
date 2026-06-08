package com.android.wm.shell.compatui;

import android.view.accessibility.AccessibilityManager;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CompatUIController$$ExternalSyntheticLambda5 implements Function {
    public /* synthetic */ AccessibilityManager f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Integer.valueOf(this.f$0.getRecommendedTimeoutMillis(5000, ((Integer) obj).intValue()));
    }
}
