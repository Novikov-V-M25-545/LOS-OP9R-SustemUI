package com.android.systemui.qs;

import android.view.View;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFooterViewController$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ QSFooterViewController f$0;
    public /* synthetic */ View f$1;

    @Override // java.lang.Runnable
    public final void run() {
        QSFooterViewController qSFooterViewController = this.f$0;
        View view = this.f$1;
        QSPanelController qSPanelController = qSFooterViewController.mQsPanelController;
        qSPanelController.getClass();
        QSPanelController$$ExternalSyntheticLambda0 qSPanelController$$ExternalSyntheticLambda0 = new QSPanelController$$ExternalSyntheticLambda0();
        qSPanelController$$ExternalSyntheticLambda0.f$0 = qSPanelController;
        qSPanelController$$ExternalSyntheticLambda0.f$1 = view;
        VarHandle.storeStoreFence();
        view.post(qSPanelController$$ExternalSyntheticLambda0);
    }
}
