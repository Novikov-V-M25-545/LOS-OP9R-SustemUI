package com.android.systemui.accessibility.data.repository;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AccessibilityQsShortcutsRepositoryImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ AccessibilityQsShortcutsRepositoryImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "notifyAccessibilityManagerTilesChanged(userId= ", ", tiles= ", logMessage.getStr1());
            case 1:
                return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "userNotInitializedYet: pending process. sysUiUserId= ", ", a11yUserId= ", logMessage.getStr1());
            case 2:
                return BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "observedUserInitializationComplete: pendingUserContext:userId ", ", a11yUserId: ", logMessage.getStr1());
            default:
                return SubMenuBuilder$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "onUserInitializationComplete userId = ");
        }
    }
}
