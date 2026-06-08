package com.android.systemui.qs;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSPanelControllerBase$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ QSPanelControllerBase f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        QSPanelControllerBase qSPanelControllerBase = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean z = false;
        if (!qSPanelControllerBase.mShouldUseSplitNotificationShade && zBooleanValue && qSPanelControllerBase.mLastOrientation == 2 && (qSPanelControllerBase.mLastScreenLayout & 48) == 32) {
            z = true;
        }
        ((QSPanel) qSPanelControllerBase.mView).setColumnRowLayout(z);
    }
}
