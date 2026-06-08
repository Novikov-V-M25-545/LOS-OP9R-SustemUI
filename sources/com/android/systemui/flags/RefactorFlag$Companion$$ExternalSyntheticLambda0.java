package com.android.systemui.flags;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RefactorFlag$Companion$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BooleanFlag f$0;

    public /* synthetic */ RefactorFlag$Companion$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zIsEnabledInternal;
        int i = this.$r8$classId;
        BooleanFlag booleanFlag = this.f$0;
        switch (i) {
            case 0:
                zIsEnabledInternal = ((FeatureFlagsClassicDebug) ((FeatureFlags) obj)).isEnabledInternal((UnreleasedFlag) booleanFlag);
                break;
            default:
                zIsEnabledInternal = ((FeatureFlagsClassicDebug) ((FeatureFlags) obj)).isEnabledInternal((ReleasedFlag) booleanFlag);
                break;
        }
        return Boolean.valueOf(zIsEnabledInternal);
    }
}
