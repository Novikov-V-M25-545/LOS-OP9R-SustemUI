package com.android.systemui.unfold.progress;

import com.android.systemui.unfold.progress.MainThreadUnfoldTransitionProgressProvider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MainThreadUnfoldTransitionProgressProvider.TransitionProgressListerProxy this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.listener.onTransitionStarted();
                break;
            case 1:
                this.this$0.listener.onTransitionFinished();
                break;
            default:
                this.this$0.listener.onTransitionFinishing();
                break;
        }
    }
}
