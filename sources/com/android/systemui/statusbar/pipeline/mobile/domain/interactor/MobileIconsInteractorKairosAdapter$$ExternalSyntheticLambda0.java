package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.KairosActivatable;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt$toStateFlow$2;
import com.android.systemui.kairos.IncrementalKt;
import com.android.systemui.kairos.LocalNetwork;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.ToColdFlowKt;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.TableLogBuffer;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KairosActivatable f$0;

    public /* synthetic */ MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        int i2 = 1;
        KairosActivatable kairosActivatable = this.f$0;
        switch (i) {
            case 0:
                return BuildScope.applyLatestSpecForKey$default((BuildScope) obj, IncrementalKt.mapValues(((MobileIconsInteractorKairosAdapter) kairosActivatable).kairosInteractor.icons, new MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda1(i2)), TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.interactorsBySubIdK"));
            default:
                MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl = (MobileIconInteractorKairosImpl) kairosActivatable;
                int subscriptionId = mobileIconInteractorKairosImpl.getSubscriptionId();
                TableLogBuffer tableLogBuffer = mobileIconInteractorKairosImpl.getTableLogBuffer();
                State activity = mobileIconInteractorKairosImpl.getActivity();
                BuildScopeImpl buildScopeImpl = (BuildScopeImpl) ((BuildScope) obj);
                LocalNetwork localNetwork = (LocalNetwork) buildScopeImpl.kairosNetwork$delegate.getValue();
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(0);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                boolean z = TaggingKt.TaggingEnabled;
                Flow coldConflatedFlow = ToColdFlowKt.toColdConflatedFlow(activity, localNetwork, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0));
                State mobileIsDefault = mobileIconInteractorKairosImpl.getMobileIsDefault();
                Lazy lazy = buildScopeImpl.kairosNetwork$delegate;
                LocalNetwork localNetwork2 = (LocalNetwork) lazy.getValue();
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda02 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(17);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda02.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                Flow coldConflatedFlow2 = ToColdFlowKt.toColdConflatedFlow(mobileIsDefault, localNetwork2, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda02));
                StateInit stateInitIsDataConnected = mobileIconInteractorKairosImpl.isDataConnected();
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda03 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(1);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda03.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                BuildScopeKt$toStateFlow$2 stateFlow = buildScopeImpl.toStateFlow(stateInitIsDataConnected, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda03));
                State stateIsInService = mobileIconInteractorKairosImpl.connectionRepository.isInService();
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda04 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(2);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda04.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                BuildScopeKt$toStateFlow$2 stateFlow2 = buildScopeImpl.toStateFlow(stateIsInService, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda04));
                State stateIsEmergencyOnly = mobileIconInteractorKairosImpl.connectionRepository.isEmergencyOnly();
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda05 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(3);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda05.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                BuildScopeKt$toStateFlow$2 stateFlow3 = buildScopeImpl.toStateFlow(stateIsEmergencyOnly, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda05));
                State stateIsDataEnabled = mobileIconInteractorKairosImpl.isDataEnabled();
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda06 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(4);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda06.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                BuildScopeKt$toStateFlow$2 stateFlow4 = buildScopeImpl.toStateFlow(stateIsDataEnabled, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda06));
                State alwaysShowDataRatIcon = mobileIconInteractorKairosImpl.getAlwaysShowDataRatIcon();
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda07 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(5);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda07.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                BuildScopeKt$toStateFlow$2 stateFlow5 = buildScopeImpl.toStateFlow(alwaysShowDataRatIcon, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda07));
                StateInit signalLevelIcon = mobileIconInteractorKairosImpl.getSignalLevelIcon();
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda08 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(6);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda08.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                BuildScopeKt$toStateFlow$2 stateFlow6 = buildScopeImpl.toStateFlow(signalLevelIcon, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda08));
                StateInit networkTypeIconGroup = mobileIconInteractorKairosImpl.getNetworkTypeIconGroup();
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda09 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(7);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda09.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                BuildScopeKt$toStateFlow$2 stateFlow7 = buildScopeImpl.toStateFlow(networkTypeIconGroup, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda09));
                StateInit showSliceAttribution = mobileIconInteractorKairosImpl.getShowSliceAttribution();
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda010 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(8);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda010.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                BuildScopeKt$toStateFlow$2 stateFlow8 = buildScopeImpl.toStateFlow(showSliceAttribution, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda010));
                State stateIsNonTerrestrial = mobileIconInteractorKairosImpl.isNonTerrestrial();
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda011 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(9);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda011.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                BuildScopeKt$toStateFlow$2 stateFlow9 = buildScopeImpl.toStateFlow(stateIsNonTerrestrial, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda011));
                State networkName = mobileIconInteractorKairosImpl.getNetworkName();
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda012 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(10);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda012.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                BuildScopeKt$toStateFlow$2 stateFlow10 = buildScopeImpl.toStateFlow(networkName, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda012));
                StateInit stateInit = mobileIconInteractorKairosImpl.carrierName;
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda013 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(11);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda013.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                BuildScopeKt$toStateFlow$2 stateFlow11 = buildScopeImpl.toStateFlow(stateInit, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda013));
                StateInit stateInit2 = mobileIconInteractorKairosImpl.isSingleCarrier;
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda014 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(12);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda014.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                BuildScopeKt$toStateFlow$2 stateFlow12 = buildScopeImpl.toStateFlow(stateInit2, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda014));
                State stateIsRoaming = mobileIconInteractorKairosImpl.isRoaming();
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda015 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(13);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda015.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                BuildScopeKt$toStateFlow$2 stateFlow13 = buildScopeImpl.toStateFlow(stateIsRoaming, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda015));
                State stateIsForceHidden = mobileIconInteractorKairosImpl.isForceHidden();
                LocalNetwork localNetwork3 = (LocalNetwork) lazy.getValue();
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda016 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(14);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda016.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                Flow coldConflatedFlow3 = ToColdFlowKt.toColdConflatedFlow(stateIsForceHidden, localNetwork3, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda016));
                State stateIsAllowedDuringAirplaneMode = mobileIconInteractorKairosImpl.isAllowedDuringAirplaneMode();
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda017 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(15);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda017.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                BuildScopeKt$toStateFlow$2 stateFlow14 = buildScopeImpl.toStateFlow(stateIsAllowedDuringAirplaneMode, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda017));
                State carrierNetworkChangeActive = mobileIconInteractorKairosImpl.getCarrierNetworkChangeActive();
                MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0 mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda018 = new MobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda0(16);
                mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda018.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                BuildScopeKt$toStateFlow$2 stateFlow15 = buildScopeImpl.toStateFlow(carrierNetworkChangeActive, PartialNameTag.m2300boximpl(mobileIconInteractorKairosAdapterKt$$ExternalSyntheticLambda018));
                MobileIconInteractorKairosAdapter mobileIconInteractorKairosAdapter = new MobileIconInteractorKairosAdapter();
                mobileIconInteractorKairosAdapter.subscriptionId = subscriptionId;
                mobileIconInteractorKairosAdapter.tableLogBuffer = tableLogBuffer;
                mobileIconInteractorKairosAdapter.activity = coldConflatedFlow;
                mobileIconInteractorKairosAdapter.mobileIsDefault = coldConflatedFlow2;
                mobileIconInteractorKairosAdapter.isDataConnected = stateFlow;
                mobileIconInteractorKairosAdapter.isInService = stateFlow2;
                mobileIconInteractorKairosAdapter.isEmergencyOnly = stateFlow3;
                mobileIconInteractorKairosAdapter.isDataEnabled = stateFlow4;
                mobileIconInteractorKairosAdapter.alwaysShowDataRatIcon = stateFlow5;
                mobileIconInteractorKairosAdapter.signalLevelIcon = stateFlow6;
                mobileIconInteractorKairosAdapter.networkTypeIconGroup = stateFlow7;
                mobileIconInteractorKairosAdapter.showSliceAttribution = stateFlow8;
                mobileIconInteractorKairosAdapter.isNonTerrestrial = stateFlow9;
                mobileIconInteractorKairosAdapter.networkName = stateFlow10;
                mobileIconInteractorKairosAdapter.carrierName = stateFlow11;
                mobileIconInteractorKairosAdapter.isSingleCarrier = stateFlow12;
                mobileIconInteractorKairosAdapter.isRoaming = stateFlow13;
                mobileIconInteractorKairosAdapter.isForceHidden = coldConflatedFlow3;
                mobileIconInteractorKairosAdapter.isAllowedDuringAirplaneMode = stateFlow14;
                mobileIconInteractorKairosAdapter.carrierNetworkChangeActive = stateFlow15;
                VarHandle.storeStoreFence();
                return mobileIconInteractorKairosAdapter;
        }
    }
}
