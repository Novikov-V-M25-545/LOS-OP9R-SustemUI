package com.android.systemui.wmshell;

import com.android.systemui.topui.TopUiControllerImpl;
import com.android.systemui.wmshell.BubblesManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubblesManager$5$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ BubblesManager.AnonymousClass5 f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        BubblesManager.AnonymousClass5 anonymousClass5 = this.f$0;
        ((TopUiControllerImpl) anonymousClass5.this$0.mTopUiController).setRequestTopUi("Bubbles", this.f$1);
    }
}
