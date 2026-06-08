package com.android.systemui.classifier;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FalsingCollectorImpl$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FalsingCollectorImpl f$0;

    public /* synthetic */ FalsingCollectorImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        FalsingCollectorImpl falsingCollectorImpl = this.f$0;
        Boolean bool = (Boolean) obj;
        switch (i) {
            case 0:
                falsingCollectorImpl.onQsExpansionChanged(bool);
                break;
            default:
                boolean zBooleanValue = bool.booleanValue();
                falsingCollectorImpl.getClass();
                FalsingCollectorImpl.logDebug("REAL: onShowingCommunalHubChanged(" + zBooleanValue + ")");
                falsingCollectorImpl.mShowingCommunalHub = zBooleanValue;
                falsingCollectorImpl.mFalsingDataProvider.mShowingCommunalHub = zBooleanValue;
                falsingCollectorImpl.updateSessionActive();
                break;
        }
    }
}
