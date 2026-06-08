package com.android.systemui.flags;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FeatureFlagsClassicDebug$$ExternalSyntheticLambda7 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FeatureFlagsClassicDebug f$0;

    public /* synthetic */ FeatureFlagsClassicDebug$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        FeatureFlagsClassicDebug featureFlagsClassicDebug = this.f$0;
        switch (i) {
            case 0:
                featureFlagsClassicDebug.getClass();
                featureFlagsClassicDebug.restartSystemUI("Settings changed", ((Boolean) obj).booleanValue());
                break;
            default:
                String str = (String) obj;
                featureFlagsClassicDebug.mBooleanFlagCache.remove(str);
                featureFlagsClassicDebug.mStringFlagCache.remove(str);
                break;
        }
    }
}
