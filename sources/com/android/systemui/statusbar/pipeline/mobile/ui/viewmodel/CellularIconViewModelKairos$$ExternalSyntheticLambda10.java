package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CellularIconViewModelKairos$$ExternalSyntheticLambda10 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CellularIconViewModelKairos f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i;
        String str;
        String str2;
        int i2 = this.$r8$classId;
        CellularIconViewModelKairos cellularIconViewModelKairos = this.f$0;
        switch (i2) {
            case 0:
                i = cellularIconViewModelKairos.subscriptionId;
                str = "CellularIconViewModelKairos(subId=";
                str2 = ").roaming";
                break;
            case 1:
                i = cellularIconViewModelKairos.subscriptionId;
                str = "CellularIconViewModelKairos(subId=";
                str2 = ").isAirplaneMode";
                break;
            default:
                i = cellularIconViewModelKairos.subscriptionId;
                str = "CellularIconViewModelKairos(subId=";
                str2 = ").filteredSubscriptions";
                break;
        }
        return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, str, str2);
    }
}
