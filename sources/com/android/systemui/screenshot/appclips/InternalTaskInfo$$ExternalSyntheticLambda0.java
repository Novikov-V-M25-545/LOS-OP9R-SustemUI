package com.android.systemui.screenshot.appclips;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternalTaskInfo$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ InternalTaskInfo f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        InternalTaskInfo internalTaskInfo = this.f$0;
        switch (i) {
            case 0:
                return internalTaskInfo.topActivityInfo.loadLabel(internalTaskInfo.packageManager).toString();
            default:
                return internalTaskInfo.topActivityInfo.loadIcon(internalTaskInfo.packageManager);
        }
    }
}
