package com.android.systemui.statusbar;

import java.util.Set;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardIndicationController$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardIndicationController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.mCoExFaceAcquisitionMsgIdsToShow = (Set) obj;
                break;
            case 1:
                KeyguardIndicationController keyguardIndicationController = this.f$0;
                keyguardIndicationController.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    keyguardIndicationController.showTrustAgentErrorMessage(keyguardIndicationController.mTrustAgentErrorMessage);
                }
                break;
            case 2:
                KeyguardIndicationController keyguardIndicationController2 = this.f$0;
                if (keyguardIndicationController2.mVisible) {
                    keyguardIndicationController2.updateDeviceEntryIndication(false);
                }
                break;
            default:
                break;
        }
    }
}
