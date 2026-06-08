package com.android.wm.shell.splitscreen;

import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda15 implements Function {
    public /* synthetic */ StageCoordinator f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        SplitMultiDisplayHelper splitMultiDisplayHelper = this.f$0.mSplitMultiDisplayHelper;
        ((Integer) obj).getClass();
        return splitMultiDisplayHelper.getDisplayRootTaskInfo();
    }
}
