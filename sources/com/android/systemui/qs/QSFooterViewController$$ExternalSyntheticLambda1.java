package com.android.systemui.qs;

import android.view.View;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFooterViewController$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public /* synthetic */ QSFooterViewController f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        QSFooterViewController qSFooterViewController = this.f$0;
        if (qSFooterViewController.mFalsingManager.isFalseTap(1)) {
            return;
        }
        ActivityStarter activityStarter = qSFooterViewController.mActivityStarter;
        QSFooterViewController$$ExternalSyntheticLambda2 qSFooterViewController$$ExternalSyntheticLambda2 = new QSFooterViewController$$ExternalSyntheticLambda2();
        qSFooterViewController$$ExternalSyntheticLambda2.f$0 = qSFooterViewController;
        qSFooterViewController$$ExternalSyntheticLambda2.f$1 = view;
        VarHandle.storeStoreFence();
        activityStarter.postQSRunnableDismissingKeyguard(qSFooterViewController$$ExternalSyntheticLambda2);
    }
}
