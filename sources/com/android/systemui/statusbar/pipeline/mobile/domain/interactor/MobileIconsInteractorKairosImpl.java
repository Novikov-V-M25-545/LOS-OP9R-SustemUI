package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import android.content.Context;
import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosActivatableKt;
import com.android.systemui.KairosBuilderImpl;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.statusbar.policy.data.repository.UserSetupRepositoryImpl;
import com.android.systemui.util.CarrierConfigTracker;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileIconsInteractorKairosImpl implements KairosActivatable {
    public final /* synthetic */ KairosBuilderImpl $$delegate_0;
    public final StateInit activeDataConnectionHasDataEnabled;
    public final StateInit activeDataIconInteractor;
    public final StateInit alwaysShowDataRatIcon;
    public final StateInit alwaysUseCdmaLevel;
    public final CarrierConfigTracker carrierConfigTracker;
    public final Context context;
    public final FeatureFlagsClassicDebug featureFlagsClassic;
    public final State filteredSubscriptions;
    public final Incremental icons;
    public final StateInit isDefaultConnectionFailed;
    public final State isForceHidden;
    public final StateInit isSingleCarrier;
    public final StateInit isStackable;
    public final MobileConnectionsRepositoryKairos mobileConnectionsRepo;
    public final StateInit mobileIsDefault;
    public final StateInit subscriptionsBasedFilteredSubs;
    public final TableLogBuffer tableLogger;

    public MobileIconsInteractorKairosImpl(MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos, CarrierConfigTracker carrierConfigTracker, TableLogBuffer tableLogBuffer, ConnectivityRepositoryImpl connectivityRepositoryImpl, UserSetupRepositoryImpl userSetupRepositoryImpl, Context context, FeatureFlagsClassicDebug featureFlagsClassicDebug) {
        KairosBuilderImpl kairosBuilderImplKairosBuilder = KairosActivatableKt.kairosBuilder();
        this.$$delegate_0 = kairosBuilderImplKairosBuilder;
        this.mobileConnectionsRepo = mobileConnectionsRepositoryKairos;
        this.carrierConfigTracker = carrierConfigTracker;
        this.tableLogger = tableLogBuffer;
        this.context = context;
        this.featureFlagsClassic = featureFlagsClassicDebug;
        final int i = 0;
        StateInit stateInitCombine = CombineKt.combine(mobileConnectionsRepositoryKairos.getMobileIsDefault(), mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection(), new Function3() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i) {
                    case 0:
                        return Boolean.valueOf(((Boolean) obj2).booleanValue() || ((Boolean) obj3).booleanValue());
                    default:
                        Integer num = (Integer) obj2;
                        Map map = (Map) obj3;
                        if (num != null) {
                            return (MobileIconInteractorKairosImpl) map.get(num);
                        }
                        return null;
                }
            }
        });
        int i2 = 2;
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda3 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda3 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda3(i2);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda3.f$0 = stateInitCombine;
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda3.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda3);
        this.mobileIsDefault = stateInitCombine;
        this.activeDataConnectionHasDataEnabled = StateKt.flatMap(mobileConnectionsRepositoryKairos.getActiveMobileDataRepository(), new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(8));
        State subscriptions = mobileConnectionsRepositoryKairos.getSubscriptions();
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10(i);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10.f$0 = this;
        VarHandle.storeStoreFence();
        this.subscriptionsBasedFilteredSubs = StateKt.map(subscriptions, mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10);
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11(i);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11.f$0 = this;
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11.f$1 = connectivityRepositoryImpl;
        VarHandle.storeStoreFence();
        State stateBuildState = kairosBuilderImplKairosBuilder.buildState(mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11);
        this.filteredSubscriptions = stateBuildState;
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12(i);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        Incremental incrementalBuildIncremental = kairosBuilderImplKairosBuilder.buildIncremental(mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12);
        this.icons = incrementalBuildIncremental;
        this.isStackable = StateKt.flatMap(incrementalBuildIncremental, new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(i2));
        final int i3 = 1;
        this.activeDataIconInteractor = CombineKt.combine(mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId(), incrementalBuildIncremental, new Function3() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i3) {
                    case 0:
                        return Boolean.valueOf(((Boolean) obj2).booleanValue() || ((Boolean) obj3).booleanValue());
                    default:
                        Integer num = (Integer) obj2;
                        Map map = (Map) obj3;
                        if (num != null) {
                            return (MobileIconInteractorKairosImpl) map.get(num);
                        }
                        return null;
                }
            }
        });
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda122 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12(i3);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda122.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState2 = kairosBuilderImplKairosBuilder.buildState(mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda122);
        this.alwaysShowDataRatIcon = StateKt.map(mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig(), new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(3));
        this.alwaysUseCdmaLevel = StateKt.map(mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig(), new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(i));
        StateInit map = StateKt.map(stateBuildState, new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(7));
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda3 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda32 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda3(i);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda32.f$0 = map;
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda32.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda32);
        this.isSingleCarrier = map;
        StateInit stateInitCombine2 = CombineKt.combine(stateInitCombine, mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated(), stateBuildState2, new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda4());
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda3 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda33 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda3(i3);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda33.f$0 = stateInitCombine2;
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda33.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda33);
        this.isDefaultConnectionFailed = stateInitCombine2;
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda6 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda6 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda6(i);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda6.f$0 = userSetupRepositoryImpl;
        VarHandle.storeStoreFence();
        this.$$delegate_0.buildState(mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda6);
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda6 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda62 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda6(i3);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda62.f$0 = connectivityRepositoryImpl;
        VarHandle.storeStoreFence();
        this.isForceHidden = kairosBuilderImplKairosBuilder.buildState(mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda62);
    }

    @Override // com.android.systemui.KairosActivatable
    public final void activate(BuildScope buildScope) {
        this.$$delegate_0.activate(buildScope);
    }

    public final void onActivated(Function1 function1) {
        this.$$delegate_0.onActivated(function1);
    }
}
