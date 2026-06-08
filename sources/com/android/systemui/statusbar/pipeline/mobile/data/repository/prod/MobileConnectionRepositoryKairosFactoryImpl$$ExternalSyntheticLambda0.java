package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.KairosActivatableKt;
import com.android.systemui.KairosBuilderImpl;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.StateSelector;
import com.android.systemui.kairos.StateSelector$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.impl.TableLogBufferFactoryImpl;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.CarrierConfigRepositoryImpl;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosFactoryImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MobileConnectionRepositoryKairosFactoryImpl f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MobileConnectionRepositoryKairosFactoryImpl mobileConnectionRepositoryKairosFactoryImpl = this.f$0;
        int i = this.f$1;
        BuildScope buildScope = (BuildScope) obj;
        MobileConnectionRepositoryKairosFactoryImpl$create$1$1 mobileConnectionRepositoryKairosFactoryImpl$create$1$1 = new MobileConnectionRepositoryKairosFactoryImpl$create$1$1();
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1.this$0 = mobileConnectionRepositoryKairosFactoryImpl;
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1.$subId = i;
        VarHandle.storeStoreFence();
        MobileConnectionRepositoryKairosFactoryImpl mobileConnectionRepositoryKairosFactoryImpl2 = mobileConnectionRepositoryKairosFactoryImpl$create$1$1.this$0;
        TableLogBufferFactoryImpl tableLogBufferFactoryImpl = mobileConnectionRepositoryKairosFactoryImpl2.logFactory;
        int i2 = mobileConnectionRepositoryKairosFactoryImpl$create$1$1.$subId;
        TableLogBuffer orCreate = tableLogBufferFactoryImpl.getOrCreate(100, "MobileConnectionLog[" + i2 + "]");
        MobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1 mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1 = new MobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1();
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1.this$0 = mobileConnectionRepositoryKairosFactoryImpl2;
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1.$subId = i2;
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1.$mobileLogger = orCreate;
        VarHandle.storeStoreFence();
        MobileConnectionRepositoryKairosFactoryImpl mobileConnectionRepositoryKairosFactoryImpl3 = mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1.this$0;
        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass23 anonymousClass23 = mobileConnectionRepositoryKairosFactoryImpl3.mobileRepoFactory;
        int i3 = mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1.$subId;
        TableLogBuffer tableLogBuffer = mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1.$mobileLogger;
        State state = mobileConnectionRepositoryKairosFactoryImpl3.connectionsRepo.subscriptionsById;
        MobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1$$ExternalSyntheticLambda0();
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1$$ExternalSyntheticLambda0.f$0 = i3;
        VarHandle.storeStoreFence();
        StateInit map = StateKt.map(state, mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1$$ExternalSyntheticLambda0);
        NetworkNameModel.Default r8 = mobileConnectionRepositoryKairosFactoryImpl3.defaultNetworkName;
        String str = mobileConnectionRepositoryKairosFactoryImpl3.networkNameSeparator;
        CarrierConfigRepositoryImpl carrierConfigRepositoryImpl = mobileConnectionRepositoryKairosFactoryImpl3.carrierConfigRepo;
        int i4 = mobileConnectionRepositoryKairosFactoryImpl$create$1$1$mobileRepo$1.$subId;
        MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImplCreate = anonymousClass23.create(i3, tableLogBuffer, map, r8, str, carrierConfigRepositoryImpl.getOrCreateConfigForSubId(Integer.valueOf(i4)), mobileConnectionRepositoryKairosFactoryImpl3.telephonyManager.createForSubscriptionId(i4));
        mobileConnectionRepositoryKairosImplCreate.activate(buildScope);
        MobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0();
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0.f$0 = mobileConnectionRepositoryKairosFactoryImpl2;
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0.f$1 = i2;
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0.f$2 = orCreate;
        mobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0.f$3 = mobileConnectionRepositoryKairosImplCreate;
        VarHandle.storeStoreFence();
        StateSelector stateSelector = mobileConnectionRepositoryKairosFactoryImpl2.connectionsRepo.carrierMergedSelector;
        Integer numValueOf = Integer.valueOf(i2);
        stateSelector.getClass();
        NameData nameData = TaggingKt.toNameData(TaggingKt.nameTag("StateSelector.whenSelected"), "StateSelector.whenSelected");
        StateSelector$$ExternalSyntheticLambda0 stateSelector$$ExternalSyntheticLambda0 = new StateSelector$$ExternalSyntheticLambda0();
        stateSelector$$ExternalSyntheticLambda0.f$0 = nameData;
        stateSelector$$ExternalSyntheticLambda0.f$1 = stateSelector;
        stateSelector$$ExternalSyntheticLambda0.f$2 = numValueOf;
        VarHandle.storeStoreFence();
        StateInit stateInit = new StateInit(new Init(nameData, stateSelector$$ExternalSyntheticLambda0));
        FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos = new FullMobileConnectionRepositoryKairos();
        KairosBuilderImpl kairosBuilderImplKairosBuilder = KairosActivatableKt.kairosBuilder();
        fullMobileConnectionRepositoryKairos.$$delegate_0 = kairosBuilderImplKairosBuilder;
        fullMobileConnectionRepositoryKairos.subId = i2;
        fullMobileConnectionRepositoryKairos.tableLogBuffer = orCreate;
        fullMobileConnectionRepositoryKairos.mobileRepo = mobileConnectionRepositoryKairosImplCreate;
        fullMobileConnectionRepositoryKairos.carrierMergedRepoSpec = mobileConnectionRepositoryKairosFactoryImpl$create$1$1$$ExternalSyntheticLambda0;
        fullMobileConnectionRepositoryKairos.isCarrierMerged = stateInit;
        final int i5 = 0;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0(i5);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0.f$0 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0);
        final int i6 = 1;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda02 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0(i6);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda02.f$0 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        State stateBuildState = kairosBuilderImplKairosBuilder.buildState(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda02);
        fullMobileConnectionRepositoryKairos.activeRepo = stateBuildState;
        final int i7 = 6;
        fullMobileConnectionRepositoryKairos.carrierId = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i7) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        final int i8 = 13;
        fullMobileConnectionRepositoryKairos.cdmaRoaming = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i8) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        final int i9 = 17;
        StateInit stateInitFlatMap = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i9) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        final int i10 = 12;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i10);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2.f$0 = stateInitFlatMap;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2);
        fullMobileConnectionRepositoryKairos.isEmergencyOnly = stateInitFlatMap;
        final int i11 = 19;
        StateInit stateInitFlatMap2 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i11) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda22 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i8);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda22.f$0 = stateInitFlatMap2;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda22.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda22);
        fullMobileConnectionRepositoryKairos.isRoaming = stateInitFlatMap2;
        final int i12 = 20;
        StateInit stateInitFlatMap3 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i12) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        final int i13 = 14;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda23 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i13);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda23.f$0 = stateInitFlatMap3;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda23.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda23);
        fullMobileConnectionRepositoryKairos.operatorAlphaShort = stateInitFlatMap3;
        StateInit stateInitFlatMap4 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i5) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda24 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i5);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda24.f$0 = stateInitFlatMap4;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda24.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda24);
        fullMobileConnectionRepositoryKairos.isInService = stateInitFlatMap4;
        final int i14 = 18;
        StateInit stateInitFlatMap5 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i14) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        final int i15 = 15;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda25 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i15);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda25.f$0 = stateInitFlatMap5;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda25.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda25);
        fullMobileConnectionRepositoryKairos.isNonTerrestrial = stateInitFlatMap5;
        final int i16 = 21;
        StateInit stateInitFlatMap6 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i16) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        final int i17 = 16;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda26 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i17);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda26.f$0 = stateInitFlatMap6;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda26.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda26);
        fullMobileConnectionRepositoryKairos.isGsm = stateInitFlatMap6;
        final int i18 = 22;
        StateInit stateInitFlatMap7 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i18) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda27 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i9);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda27.f$0 = stateInitFlatMap7;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda27.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda27);
        fullMobileConnectionRepositoryKairos.cdmaLevel = stateInitFlatMap7;
        final int i19 = 23;
        StateInit stateInitFlatMap8 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i19) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda28 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i6);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda28.f$0 = stateInitFlatMap8;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda28.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda28);
        fullMobileConnectionRepositoryKairos.primaryLevel = stateInitFlatMap8;
        StateInit stateInitFlatMap9 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i6) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        final int i20 = 2;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda29 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i20);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda29.f$0 = stateInitFlatMap9;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda29.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda29);
        fullMobileConnectionRepositoryKairos.satelliteLevel = stateInitFlatMap9;
        StateInit stateInitFlatMap10 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i20) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        final int i21 = 3;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda210 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i21);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda210.f$0 = stateInitFlatMap10;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda210.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda210);
        fullMobileConnectionRepositoryKairos.dataConnectionState = stateInitFlatMap10;
        StateInit stateInitFlatMap11 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i21) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        final int i22 = 4;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda211 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i22);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda211.f$0 = stateInitFlatMap11;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda211.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda211);
        fullMobileConnectionRepositoryKairos.dataActivityDirection = stateInitFlatMap11;
        StateInit stateInitFlatMap12 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i22) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        final int i23 = 5;
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda212 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i23);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda212.f$0 = stateInitFlatMap12;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda212.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda212);
        fullMobileConnectionRepositoryKairos.carrierNetworkChangeActive = stateInitFlatMap12;
        StateInit stateInitFlatMap13 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i23) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda213 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i7);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda213.f$0 = stateInitFlatMap13;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda213.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda213);
        fullMobileConnectionRepositoryKairos.resolvedNetworkType = stateInitFlatMap13;
        final int i24 = 7;
        StateInit stateInitFlatMap14 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i24) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda214 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i24);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda214.f$0 = stateInitFlatMap14;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda214.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda214);
        fullMobileConnectionRepositoryKairos.dataEnabled = stateInitFlatMap14;
        final int i25 = 8;
        StateInit stateInitFlatMap15 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i25) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda215 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i25);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda215.f$0 = stateInitFlatMap15;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda215.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda215);
        fullMobileConnectionRepositoryKairos.inflateSignalStrength = stateInitFlatMap15;
        final int i26 = 9;
        StateInit stateInitFlatMap16 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i26) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda216 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i26);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda216.f$0 = stateInitFlatMap16;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda216.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda216);
        fullMobileConnectionRepositoryKairos.allowNetworkSliceIndicator = stateInitFlatMap16;
        final int i27 = 10;
        fullMobileConnectionRepositoryKairos.numberOfLevels = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i27) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        final int i28 = 11;
        StateInit stateInitFlatMap17 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i28) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda217 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i27);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda217.f$0 = stateInitFlatMap17;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda217.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda217);
        fullMobileConnectionRepositoryKairos.networkName = stateInitFlatMap17;
        StateInit stateInitFlatMap18 = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i10) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2 fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda218 = new FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda2(i28);
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda218.f$0 = stateInitFlatMap18;
        fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda218.f$1 = fullMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.onActivated(fullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda218);
        fullMobileConnectionRepositoryKairos.carrierName = stateInitFlatMap18;
        fullMobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i13) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        fullMobileConnectionRepositoryKairos.hasPrioritizedNetworkCapabilities = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i15) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        fullMobileConnectionRepositoryKairos.isInEcmMode = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) obj3;
                switch (i17) {
                    case 0:
                        return mobileConnectionRepositoryKairos.isInService();
                    case 1:
                        return mobileConnectionRepositoryKairos.getSatelliteLevel();
                    case 2:
                        return mobileConnectionRepositoryKairos.getDataConnectionState();
                    case 3:
                        return mobileConnectionRepositoryKairos.getDataActivityDirection();
                    case 4:
                        return mobileConnectionRepositoryKairos.getCarrierNetworkChangeActive();
                    case 5:
                        return mobileConnectionRepositoryKairos.getResolvedNetworkType();
                    case 6:
                        return mobileConnectionRepositoryKairos.getCarrierId();
                    case 7:
                        return mobileConnectionRepositoryKairos.getDataEnabled();
                    case 8:
                        return mobileConnectionRepositoryKairos.getInflateSignalStrength();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionRepositoryKairos.getAllowNetworkSliceIndicator();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionRepositoryKairos.getNumberOfLevels();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionRepositoryKairos.getNetworkName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionRepositoryKairos.getCarrierName();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionRepositoryKairos.getCdmaRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileConnectionRepositoryKairos.isAllowedDuringAirplaneMode();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileConnectionRepositoryKairos.getHasPrioritizedNetworkCapabilities();
                    case 16:
                        return mobileConnectionRepositoryKairos.isInEcmMode();
                    case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                        return mobileConnectionRepositoryKairos.isEmergencyOnly();
                    case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                        return mobileConnectionRepositoryKairos.isNonTerrestrial();
                    case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                        return mobileConnectionRepositoryKairos.isRoaming();
                    case 20:
                        return mobileConnectionRepositoryKairos.getOperatorAlphaShort();
                    case 21:
                        return mobileConnectionRepositoryKairos.isGsm();
                    case 22:
                        return mobileConnectionRepositoryKairos.getCdmaLevel();
                    default:
                        return mobileConnectionRepositoryKairos.getPrimaryLevel();
                }
            }
        });
        VarHandle.storeStoreFence();
        fullMobileConnectionRepositoryKairos.activate(buildScope);
        return fullMobileConnectionRepositoryKairos;
    }
}
