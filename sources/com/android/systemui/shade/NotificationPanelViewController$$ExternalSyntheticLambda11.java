package com.android.systemui.shade;

import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda11 implements BiConsumer {
    public /* synthetic */ NotificationPanelViewController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        NotificationPanelViewController notificationPanelViewController = this.f$0;
        float fFloatValue = ((Float) obj2).floatValue();
        ClockEventController$$ExternalSyntheticOutline0.m(fFloatValue / 255.0f, notificationPanelViewController.mKeyguardInteractor.repository.panelAlpha, (Object) null);
        NotificationPanelView notificationPanelView = notificationPanelViewController.mView;
        int i = (int) fFloatValue;
        notificationPanelView.mCurrentPanelAlpha = i;
        notificationPanelView.mAlphaPaint.setARGB(i, 255, 255, 255);
        notificationPanelView.invalidate();
    }
}
