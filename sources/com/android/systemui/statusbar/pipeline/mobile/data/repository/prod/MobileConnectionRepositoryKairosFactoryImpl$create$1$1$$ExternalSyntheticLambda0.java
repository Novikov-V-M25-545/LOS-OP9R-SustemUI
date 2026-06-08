package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.telephony.TelephonyManager;
import com.android.systemui.KairosActivatableKt;
import com.android.systemui.KairosBuilderImpl;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.model.DataConnectionState;
import com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SystemUiCarrierConfig;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository$Companion$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CarrierMergedConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MobileConnectionRepositoryKairosFactoryImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ TableLogBuffer f$2;
    public /* synthetic */ MobileConnectionRepositoryKairosImpl f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MobileConnectionRepositoryKairosFactoryImpl mobileConnectionRepositoryKairosFactoryImpl = this.f$0;
        int i = this.f$1;
        TableLogBuffer tableLogBuffer = this.f$2;
        MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl = this.f$3;
        BuildScope buildScope = (BuildScope) obj;
        MobileConnectionRepositoryKairosFactoryImpl$create$1$1$1$1 mobileConnectionRepositoryKairosFactoryImpl$create$1$1$1$1 = new MobileConnectionRepositoryKairosFactoryImpl$create$1$1$1$1();
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$1$1.this$0 = mobileConnectionRepositoryKairosFactoryImpl;
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$1$1.$subId = i;
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$1$1.$mobileLogger = tableLogBuffer;
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$1$1.$mobileRepo = mobileConnectionRepositoryKairosImpl;
        VarHandle.storeStoreFence();
        CarrierMergedConnectionRepositoryKairos.Factory factory = mobileConnectionRepositoryKairosFactoryImpl$create$1$1$1$1.this$0.mergedRepoFactory;
        int i2 = mobileConnectionRepositoryKairosFactoryImpl$create$1$1$1$1.$subId;
        TableLogBuffer tableLogBuffer2 = mobileConnectionRepositoryKairosFactoryImpl$create$1$1$1$1.$mobileLogger;
        MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl2 = mobileConnectionRepositoryKairosFactoryImpl$create$1$1$1$1.$mobileRepo;
        TelephonyManager telephonyManagerCreateForSubscriptionId = factory.telephonyManager.createForSubscriptionId(i2);
        SystemUiCarrierConfig orCreateConfigForSubId = factory.carrierConfigRepository.getOrCreateConfigForSubId(Integer.valueOf(i2));
        WifiRepository wifiRepository = factory.wifiRepository;
        State state = mobileConnectionRepositoryKairosImpl2.isInEcmMode;
        CarrierMergedConnectionRepositoryKairos carrierMergedConnectionRepositoryKairos = new CarrierMergedConnectionRepositoryKairos();
        KairosBuilderImpl kairosBuilderImplKairosBuilder = KairosActivatableKt.kairosBuilder();
        carrierMergedConnectionRepositoryKairos.$$delegate_0 = kairosBuilderImplKairosBuilder;
        carrierMergedConnectionRepositoryKairos.subId = i2;
        carrierMergedConnectionRepositoryKairos.tableLogBuffer = tableLogBuffer2;
        carrierMergedConnectionRepositoryKairos.telephonyManager = telephonyManagerCreateForSubscriptionId;
        carrierMergedConnectionRepositoryKairos.wifiRepository = wifiRepository;
        carrierMergedConnectionRepositoryKairos.isInEcmMode = state;
        if (telephonyManagerCreateForSubscriptionId.getSubscriptionId() != i2) {
            throw new IllegalStateException(StringsKt__IndentKt.trimMargin$default("CarrierMergedRepo: TelephonyManager should be created with subId(" + i2 + ").\n                    | Found " + telephonyManagerCreateForSubscriptionId.getSubscriptionId() + " instead.").toString());
        }
        final int i3 = 0;
        CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0 carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0 = new CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0(i3);
        carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0.f$0 = carrierMergedConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        State stateBuildState = kairosBuilderImplKairosBuilder.buildState(carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0);
        carrierMergedConnectionRepositoryKairos.isWifiEnabled = stateBuildState;
        final int i4 = 2;
        CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0 carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda02 = new CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0(i4);
        carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda02.f$0 = carrierMergedConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        State stateBuildState2 = kairosBuilderImplKairosBuilder.buildState(carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda02);
        final int i5 = 3;
        CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0 carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda03 = new CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0(i5);
        carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda03.f$0 = carrierMergedConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        State stateBuildState3 = kairosBuilderImplKairosBuilder.buildState(carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda03);
        CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda5 carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda5 = new CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda5();
        carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda5.f$0 = carrierMergedConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        StateInit stateInitCombine = CombineKt.combine(stateBuildState, stateBuildState2, stateBuildState3, carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda5);
        Boolean bool = Boolean.FALSE;
        carrierMergedConnectionRepositoryKairos.cdmaRoaming = StateKt.stateOf(bool);
        CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda6 carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda6 = new CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda6();
        carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda6.f$0 = carrierMergedConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        carrierMergedConnectionRepositoryKairos.networkName = StateKt.map(stateInitCombine, carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda6);
        StateInit map = StateKt.map(stateBuildState3, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                int i6;
                switch (i5) {
                    case 0:
                        return ((WifiNetworkModel.CarrierMerged) obj3) != null ? ResolvedNetworkType.CarrierMergedNetworkType.INSTANCE : ResolvedNetworkType.UnknownNetworkType.INSTANCE;
                    case 1:
                        WifiNetworkModel.CarrierMerged carrierMerged = (WifiNetworkModel.CarrierMerged) obj3;
                        return Integer.valueOf(carrierMerged != null ? carrierMerged.level : 0);
                    case 2:
                        return ((WifiNetworkModel.CarrierMerged) obj3) != null ? DataConnectionState.Connected : DataConnectionState.Disconnected;
                    case 3:
                        WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) obj3;
                        if (wifiNetworkModel instanceof WifiNetworkModel.CarrierMerged) {
                            i6 = ((WifiNetworkModel.CarrierMerged) wifiNetworkModel).numberOfLevels;
                        } else {
                            MobileConnectionRepositoryKairos.Companion.getClass();
                            i6 = MobileConnectionRepositoryKairos.Companion.DEFAULT_NUM_LEVELS;
                        }
                        return Integer.valueOf(i6);
                    default:
                        WifiNetworkModel.CarrierMerged carrierMerged2 = (WifiNetworkModel.CarrierMerged) obj3;
                        return Integer.valueOf(carrierMerged2 != null ? carrierMerged2.level : 0);
                }
            }
        });
        final int i6 = 4;
        CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0 carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda04 = new CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0(i6);
        carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda04.f$0 = orCreateConfigForSubId;
        VarHandle.storeStoreFence();
        State stateBuildState4 = kairosBuilderImplKairosBuilder.buildState(carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda04);
        carrierMergedConnectionRepositoryKairos.inflateSignalStrength = stateBuildState4;
        MobileConnectionRepository.Companion.getClass();
        carrierMergedConnectionRepositoryKairos.numberOfLevels = CombineKt.combine(map, stateBuildState4, new MobileConnectionRepository$Companion$$ExternalSyntheticLambda0());
        carrierMergedConnectionRepositoryKairos.primaryLevel = StateKt.map(stateInitCombine, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                int i62;
                switch (i6) {
                    case 0:
                        return ((WifiNetworkModel.CarrierMerged) obj3) != null ? ResolvedNetworkType.CarrierMergedNetworkType.INSTANCE : ResolvedNetworkType.UnknownNetworkType.INSTANCE;
                    case 1:
                        WifiNetworkModel.CarrierMerged carrierMerged = (WifiNetworkModel.CarrierMerged) obj3;
                        return Integer.valueOf(carrierMerged != null ? carrierMerged.level : 0);
                    case 2:
                        return ((WifiNetworkModel.CarrierMerged) obj3) != null ? DataConnectionState.Connected : DataConnectionState.Disconnected;
                    case 3:
                        WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) obj3;
                        if (wifiNetworkModel instanceof WifiNetworkModel.CarrierMerged) {
                            i62 = ((WifiNetworkModel.CarrierMerged) wifiNetworkModel).numberOfLevels;
                        } else {
                            MobileConnectionRepositoryKairos.Companion.getClass();
                            i62 = MobileConnectionRepositoryKairos.Companion.DEFAULT_NUM_LEVELS;
                        }
                        return Integer.valueOf(i62);
                    default:
                        WifiNetworkModel.CarrierMerged carrierMerged2 = (WifiNetworkModel.CarrierMerged) obj3;
                        return Integer.valueOf(carrierMerged2 != null ? carrierMerged2.level : 0);
                }
            }
        });
        final int i7 = 1;
        carrierMergedConnectionRepositoryKairos.cdmaLevel = StateKt.map(stateInitCombine, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                int i62;
                switch (i7) {
                    case 0:
                        return ((WifiNetworkModel.CarrierMerged) obj3) != null ? ResolvedNetworkType.CarrierMergedNetworkType.INSTANCE : ResolvedNetworkType.UnknownNetworkType.INSTANCE;
                    case 1:
                        WifiNetworkModel.CarrierMerged carrierMerged = (WifiNetworkModel.CarrierMerged) obj3;
                        return Integer.valueOf(carrierMerged != null ? carrierMerged.level : 0);
                    case 2:
                        return ((WifiNetworkModel.CarrierMerged) obj3) != null ? DataConnectionState.Connected : DataConnectionState.Disconnected;
                    case 3:
                        WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) obj3;
                        if (wifiNetworkModel instanceof WifiNetworkModel.CarrierMerged) {
                            i62 = ((WifiNetworkModel.CarrierMerged) wifiNetworkModel).numberOfLevels;
                        } else {
                            MobileConnectionRepositoryKairos.Companion.getClass();
                            i62 = MobileConnectionRepositoryKairos.Companion.DEFAULT_NUM_LEVELS;
                        }
                        return Integer.valueOf(i62);
                    default:
                        WifiNetworkModel.CarrierMerged carrierMerged2 = (WifiNetworkModel.CarrierMerged) obj3;
                        return Integer.valueOf(carrierMerged2 != null ? carrierMerged2.level : 0);
                }
            }
        });
        CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0 carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda05 = new CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0(i7);
        carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda05.f$0 = carrierMergedConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        carrierMergedConnectionRepositoryKairos.dataActivityDirection = kairosBuilderImplKairosBuilder.buildState(carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda05);
        carrierMergedConnectionRepositoryKairos.resolvedNetworkType = StateKt.map(stateInitCombine, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                int i62;
                switch (i3) {
                    case 0:
                        return ((WifiNetworkModel.CarrierMerged) obj3) != null ? ResolvedNetworkType.CarrierMergedNetworkType.INSTANCE : ResolvedNetworkType.UnknownNetworkType.INSTANCE;
                    case 1:
                        WifiNetworkModel.CarrierMerged carrierMerged = (WifiNetworkModel.CarrierMerged) obj3;
                        return Integer.valueOf(carrierMerged != null ? carrierMerged.level : 0);
                    case 2:
                        return ((WifiNetworkModel.CarrierMerged) obj3) != null ? DataConnectionState.Connected : DataConnectionState.Disconnected;
                    case 3:
                        WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) obj3;
                        if (wifiNetworkModel instanceof WifiNetworkModel.CarrierMerged) {
                            i62 = ((WifiNetworkModel.CarrierMerged) wifiNetworkModel).numberOfLevels;
                        } else {
                            MobileConnectionRepositoryKairos.Companion.getClass();
                            i62 = MobileConnectionRepositoryKairos.Companion.DEFAULT_NUM_LEVELS;
                        }
                        return Integer.valueOf(i62);
                    default:
                        WifiNetworkModel.CarrierMerged carrierMerged2 = (WifiNetworkModel.CarrierMerged) obj3;
                        return Integer.valueOf(carrierMerged2 != null ? carrierMerged2.level : 0);
                }
            }
        });
        carrierMergedConnectionRepositoryKairos.dataConnectionState = StateKt.map(stateInitCombine, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                int i62;
                switch (i4) {
                    case 0:
                        return ((WifiNetworkModel.CarrierMerged) obj3) != null ? ResolvedNetworkType.CarrierMergedNetworkType.INSTANCE : ResolvedNetworkType.UnknownNetworkType.INSTANCE;
                    case 1:
                        WifiNetworkModel.CarrierMerged carrierMerged = (WifiNetworkModel.CarrierMerged) obj3;
                        return Integer.valueOf(carrierMerged != null ? carrierMerged.level : 0);
                    case 2:
                        return ((WifiNetworkModel.CarrierMerged) obj3) != null ? DataConnectionState.Connected : DataConnectionState.Disconnected;
                    case 3:
                        WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) obj3;
                        if (wifiNetworkModel instanceof WifiNetworkModel.CarrierMerged) {
                            i62 = ((WifiNetworkModel.CarrierMerged) wifiNetworkModel).numberOfLevels;
                        } else {
                            MobileConnectionRepositoryKairos.Companion.getClass();
                            i62 = MobileConnectionRepositoryKairos.Companion.DEFAULT_NUM_LEVELS;
                        }
                        return Integer.valueOf(i62);
                    default:
                        WifiNetworkModel.CarrierMerged carrierMerged2 = (WifiNetworkModel.CarrierMerged) obj3;
                        return Integer.valueOf(carrierMerged2 != null ? carrierMerged2.level : 0);
                }
            }
        });
        carrierMergedConnectionRepositoryKairos.isRoaming = StateKt.stateOf(bool);
        carrierMergedConnectionRepositoryKairos.carrierId = StateKt.stateOf(-1);
        carrierMergedConnectionRepositoryKairos.allowNetworkSliceIndicator = StateKt.stateOf(bool);
        carrierMergedConnectionRepositoryKairos.isEmergencyOnly = StateKt.stateOf(bool);
        carrierMergedConnectionRepositoryKairos.operatorAlphaShort = StateKt.stateOf(null);
        Boolean bool2 = Boolean.TRUE;
        carrierMergedConnectionRepositoryKairos.isInService = StateKt.stateOf(bool2);
        carrierMergedConnectionRepositoryKairos.isNonTerrestrial = StateKt.stateOf(bool);
        carrierMergedConnectionRepositoryKairos.isGsm = StateKt.stateOf(bool);
        carrierMergedConnectionRepositoryKairos.carrierNetworkChangeActive = StateKt.stateOf(bool);
        carrierMergedConnectionRepositoryKairos.satelliteLevel = StateKt.stateOf(0);
        carrierMergedConnectionRepositoryKairos.isAllowedDuringAirplaneMode = StateKt.stateOf(bool2);
        carrierMergedConnectionRepositoryKairos.hasPrioritizedNetworkCapabilities = StateKt.stateOf(bool);
        VarHandle.storeStoreFence();
        carrierMergedConnectionRepositoryKairos.activate(buildScope);
        return carrierMergedConnectionRepositoryKairos;
    }
}
