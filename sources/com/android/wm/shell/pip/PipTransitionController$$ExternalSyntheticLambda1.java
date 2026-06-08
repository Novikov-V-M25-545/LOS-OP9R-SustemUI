package com.android.wm.shell.pip;

import com.android.wm.shell.pip.PipTransitionController;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTransitionController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Map.Entry f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Map.Entry entry = this.f$0;
                ((PipTransitionController.PipTransitionCallback) entry.getKey()).onPipTransitionFinished(this.f$1);
                break;
            default:
                Map.Entry entry2 = this.f$0;
                ((PipTransitionController.PipTransitionCallback) entry2.getKey()).onPipTransitionCanceled(this.f$1);
                break;
        }
    }
}
