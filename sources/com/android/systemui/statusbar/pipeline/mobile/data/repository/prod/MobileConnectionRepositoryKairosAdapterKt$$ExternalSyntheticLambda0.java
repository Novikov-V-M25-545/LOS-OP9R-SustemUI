package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosAdapterKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileConnectionRepositoryKairos f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int subId;
        String str;
        String str2;
        int i = this.$r8$classId;
        MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = this.f$0;
        switch (i) {
            case 0:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").carrierId";
                break;
            case 1:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").networkName";
                break;
            case 2:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").inflateSignalStrength";
                break;
            case 3:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").carrierName";
                break;
            case 4:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").isAllowedDuringAirplaneMode";
                break;
            case 5:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").hasPrioritizedNetworkCapabilities";
                break;
            case 6:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").allowNetworkSliceIndicator";
                break;
            case 7:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").isEmergencyOnly";
                break;
            case 8:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").isRoaming";
                break;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").operatorAlphaShort";
                break;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").isInService";
                break;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").primaryLevel";
                break;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").isNonTerrestrial";
                break;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").isGsm";
                break;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").cdmaLevel";
                break;
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").satelliteLevel";
                break;
            case 16:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").dataConnectionState";
                break;
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").dataActivityDirection";
                break;
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").carrierNetworkChangeActive";
                break;
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").resolvedNetworkType";
                break;
            case 20:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").numberOfLevels";
                break;
            case 21:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").dataEnabled";
                break;
            default:
                subId = mobileConnectionRepositoryKairos.getSubId();
                str = "MobileConnectionRepositoryKairosAdapter(subId=";
                str2 = ").cdmaRoaming";
                break;
        }
        return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(subId, str, str2);
    }
}
