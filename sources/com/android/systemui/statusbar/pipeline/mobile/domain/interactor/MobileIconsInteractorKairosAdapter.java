package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import android.content.Context;
import com.android.app.viewcapture.data.ViewNode;
import com.android.settingslib.mobile.MobileMappings;
import com.android.settingslib.mobile.TelephonyIcons;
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
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.impl.TableLogBufferFactoryImpl;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileIconsInteractorKairosAdapter implements MobileIconsInteractor, KairosActivatable {
    public final /* synthetic */ KairosBuilderImpl $$delegate_0;
    public final ReadonlyStateFlow activeDataIconInteractor;
    public final Flow filteredSubscriptions;
    public final ReadonlyStateFlow icons;
    public final ReadonlyStateFlow interactorsBySubId;
    public final ReadonlyStateFlow isSingleCarrier;
    public final ReadonlyStateFlow isStackable;
    public final MobileIconsInteractorKairosImpl kairosInteractor;
    public final TableLogBufferFactoryImpl logFactory;
    public final MobileConnectionsRepository repo;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements MobileIconInteractor {
        public /* synthetic */ int $subId;
        public Flow activity;
        public Flow alwaysShowDataRatIcon;
        public Flow carrierName;
        public Flow carrierNetworkChangeActive;
        public Flow isAllowedDuringAirplaneMode;
        public Flow isDataConnected;
        public Flow isDataEnabled;
        public Flow isEmergencyOnly;
        public Flow isForceHidden;
        public Flow isInService;
        public Flow isNonTerrestrial;
        public Flow isRoaming;
        public Flow isSingleCarrier;
        public Flow mobileIsDefault;
        public Flow networkName;
        public Flow networkTypeIconGroup;
        public Flow showSliceAttribution;
        public Flow signalLevelIcon;
        public int subscriptionId;
        public TableLogBuffer tableLogBuffer;
        public /* synthetic */ MobileIconsInteractorKairosAdapter this$0;

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow getActivity() {
            return this.activity;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow getAlwaysShowDataRatIcon() {
            return this.alwaysShowDataRatIcon;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow getCarrierName() {
            return this.carrierName;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow getCarrierNetworkChangeActive() {
            return this.carrierNetworkChangeActive;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow getMobileIsDefault() {
            return this.mobileIsDefault;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow getNetworkName() {
            return this.networkName;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow getNetworkTypeIconGroup() {
            return this.networkTypeIconGroup;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow getShowSliceAttribution() {
            return this.showSliceAttribution;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow getSignalLevelIcon() {
            return this.signalLevelIcon;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final int getSubscriptionId() {
            return this.subscriptionId;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final TableLogBuffer getTableLogBuffer() {
            return this.tableLogBuffer;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow isAllowedDuringAirplaneMode() {
            return this.isAllowedDuringAirplaneMode;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow isDataConnected() {
            return this.isDataConnected;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow isDataEnabled() {
            return this.isDataEnabled;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow isEmergencyOnly() {
            return this.isEmergencyOnly;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow isForceHidden() {
            return this.isForceHidden;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow isInService() {
            return this.isInService;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow isNonTerrestrial() {
            return this.isNonTerrestrial;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow isRoaming() {
            return this.isRoaming;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow isSingleCarrier() {
            return this.isSingleCarrier;
        }

        public final Flow latest(Function1 function1) {
            return LatestConflatedKt.flatMapLatestConflated(this.this$0.interactorsBySubId, new MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$latest$1(this.$subId, function1, null));
        }
    }

    public MobileIconsInteractorKairosAdapter(MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl, MobileConnectionsRepository mobileConnectionsRepository, MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos, KairosNetwork kairosNetwork, CoroutineScope coroutineScope, Context context, TableLogBufferFactoryImpl tableLogBufferFactoryImpl) {
        KairosBuilderImpl kairosBuilderImplKairosBuilder = KairosActivatableKt.kairosBuilder();
        this.$$delegate_0 = kairosBuilderImplKairosBuilder;
        this.kairosInteractor = mobileIconsInteractorKairosImpl;
        this.repo = mobileConnectionsRepository;
        this.logFactory = tableLogBufferFactoryImpl;
        int i = 0;
        MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda0 mobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda0 = new MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda0(i);
        mobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Incremental incrementalBuildIncremental = kairosBuilderImplKairosBuilder.buildIncremental(mobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda0);
        this.interactorsBySubId = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(incrementalBuildIncremental, kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.interactorsBySubId")), coroutineScope, SharingStarted.Companion.Eagerly, MapsKt.emptyMap());
        FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairosImpl.mobileIsDefault, kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.mobileIsDefault")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), mobileConnectionsRepository.getMobileIsDefault().getValue());
        this.filteredSubscriptions = ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairosImpl.filteredSubscriptions, kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.filteredSubscriptions"));
        this.icons = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(StateKt.map(incrementalBuildIncremental, new MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda1(i)), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.icons")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), EmptyList.INSTANCE);
        Flow coldConflatedFlow = ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairosImpl.isStackable, kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.isStackable"));
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        Boolean bool = Boolean.FALSE;
        this.isStackable = FlowKt.stateIn(coldConflatedFlow, coroutineScope, startedWhileSubscribedWhileSubscribed, bool);
        FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairosImpl.activeDataConnectionHasDataEnabled, kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.activeDataConnectionHasDataEnabled")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.activeDataIconInteractor = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(CombineKt.combine(mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId(), incrementalBuildIncremental, new MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda2()), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.activeDataIconInteractor")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairosImpl.alwaysShowDataRatIcon, kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.alwaysShowDataRatIcon")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairosImpl.alwaysUseCdmaLevel, kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.alwaysUseCdmaLevel")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.isSingleCarrier = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairosImpl.isSingleCarrier, kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.isSingleCarrier")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos2 = mobileIconsInteractorKairosImpl.mobileConnectionsRepo;
        FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos2.getDefaultMobileIconMapping(), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.defaultMobileIconMapping")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), MapsKt.emptyMap());
        FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileConnectionsRepositoryKairos2.getDefaultMobileIconGroup(), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.defaultMobileIconGroup")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), !MobileMappings.Config.readConfig(context).showAtLeast3G ? TelephonyIcons.G : TelephonyIcons.THREE_G);
        FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairosImpl.isDefaultConnectionFailed, kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.isDefaultConnectionFailed")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairosImpl.isForceHidden, kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.isForceHidden")), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
    }

    @Override // com.android.systemui.KairosActivatable
    public final void activate(BuildScope buildScope) {
        this.$$delegate_0.activate(buildScope);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final StateFlow getActiveDataIconInteractor() {
        return this.activeDataIconInteractor;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final StateFlow getActiveMobileDataSubscriptionId() {
        return this.repo.getActiveMobileDataSubscriptionId();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final StateFlow getDefaultDataSubId$1() {
        return this.repo.getDefaultDataSubId();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final Flow getFilteredSubscriptions() {
        return this.filteredSubscriptions;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final StateFlow getIcons() {
        return this.icons;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final MobileIconInteractor getMobileConnectionInteractorForSubId(int i) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$subId = i;
        anonymousClass1.this$0 = this;
        anonymousClass1.subscriptionId = i;
        anonymousClass1.tableLogBuffer = this.logFactory.getOrCreate(100, "MobileConnectionLog[" + i + "]");
        final int i2 = 0;
        anonymousClass1.activity = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i2) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        final int i3 = 17;
        anonymousClass1.mobileIsDefault = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i3) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        final int i4 = 1;
        anonymousClass1.isDataConnected = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i4) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        final int i5 = 2;
        anonymousClass1.isInService = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i5) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        final int i6 = 3;
        anonymousClass1.isEmergencyOnly = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i6) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        final int i7 = 4;
        anonymousClass1.isDataEnabled = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i7) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        final int i8 = 5;
        anonymousClass1.alwaysShowDataRatIcon = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i8) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        final int i9 = 6;
        anonymousClass1.signalLevelIcon = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i9) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        final int i10 = 7;
        anonymousClass1.networkTypeIconGroup = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i10) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        final int i11 = 8;
        anonymousClass1.showSliceAttribution = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i11) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        final int i12 = 9;
        anonymousClass1.isNonTerrestrial = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i12) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        final int i13 = 10;
        anonymousClass1.networkName = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i13) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        final int i14 = 11;
        anonymousClass1.carrierName = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i14) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        final int i15 = 12;
        anonymousClass1.isSingleCarrier = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i15) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        final int i16 = 13;
        anonymousClass1.isRoaming = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i16) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        final int i17 = 14;
        anonymousClass1.isForceHidden = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i17) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        final int i18 = 15;
        anonymousClass1.isAllowedDuringAirplaneMode = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i18) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        final int i19 = 16;
        anonymousClass1.carrierNetworkChangeActive = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i19) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.isDataConnected();
                    case 2:
                        return mobileIconInteractor.isInService();
                    case 3:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 4:
                        return mobileIconInteractor.isDataEnabled();
                    case 5:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                    case 6:
                        return mobileIconInteractor.getSignalLevelIcon();
                    case 7:
                        return mobileIconInteractor.getNetworkTypeIconGroup();
                    case 8:
                        return mobileIconInteractor.getShowSliceAttribution();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileIconInteractor.isNonTerrestrial();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileIconInteractor.getNetworkName();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileIconInteractor.getCarrierName();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileIconInteractor.isSingleCarrier();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileIconInteractor.isRoaming();
                    case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                        return mobileIconInteractor.isForceHidden();
                    case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                        return mobileIconInteractor.isAllowedDuringAirplaneMode();
                    case 16:
                        return mobileIconInteractor.getCarrierNetworkChangeActive();
                    default:
                        return mobileIconInteractor.getMobileIsDefault();
                }
            }
        });
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final StateFlow isDeviceInEmergencyCallsOnlyMode() {
        return this.repo.isDeviceEmergencyCallCapable();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final StateFlow isSingleCarrier() {
        return this.isSingleCarrier;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final Flow isStackable() {
        return this.isStackable;
    }
}
