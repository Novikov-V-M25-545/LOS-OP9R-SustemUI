package com.android.systemui.qs;

import com.android.systemui.qs.QSTileRevealController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSTileRevealController$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ QSTileRevealController.AnonymousClass1 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        QSTileRevealController.AnonymousClass1 anonymousClass1 = this.f$0;
        QSTileRevealController qSTileRevealController = anonymousClass1.this$0;
        if (((QSPanel) qSTileRevealController.mQSPanelController.mView).mExpanded) {
            qSTileRevealController.addTileSpecsToRevealed(qSTileRevealController.mTilesToReveal);
            anonymousClass1.this$0.mTilesToReveal.clear();
        }
    }
}
