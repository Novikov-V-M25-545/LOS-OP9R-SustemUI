package com.android.systemui.statusbar.notification.promoted.domain.interactor;

import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.BiometricUnlockInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.statusbar.notification.promoted.ShowPromotedNotificationsOnAODImpl;
import com.android.systemui.statusbar.policy.domain.interactor.SensitiveNotificationProtectionInteractor;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AODPromotedNotificationInteractor extends FlowDumperImpl {
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 canShowPrivateNotificationContent;
    public final Flow content;
    public final SafeFlow isPresent;
    public final boolean promotedNotifsAODEnabled;

    public AODPromotedNotificationInteractor(PromotedNotificationsInteractor promotedNotificationsInteractor, KeyguardInteractor keyguardInteractor, SensitiveNotificationProtectionInteractor sensitiveNotificationProtectionInteractor, ShowPromotedNotificationsOnAODImpl showPromotedNotificationsOnAODImpl, DumpManager dumpManager, BiometricUnlockInteractor biometricUnlockInteractor) {
        super(dumpManager);
        boolean z = showPromotedNotificationsOnAODImpl.isEnabled;
        this.promotedNotifsAODEnabled = z;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(keyguardInteractor.hasTrust, sensitiveNotificationProtectionInteractor.isSensitiveStateActive, biometricUnlockInteractor.unlockState, new AODPromotedNotificationInteractor$canShowPrivateNotificationContent$1(4, null));
        this.canShowPrivateNotificationContent = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        Flow flowFlowOf = !z ? FlowKt.flowOf(null) : FlowKt.distinctUntilChanged(FlowKt.flowCombine(promotedNotificationsInteractor.aodPromotedNotification, flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, new AODPromotedNotificationInteractor$content$1(3, null)), new AODPromotedNotificationInteractor$$ExternalSyntheticLambda0());
        this.content = flowFlowOf;
        AODPromotedNotificationInteractor$special$$inlined$map$1 aODPromotedNotificationInteractor$special$$inlined$map$1 = new AODPromotedNotificationInteractor$special$$inlined$map$1();
        aODPromotedNotificationInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFlowOf;
        VarHandle.storeStoreFence();
        this.isPresent = (SafeFlow) dumpWhileCollecting(aODPromotedNotificationInteractor$special$$inlined$map$1, "isPresent");
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        super.dump(printWriter, strArr);
        DumpUtilsKt.println(DumpUtilsKt.asIndenting(printWriter), "showPromotedNotificationsOnAOD", Boolean.valueOf(this.promotedNotifsAODEnabled));
    }
}
