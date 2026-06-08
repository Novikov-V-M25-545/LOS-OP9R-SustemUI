package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.kairos.util.Either;
import com.android.systemui.statusbar.pipeline.mobile.data.model.DataConnectionState;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.model.FakeNetworkEventModel;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModelKt;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.model.FakeWifiEventModel;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        Integer num;
        boolean z;
        int i;
        String str2 = "Carrier Merged Network";
        int iIntValue = 0;
        int iIntValue2 = 0;
        z = false;
        boolean z2 = false;
        int iIntValue3 = 0;
        switch (this.$r8$classId) {
            case 0:
                Either either = (Either) obj2;
                if (either instanceof Either.First) {
                    Integer num2 = ((FakeNetworkEventModel.Mobile) ((Either.First) either).value).level;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    }
                } else {
                    if (!(either instanceof Either.Second)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iIntValue = ((FakeWifiEventModel.CarrierMerged) ((Either.Second) either).value).level;
                }
                return Integer.valueOf(iIntValue);
            case 1:
                Either either2 = (Either) obj2;
                if (either2 instanceof Either.First) {
                    Integer num3 = ((FakeNetworkEventModel.Mobile) ((Either.First) either2).value).activity;
                    if (num3 != null) {
                        iIntValue3 = num3.intValue();
                    }
                } else {
                    if (!(either2 instanceof Either.Second)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iIntValue3 = ((FakeWifiEventModel.CarrierMerged) ((Either.Second) either2).value).activity;
                }
                return DataActivityModelKt.toMobileDataActivityModel(iIntValue3);
            case 2:
                Either either3 = (Either) obj2;
                FakeNetworkEventModel.Mobile mobile = (FakeNetworkEventModel.Mobile) (either3 instanceof Either.First ? ((Either.First) either3).value : null);
                return Boolean.valueOf(mobile != null ? mobile.carrierNetworkChange : false);
            case 3:
                Either either4 = (Either) obj2;
                FakeNetworkEventModel.Mobile mobile2 = (FakeNetworkEventModel.Mobile) (either4 instanceof Either.First ? ((Either.First) either4).value : null);
                return Boolean.valueOf(mobile2 != null ? mobile2.roaming : false);
            case 4:
                Either either5 = (Either) obj2;
                FakeNetworkEventModel.Mobile mobile3 = (FakeNetworkEventModel.Mobile) (either5 instanceof Either.First ? ((Either.First) either5).value : null);
                if (mobile3 != null && (str = mobile3.name) != null) {
                    str2 = str;
                }
                return new NetworkNameModel.IntentDerived(str2);
            case 5:
                Either either6 = (Either) obj2;
                FakeNetworkEventModel.Mobile mobile4 = (FakeNetworkEventModel.Mobile) (either6 instanceof Either.First ? ((Either.First) either6).value : null);
                if (mobile4 != null) {
                    str2 = mobile4.name + " " + mobile4.subId;
                }
                return new NetworkNameModel.SubscriptionDerived(str2);
            case 6:
                return Boolean.valueOf(((Either) obj2) instanceof Either.Second);
            case 7:
                Either either7 = (Either) obj2;
                FakeNetworkEventModel.Mobile mobile5 = (FakeNetworkEventModel.Mobile) (either7 instanceof Either.First ? ((Either.First) either7).value : null);
                return Boolean.valueOf(mobile5 != null ? mobile5.slice : false);
            case 8:
                Either either8 = (Either) obj2;
                FakeNetworkEventModel.Mobile mobile6 = (FakeNetworkEventModel.Mobile) (either8 instanceof Either.First ? ((Either.First) either8).value : null);
                return Integer.valueOf((mobile6 == null || (num = mobile6.carrierId) == null) ? -1 : num.intValue());
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                Either either9 = (Either) obj2;
                FakeNetworkEventModel.Mobile mobile7 = (FakeNetworkEventModel.Mobile) (either9 instanceof Either.First ? ((Either.First) either9).value : null);
                return Boolean.valueOf(mobile7 != null ? mobile7.roaming : false);
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                Either either10 = (Either) obj2;
                FakeNetworkEventModel.Mobile mobile8 = (FakeNetworkEventModel.Mobile) (either10 instanceof Either.First ? ((Either.First) either10).value : null);
                if (mobile8 != null) {
                    return mobile8.name;
                }
                return null;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                Either either11 = (Either) obj2;
                if (either11 instanceof Either.First) {
                    Integer num4 = ((FakeNetworkEventModel.Mobile) ((Either.First) either11).value).level;
                    if (num4 != null && num4.intValue() > 0) {
                    }
                    return Boolean.valueOf(z2);
                }
                if (!(either11 instanceof Either.Second)) {
                    throw new NoWhenBranchMatchedException();
                }
                z2 = true;
                return Boolean.valueOf(z2);
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return DataConnectionState.Connected;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                Either either12 = (Either) obj2;
                if (either12 instanceof Either.First) {
                    z = ((FakeNetworkEventModel.Mobile) ((Either.First) either12).value).inflateStrength;
                } else {
                    if (!(either12 instanceof Either.Second)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    z = ((FakeWifiEventModel.CarrierMerged) ((Either.Second) either12).value).inflateSignalStrength;
                }
                return Boolean.valueOf(z);
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return Boolean.valueOf(((FakeNetworkEventModel.Mobile) obj2).ntn);
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                Either.First first = new Either.First();
                first.value = (FakeNetworkEventModel.Mobile) obj2;
                VarHandle.storeStoreFence();
                return first;
            case 16:
                Either.Second second = new Either.Second();
                second.value = (FakeWifiEventModel.CarrierMerged) obj2;
                VarHandle.storeStoreFence();
                return second;
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                Either either13 = (Either) obj2;
                if (either13 instanceof Either.First) {
                    MobileConnectionRepository.Companion.getClass();
                    i = MobileConnectionRepository.Companion.DEFAULT_NUM_LEVELS;
                } else {
                    if (!(either13 instanceof Either.Second)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = ((FakeWifiEventModel.CarrierMerged) ((Either.Second) either13).value).numberOfLevels;
                }
                return Integer.valueOf(i);
            default:
                Either either14 = (Either) obj2;
                if (either14 instanceof Either.First) {
                    Integer num5 = ((FakeNetworkEventModel.Mobile) ((Either.First) either14).value).level;
                    if (num5 != null) {
                        iIntValue2 = num5.intValue();
                    }
                } else {
                    if (!(either14 instanceof Either.Second)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iIntValue2 = ((FakeWifiEventModel.CarrierMerged) ((Either.Second) either14).value).level;
                }
                return Integer.valueOf(iIntValue2);
        }
    }
}
