package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PrimaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ShadeModeInteractorImpl f$0;
    public /* synthetic */ ShadeInteractor f$1;
    public /* synthetic */ HeadsUpManager f$2;
    public /* synthetic */ BlurConfig f$3;

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
        /*
            r3 = this;
            com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl r0 = r3.f$0
            com.android.systemui.shade.domain.interactor.ShadeInteractor r1 = r3.f$1
            com.android.systemui.statusbar.notification.headsup.HeadsUpManager r2 = r3.f$2
            com.android.systemui.keyguard.ui.transitions.BlurConfig r3 = r3.f$3
            java.lang.Float r4 = (java.lang.Float) r4
            r4.getClass()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r4 = r5.booleanValue()
            boolean r5 = r0.isSplitShade()
            if (r5 == 0) goto L4d
            com.android.systemui.shade.domain.interactor.ShadeInteractorImpl r1 = (com.android.systemui.shade.domain.interactor.ShadeInteractorImpl) r1
            com.android.systemui.shade.domain.interactor.BaseShadeInteractor r5 = r1.baseShadeInteractor
            kotlinx.coroutines.flow.StateFlow r5 = r5.isNotificationsExpanded()
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L4d
            com.android.systemui.shade.domain.interactor.BaseShadeInteractor r5 = r1.baseShadeInteractor
            kotlinx.coroutines.flow.StateFlow r5 = r5.isQsExpanded()
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L4d
            com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl r2 = (com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl) r2
            boolean r5 = r2.mHasPinnedNotification
            if (r5 == 0) goto L4d
            boolean r5 = r2.hasNotifications()
            if (r5 == 0) goto L4d
            r5 = 1
            goto L4e
        L4d:
            r5 = 0
        L4e:
            if (r5 == 0) goto L57
            java.lang.String r0 = "PrimaryBouncerToOccludedTransitionViewModel"
            java.lang.String r1 = "QsExpansion incorrect with splitShade + a pinned heads-up notification"
            android.util.Log.w(r0, r1)
        L57:
            if (r4 == 0) goto L62
            if (r5 != 0) goto L62
            float r3 = r3.maxBlurRadiusPx
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            return r3
        L62:
            r3.getClass()
            r3 = 0
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
