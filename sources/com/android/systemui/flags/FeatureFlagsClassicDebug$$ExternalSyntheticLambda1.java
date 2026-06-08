package com.android.systemui.flags;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FeatureFlagsClassicDebug$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ FeatureFlagsClassicDebug f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Object f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        FeatureFlagsClassicDebug featureFlagsClassicDebug = this.f$0;
        String str = this.f$1;
        Object obj2 = this.f$2;
        featureFlagsClassicDebug.getClass();
        featureFlagsClassicDebug.restartSystemUI("Flag \"" + str + "\" changed to " + obj2, ((Boolean) obj).booleanValue());
    }
}
