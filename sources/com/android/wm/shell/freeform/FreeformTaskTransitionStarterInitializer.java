package com.android.wm.shell.freeform;

import com.android.wm.shell.windowdecor.WindowDecorViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FreeformTaskTransitionStarterInitializer {
    public FreeformTaskTransitionStarter freeformTaskTransitionStarter;
    public WindowDecorViewModel windowDecorViewModel;

    /* JADX INFO: renamed from: com.android.wm.shell.freeform.FreeformTaskTransitionStarterInitializer$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public /* synthetic */ FreeformTaskTransitionStarterInitializer $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            FreeformTaskTransitionStarterInitializer freeformTaskTransitionStarterInitializer = this.$tmp0;
            freeformTaskTransitionStarterInitializer.windowDecorViewModel.setFreeformTaskTransitionStarter(freeformTaskTransitionStarterInitializer.freeformTaskTransitionStarter);
        }
    }
}
