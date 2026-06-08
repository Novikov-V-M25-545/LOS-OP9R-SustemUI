package com.android.wm.shell.transition;

import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.transition.HomeTransitionObserver;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HomeTransitionObserver$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ HomeTransitionObserver f$0;

    @Override // java.lang.Runnable
    public final void run() {
        HomeTransitionObserver homeTransitionObserver = this.f$0;
        DisplayInsetsController displayInsetsController = homeTransitionObserver.mDisplayInsetsController;
        HomeTransitionObserver.AnonymousClass1 anonymousClass1 = new HomeTransitionObserver.AnonymousClass1();
        anonymousClass1.this$0 = homeTransitionObserver;
        VarHandle.storeStoreFence();
        displayInsetsController.addInsetsChangedListener(0, anonymousClass1);
    }
}
