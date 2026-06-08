package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.kairos.BuildScopeKt$toStateFlow$2;
import com.android.systemui.kairos.LocalNetwork;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileConnectionRepositoryKairosAdapter implements MobileConnectionRepository {
    public BuildScopeKt$toStateFlow$2 allowNetworkSliceIndicator;
    public BuildScopeKt$toStateFlow$2 carrierId;
    public BuildScopeKt$toStateFlow$2 carrierName;
    public BuildScopeKt$toStateFlow$2 carrierNetworkChangeActive;
    public BuildScopeKt$toStateFlow$2 cdmaLevel;
    public BuildScopeKt$toStateFlow$2 cdmaRoaming;
    public BuildScopeKt$toStateFlow$2 dataActivityDirection;
    public BuildScopeKt$toStateFlow$2 dataConnectionState;
    public BuildScopeKt$toStateFlow$2 dataEnabled;
    public BuildScopeKt$toStateFlow$2 hasPrioritizedNetworkCapabilities;
    public BuildScopeKt$toStateFlow$2 inflateSignalStrength;
    public BuildScopeKt$toStateFlow$2 isAllowedDuringAirplaneMode;
    public BuildScopeKt$toStateFlow$2 isEmergencyOnly;
    public BuildScopeKt$toStateFlow$2 isGsm;
    public MobileConnectionRepositoryKairosAdapterKt$MobileConnectionRepositoryKairosAdapter$24 isInEcmMode;
    public BuildScopeKt$toStateFlow$2 isInService;
    public BuildScopeKt$toStateFlow$2 isNonTerrestrial;
    public BuildScopeKt$toStateFlow$2 isRoaming;
    public BuildScopeKt$toStateFlow$2 networkName;
    public BuildScopeKt$toStateFlow$2 numberOfLevels;
    public BuildScopeKt$toStateFlow$2 operatorAlphaShort;
    public BuildScopeKt$toStateFlow$2 primaryLevel;
    public BuildScopeKt$toStateFlow$2 resolvedNetworkType;
    public BuildScopeKt$toStateFlow$2 satelliteLevel;
    public int subId;
    public TableLogBuffer tableLogBuffer;
    public MobileConnectionRepositoryKairos underlyingRepo;

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow getAllowNetworkSliceIndicator() {
        return this.allowNetworkSliceIndicator;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow getCarrierId() {
        return this.carrierId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow getCarrierName() {
        return this.carrierName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow getCarrierNetworkChangeActive() {
        return this.carrierNetworkChangeActive;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow getCdmaLevel() {
        return this.cdmaLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow getCdmaRoaming() {
        return this.cdmaRoaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow getDataActivityDirection() {
        return this.dataActivityDirection;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow getDataConnectionState() {
        return this.dataConnectionState;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow getDataEnabled() {
        return this.dataEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow getHasPrioritizedNetworkCapabilities() {
        return this.hasPrioritizedNetworkCapabilities;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow getInflateSignalStrength() {
        return this.inflateSignalStrength;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow getNetworkName() {
        return this.networkName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow getNumberOfLevels() {
        return this.numberOfLevels;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow getOperatorAlphaShort() {
        return this.operatorAlphaShort;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow getPrimaryLevel() {
        return this.primaryLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow getResolvedNetworkType() {
        return this.resolvedNetworkType;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow getSatelliteLevel() {
        return this.satelliteLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final int getSubId() {
        return this.subId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final TableLogBuffer getTableLogBuffer() {
        return this.tableLogBuffer;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow isAllowedDuringAirplaneMode() {
        return this.isAllowedDuringAirplaneMode;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow isEmergencyOnly() {
        return this.isEmergencyOnly;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow isGsm() {
        return this.isGsm;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final Object isInEcmMode(Continuation continuation) {
        MobileConnectionRepositoryKairosAdapterKt$MobileConnectionRepositoryKairosAdapter$24 mobileConnectionRepositoryKairosAdapterKt$MobileConnectionRepositoryKairosAdapter$24 = this.isInEcmMode;
        LocalNetwork localNetwork = (LocalNetwork) mobileConnectionRepositoryKairosAdapterKt$MobileConnectionRepositoryKairosAdapter$24.$this_MobileConnectionRepositoryKairosAdapter.kairosNetwork$delegate.getValue();
        MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = mobileConnectionRepositoryKairosAdapterKt$MobileConnectionRepositoryKairosAdapter$24.$kairosRepo;
        MobileConnectionRepositoryKairosAdapterKt$MobileConnectionRepositoryKairosAdapter$24$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosAdapterKt$MobileConnectionRepositoryKairosAdapter$24$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryKairosAdapterKt$MobileConnectionRepositoryKairosAdapter$24$$ExternalSyntheticLambda0();
        mobileConnectionRepositoryKairosAdapterKt$MobileConnectionRepositoryKairosAdapter$24$$ExternalSyntheticLambda0.f$0 = mobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        return localNetwork.transact(continuation, mobileConnectionRepositoryKairosAdapterKt$MobileConnectionRepositoryKairosAdapter$24$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow isInService() {
        return this.isInService;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow isNonTerrestrial() {
        return this.isNonTerrestrial;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final StateFlow isRoaming() {
        return this.isRoaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public final void setDataEnabled(boolean z) {
        this.underlyingRepo.setDataEnabled(z);
    }
}
