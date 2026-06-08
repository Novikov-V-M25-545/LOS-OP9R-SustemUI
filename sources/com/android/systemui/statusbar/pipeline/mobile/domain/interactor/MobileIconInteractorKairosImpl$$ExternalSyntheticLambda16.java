package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconInteractorKairosImpl$$ExternalSyntheticLambda16 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileIconInteractorKairosImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int subId;
        String str;
        String str2;
        int i = this.$r8$classId;
        MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl = this.f$0;
        switch (i) {
            case 0:
                subId = mobileIconInteractorKairosImpl.connectionRepository.getSubId();
                str = "MobileIconInteractorKairosImpl(subId=";
                str2 = ").networkTypeIconGroup";
                break;
            case 1:
                subId = mobileIconInteractorKairosImpl.connectionRepository.getSubId();
                str = "MobileIconInteractorKairosImpl(subId=";
                str2 = ").signalLevelIcon";
                break;
            default:
                subId = mobileIconInteractorKairosImpl.connectionRepository.getSubId();
                str = "MobileIconInteractorKairosImpl(subId=";
                str2 = ").isDataConnected";
                break;
        }
        return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(subId, str, str2);
    }
}
