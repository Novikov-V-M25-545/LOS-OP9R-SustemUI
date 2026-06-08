package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import android.content.Context;
import com.android.settingslib.mobile.MobileMappings;
import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosActivatableKt;
import com.android.systemui.KairosBuilderImpl;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.ToColdFlowKt;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryKairosAdapter;
import com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileConnectionsRepositoryKairosAdapter implements MobileConnectionsRepository, KairosActivatable {
    public final /* synthetic */ KairosBuilderImpl $$delegate_0;
    public final ReadonlyStateFlow activeMobileDataRepository;
    public final ReadonlyStateFlow activeMobileDataSubscriptionId;
    public final Flow activeSubChangedInGroupEvent;
    public final ReadonlyStateFlow defaultConnectionIsValidated;
    public final ReadonlyStateFlow defaultDataSubId;
    public final ReadonlyStateFlow defaultDataSubRatConfig;
    public final Flow defaultMobileIconGroup;
    public final Flow defaultMobileIconMapping;
    public final Flow hasCarrierMergedConnection;
    public final ReadonlyStateFlow isAnySimSecure;
    public final ReadonlyStateFlow isDeviceEmergencyCallCapable;
    public final KairosNetwork kairosNetwork;
    public final MobileConnectionsRepositoryKairos kairosRepo;
    public final ReadonlyStateFlow mobileIsDefault;
    public final ReadonlyStateFlow reposBySubId;
    public final ReadonlyStateFlow subscriptions;

    public MobileConnectionsRepositoryKairosAdapter(MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos, KairosNetwork kairosNetwork, CoroutineScope coroutineScope, ConnectivityRepositoryImpl connectivityRepositoryImpl, Context context) {
        KairosBuilderImpl kairosBuilderImplKairosBuilder = KairosActivatableKt.kairosBuilder();
        this.$$delegate_0 = kairosBuilderImplKairosBuilder;
        this.kairosRepo = mobileConnectionsRepositoryKairos;
        this.kairosNetwork = kairosNetwork;
        this.subscriptions = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(StateKt.map(mobileConnectionsRepositoryKairos.getSubscriptions(), new MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda1(0)), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.subscriptions")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), EmptyList.INSTANCE);
        this.activeMobileDataSubscriptionId = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.activeMobileDataSubscriptionId")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0 mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0 = new MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0(1);
        mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Incremental incrementalBuildIncremental = kairosBuilderImplKairosBuilder.buildIncremental(mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0);
        Flow coldConflatedFlow = ToColdFlowKt.toColdConflatedFlow(incrementalBuildIncremental, kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.reposBySubId"));
        Map mapEmptyMap = MapsKt.emptyMap();
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.reposBySubId = FlowKt.stateIn(coldConflatedFlow, coroutineScope, startedEagerly, mapEmptyMap);
        this.activeMobileDataRepository = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(CombineKt.combine(mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId(), incrementalBuildIncremental, new MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda3()), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.activeMobileDataRepository")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        this.activeSubChangedInGroupEvent = ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.activeSubChangedInGroupEvent"));
        this.defaultDataSubId = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getDefaultDataSubId(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.defaultDataSubId")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        this.mobileIsDefault = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getMobileIsDefault(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.mobileIsDefault")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(((DefaultConnectionModel) connectivityRepositoryImpl.defaultConnections.$$delegate_0.getValue()).mobile.isDefault));
        this.hasCarrierMergedConnection = ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.hasCarrierMergedConnection"));
        this.defaultConnectionIsValidated = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.defaultConnectionIsValidated")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(((DefaultConnectionModel) connectivityRepositoryImpl.defaultConnections.$$delegate_0.getValue()).isValidated));
        this.defaultDataSubRatConfig = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.defaultDataSubRatConfig")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), MobileMappings.Config.readConfig(context));
        this.defaultMobileIconMapping = ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.defaultMobileIconMapping"));
        this.defaultMobileIconGroup = ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.defaultMobileIconGroup"));
        Flow coldConflatedFlow2 = ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.isDeviceEmergencyCallCapable"));
        Boolean bool = Boolean.FALSE;
        this.isDeviceEmergencyCallCapable = FlowKt.stateIn(coldConflatedFlow2, coroutineScope, startedEagerly, bool);
        this.isAnySimSecure = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos.isAnySimSecure(), kairosNetwork, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.isAnySimSecure")), coroutineScope, startedEagerly, bool);
    }

    @Override // com.android.systemui.KairosActivatable
    public final void activate(BuildScope buildScope) {
        this.$$delegate_0.activate(buildScope);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final StateFlow getActiveMobileDataRepository() {
        return this.activeMobileDataRepository;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final StateFlow getActiveMobileDataSubscriptionId() {
        return this.activeMobileDataSubscriptionId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final Flow getActiveSubChangedInGroupEvent() {
        return this.activeSubChangedInGroupEvent;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final StateFlow getDefaultConnectionIsValidated() {
        return this.defaultConnectionIsValidated;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final StateFlow getDefaultDataSubId() {
        return this.defaultDataSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final StateFlow getDefaultDataSubRatConfig() {
        return this.defaultDataSubRatConfig;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final Flow getDefaultMobileIconGroup() {
        return this.defaultMobileIconGroup;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final Flow getDefaultMobileIconMapping() {
        return this.defaultMobileIconMapping;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final Flow getHasCarrierMergedConnection() {
        return this.hasCarrierMergedConnection;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final boolean getIsAnySimSecure() {
        return ((Boolean) this.isAnySimSecure.$$delegate_0.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final StateFlow getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final MobileConnectionRepository getRepoForSubId(int i) {
        MobileConnectionRepositoryKairosAdapter mobileConnectionRepositoryKairosAdapter = (MobileConnectionRepositoryKairosAdapter) ((Map) this.reposBySubId.$$delegate_0.getValue()).get(Integer.valueOf(i));
        if (mobileConnectionRepositoryKairosAdapter != null) {
            return mobileConnectionRepositoryKairosAdapter;
        }
        throw new IllegalStateException(("Unknown subscription id: " + i).toString());
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final StateFlow getSubscriptions() {
        return this.subscriptions;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final Flow isAnySimSecure() {
        return this.isAnySimSecure;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final StateFlow isDeviceEmergencyCallCapable() {
        return this.isDeviceEmergencyCallCapable;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final Object isInEcmMode(Continuation continuation) {
        MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0 mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0 = new MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0(0);
        mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return this.kairosNetwork.transact(continuation, mobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0);
    }
}
