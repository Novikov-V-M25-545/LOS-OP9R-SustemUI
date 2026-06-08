package com.android.systemui.qs;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import com.android.systemui.animation.Expandable;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSSecurityFooterUtils$$ExternalSyntheticLambda29 implements Runnable {
    public /* synthetic */ QSSecurityFooterUtils f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ Expandable f$2;

    @Override // java.lang.Runnable
    public final void run() {
        QSSecurityFooterUtils qSSecurityFooterUtils = this.f$0;
        Context context = this.f$1;
        Expandable expandable = this.f$2;
        String settingsButton = qSSecurityFooterUtils.getSettingsButton();
        View viewCreateDialogView = qSSecurityFooterUtils.createDialogView(context);
        Handler handler = qSSecurityFooterUtils.mMainHandler;
        QSSecurityFooterUtils$$ExternalSyntheticLambda30 qSSecurityFooterUtils$$ExternalSyntheticLambda30 = new QSSecurityFooterUtils$$ExternalSyntheticLambda30();
        qSSecurityFooterUtils$$ExternalSyntheticLambda30.f$0 = qSSecurityFooterUtils;
        qSSecurityFooterUtils$$ExternalSyntheticLambda30.f$1 = settingsButton;
        qSSecurityFooterUtils$$ExternalSyntheticLambda30.f$2 = viewCreateDialogView;
        qSSecurityFooterUtils$$ExternalSyntheticLambda30.f$3 = expandable;
        VarHandle.storeStoreFence();
        handler.post(qSSecurityFooterUtils$$ExternalSyntheticLambda30);
    }
}
