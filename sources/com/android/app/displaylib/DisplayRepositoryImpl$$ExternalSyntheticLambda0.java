package com.android.app.displaylib;

import android.view.Display;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DisplayRepositoryImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DisplayRepositoryImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Display displayFromDisplayManager = this.f$0.getDisplayFromDisplayManager(0);
        if (displayFromDisplayManager != null) {
            return displayFromDisplayManager;
        }
        throw new IllegalStateException("Unable to get default display.");
    }
}
