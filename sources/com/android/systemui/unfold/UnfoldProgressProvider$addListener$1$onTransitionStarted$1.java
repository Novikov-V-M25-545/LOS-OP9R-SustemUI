package com.android.systemui.unfold;

import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnfoldProgressProvider$addListener$1$onTransitionStarted$1 implements Runnable {
    public /* synthetic */ ShellUnfoldProgressProvider.UnfoldListener $listener;
    public final /* synthetic */ int $r8$classId;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.$listener.onStateChangeStarted();
                break;
            default:
                this.$listener.onStateChangeFinished();
                break;
        }
    }
}
