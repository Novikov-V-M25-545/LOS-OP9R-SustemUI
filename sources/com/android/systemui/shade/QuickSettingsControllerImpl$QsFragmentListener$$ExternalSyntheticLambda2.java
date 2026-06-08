package com.android.systemui.shade;

import com.android.systemui.plugins.qs.QS;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QS f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int headerLeft;
        int i = this.$r8$classId;
        QS qs = this.f$0;
        switch (i) {
            case 0:
                headerLeft = qs.getHeaderLeft();
                break;
            default:
                headerLeft = qs.getHeaderHeight();
                break;
        }
        return Integer.valueOf(headerLeft);
    }
}
