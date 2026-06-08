package com.android.systemui.flags;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FeatureFlagsClassicDebug$$ExternalSyntheticLambda5 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FeatureFlagsClassicDebug f$0;
    public /* synthetic */ Object f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                FeatureFlagsClassicDebug featureFlagsClassicDebug = this.f$0;
                Flag flag = (Flag) this.f$1;
                featureFlagsClassicDebug.getClass();
                featureFlagsClassicDebug.restartSystemUI("SysProp Flag \"" + flag.getNamespace() + "." + flag.getName() + "\" reset to default.", ((Boolean) obj).booleanValue());
                break;
            default:
                FeatureFlagsClassicDebug featureFlagsClassicDebug2 = this.f$0;
                String str = (String) this.f$1;
                featureFlagsClassicDebug2.getClass();
                featureFlagsClassicDebug2.restartSystemUI("Flag \"" + str + "\" reset to default", ((Boolean) obj).booleanValue());
                break;
        }
    }
}
