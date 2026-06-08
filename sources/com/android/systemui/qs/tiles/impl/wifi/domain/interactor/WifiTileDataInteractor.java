package com.android.systemui.qs.tiles.impl.wifi.domain.interactor;

import android.content.Context;
import android.os.UserHandle;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.impl.wifi.domain.model.WifiTileModel;
import com.android.systemui.statusbar.connectivity.WifiIcons;
import com.android.systemui.statusbar.connectivity.ui.MobileContextProvider;
import com.android.systemui.statusbar.pipeline.airplane.data.repository.impl.AirplaneModeRepositoryImpl;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.statusbar.pipeline.shared.ui.model.WifiToggleState;
import com.android.systemui.statusbar.pipeline.wifi.domain.interactor.WifiInteractorImpl;
import com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiTileIconModel;
import com.android.wm.shell.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiTileDataInteractor implements QSTileDataInteractor {
    public final ConnectivityRepositoryImpl connectivityRepository;
    public final Context context;
    public final ChannelFlowTransformLatest mobileDataContentName;
    public final ChannelFlowTransformLatest mobileDescriptionFlow;
    public final ReadonlyStateFlow notConnectedDescriptionFlow;
    public final ChannelFlowTransformLatest wifiIconFlow;
    public final WifiInteractorImpl wifiInteractor;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.wifi.domain.interactor.WifiTileDataInteractor$tileData$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function6 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        /* synthetic */ Object L$3;
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(6, continuation);
        }

        @Override // kotlin.jvm.functions.Function6
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
            AnonymousClass1 anonymousClass1 = WifiTileDataInteractor.this.new AnonymousClass1((Continuation) obj6);
            anonymousClass1.L$0 = (DefaultConnectionModel) obj;
            anonymousClass1.L$1 = (WifiToggleState) obj2;
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.L$2 = (WifiTileModel) obj4;
            anonymousClass1.L$3 = (CharSequence) obj5;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DefaultConnectionModel defaultConnectionModel = (DefaultConnectionModel) this.L$0;
            WifiToggleState wifiToggleState = (WifiToggleState) this.L$1;
            boolean z = this.Z$0;
            WifiTileModel wifiTileModel = (WifiTileModel) this.L$2;
            CharSequence charSequence = (CharSequence) this.L$3;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (defaultConnectionModel.ethernet.isDefault) {
                return defaultConnectionModel.isValidated ? new WifiTileModel.Active(new WifiTileIconModel(R.drawable.stat_sys_ethernet_fully), WifiTileDataInteractor.this.context.getString(R.string.accessibility_ethernet_connected)) : new WifiTileModel.Active(new WifiTileIconModel(R.drawable.stat_sys_ethernet), WifiTileDataInteractor.this.context.getString(R.string.accessibility_ethernet_connected));
            }
            if (wifiToggleState == WifiToggleState.Pausing) {
                return new WifiTileModel.Inactive(new WifiTileIconModel(WifiIcons.WIFI_NO_SIGNAL), charSequence);
            }
            if (wifiToggleState == WifiToggleState.Scanning) {
                return new WifiTileModel.Active(new WifiTileIconModel(WifiIcons.WIFI_NO_SIGNAL), WifiTileDataInteractor.this.context.getString(R.string.quick_settings_scanning_for_wifi));
            }
            if (defaultConnectionModel.wifi.isDefault) {
                return new WifiTileModel.Active(wifiTileModel.getIcon(), wifiTileModel.getSecondaryLabel());
            }
            return new WifiTileModel.Inactive(new WifiTileIconModel(z ? WifiIcons.WIFI_NO_SIGNAL : R.drawable.ic_signal_wifi_off), charSequence);
        }
    }

    public WifiTileDataInteractor(Context context, CoroutineScope coroutineScope, AirplaneModeRepositoryImpl airplaneModeRepositoryImpl, ConnectivityRepositoryImpl connectivityRepositoryImpl, MobileIconsInteractor mobileIconsInteractor, MobileContextProvider mobileContextProvider, WifiInteractorImpl wifiInteractorImpl) {
        this.context = context;
        this.connectivityRepository = connectivityRepositoryImpl;
        this.wifiInteractor = wifiInteractorImpl;
        this.wifiIconFlow = FlowKt.transformLatest(wifiInteractorImpl.wifiNetwork, new WifiTileDataInteractor$special$$inlined$flatMapLatest$1(this, null));
        this.mobileDataContentName = FlowKt.transformLatest(mobileIconsInteractor.getActiveDataIconInteractor(), new WifiTileDataInteractor$special$$inlined$flatMapLatest$2(null, mobileContextProvider, this));
        this.mobileDescriptionFlow = FlowKt.transformLatest(mobileIconsInteractor.getActiveDataIconInteractor(), new WifiTileDataInteractor$special$$inlined$flatMapLatest$3(this, null));
        this.notConnectedDescriptionFlow = FlowKt.stateIn(FlowKt.flowCombine(wifiInteractorImpl.areNetworksAvailable, airplaneModeRepositoryImpl.isAirplaneMode, new WifiTileDataInteractor$notConnectedDescriptionFlow$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), context.getString(R.string.quick_settings_networks_unavailable));
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public final Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.TRUE);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public final Flow tileData(UserHandle userHandle, ReadonlyStateFlow readonlyStateFlow) {
        return tileData();
    }

    public final Flow tileData() {
        ReadonlyStateFlow readonlyStateFlow = this.connectivityRepository.defaultConnections;
        WifiInteractorImpl wifiInteractorImpl = this.wifiInteractor;
        return FlowKt.combine(readonlyStateFlow, wifiInteractorImpl.wifiToggleState, wifiInteractorImpl.isEnabled, this.wifiIconFlow, this.mobileDescriptionFlow, new AnonymousClass1(null));
    }
}
