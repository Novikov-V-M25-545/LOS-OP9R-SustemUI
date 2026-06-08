package com.android.systemui.ambient.statusbar.ui;

import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientStatusBarViewController$$ExternalSyntheticLambda12 implements Runnable {
    public /* synthetic */ AmbientStatusBarViewController f$0;
    public /* synthetic */ List f$1;

    @Override // java.lang.Runnable
    public final void run() {
        AmbientStatusBarViewController ambientStatusBarViewController = this.f$0;
        List list = this.f$1;
        ambientStatusBarViewController.mExtraStatusBarItems.clear();
        ambientStatusBarViewController.mExtraStatusBarItems.addAll(list);
        AmbientStatusBarView ambientStatusBarView = (AmbientStatusBarView) ambientStatusBarViewController.mView;
        List list2 = (List) list.stream().map(new AmbientStatusBarViewController$$ExternalSyntheticLambda13()).collect(Collectors.toList());
        ambientStatusBarView.mExtraSystemStatusViewGroup.removeAllViews();
        AmbientStatusBarView$$ExternalSyntheticLambda0 ambientStatusBarView$$ExternalSyntheticLambda0 = new AmbientStatusBarView$$ExternalSyntheticLambda0();
        ambientStatusBarView$$ExternalSyntheticLambda0.f$0 = ambientStatusBarView;
        VarHandle.storeStoreFence();
        list2.forEach(ambientStatusBarView$$ExternalSyntheticLambda0);
    }
}
