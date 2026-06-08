package com.android.systemui.statusbar.pipeline.wifi.data.repository.demo;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModel;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModelKt;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.model.FakeWifiEventModel;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DemoWifiRepository implements WifiRepository {
    public StateFlowImpl _isWifiDefault;
    public StateFlowImpl _isWifiEnabled;
    public StateFlowImpl _secondaryNetworks;
    public StateFlowImpl _wifiActivity;
    public StateFlowImpl _wifiNetwork;
    public StateFlowImpl _wifiScanResults;
    public StateFlowImpl _wifiToggleState;
    public DemoModeWifiDataSource dataSource;
    public Job demoCommandJob;
    public StateFlowImpl isWifiDefault;
    public StateFlowImpl isWifiEnabled;
    public CoroutineScope scope;
    public StateFlowImpl secondaryNetworks;
    public StateFlowImpl wifiActivity;
    public StateFlowImpl wifiNetwork;
    public StateFlowImpl wifiScanResults;
    public StateFlowImpl wifiToggleState;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.DemoWifiRepository$startProcessingCommands$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.DemoWifiRepository$startProcessingCommands$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C04401 implements FlowCollector {
            public /* synthetic */ DemoWifiRepository this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                FakeWifiEventModel fakeWifiEventModel = (FakeWifiEventModel) obj;
                DemoWifiRepository demoWifiRepository = this.this$0;
                StateFlowImpl stateFlowImpl = demoWifiRepository._wifiNetwork;
                StateFlowImpl stateFlowImpl2 = demoWifiRepository._wifiActivity;
                StateFlowImpl stateFlowImpl3 = demoWifiRepository._isWifiDefault;
                StateFlowImpl stateFlowImpl4 = demoWifiRepository._isWifiEnabled;
                if (fakeWifiEventModel instanceof FakeWifiEventModel.Wifi) {
                    FakeWifiEventModel.Wifi wifi = (FakeWifiEventModel.Wifi) fakeWifiEventModel;
                    Boolean bool = Boolean.TRUE;
                    stateFlowImpl4.getClass();
                    stateFlowImpl4.updateState(null, bool);
                    stateFlowImpl3.getClass();
                    stateFlowImpl3.updateState(null, bool);
                    DataActivityModel wifiDataActivityModel = DataActivityModelKt.toWifiDataActivityModel(wifi.activity);
                    stateFlowImpl2.getClass();
                    stateFlowImpl2.updateState(null, wifiDataActivityModel);
                    boolean zBooleanValue = wifi.validated.booleanValue();
                    Integer num = wifi.level;
                    int iIntValue = num != null ? num.intValue() : 0;
                    String str = wifi.ssid;
                    if (str == null) {
                        str = "Demo SSID";
                    }
                    WifiNetworkModel wifiNetworkModelOf = WifiNetworkModel.Active.Companion.of(zBooleanValue, iIntValue, str, wifi.hotspotDeviceType);
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, wifiNetworkModelOf);
                } else if (fakeWifiEventModel instanceof FakeWifiEventModel.CarrierMerged) {
                    FakeWifiEventModel.CarrierMerged carrierMerged = (FakeWifiEventModel.CarrierMerged) fakeWifiEventModel;
                    Boolean bool2 = Boolean.TRUE;
                    stateFlowImpl4.getClass();
                    stateFlowImpl4.updateState(null, bool2);
                    stateFlowImpl3.getClass();
                    stateFlowImpl3.updateState(null, bool2);
                    DataActivityModel wifiDataActivityModel2 = DataActivityModelKt.toWifiDataActivityModel(carrierMerged.activity);
                    stateFlowImpl2.getClass();
                    stateFlowImpl2.updateState(null, wifiDataActivityModel2);
                    WifiNetworkModel wifiNetworkModelOf2 = WifiNetworkModel.CarrierMerged.Companion.of(carrierMerged.subscriptionId, carrierMerged.level, carrierMerged.numberOfLevels);
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, wifiNetworkModelOf2);
                } else {
                    if (!(fakeWifiEventModel instanceof FakeWifiEventModel.WifiDisabled)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Boolean bool3 = Boolean.FALSE;
                    stateFlowImpl4.getClass();
                    stateFlowImpl4.updateState(null, bool3);
                    stateFlowImpl3.getClass();
                    stateFlowImpl3.updateState(null, bool3);
                    DataActivityModel dataActivityModel = new DataActivityModel(false, false);
                    stateFlowImpl2.getClass();
                    stateFlowImpl2.updateState(null, dataActivityModel);
                    WifiNetworkModel.Inactive inactive = new WifiNetworkModel.Inactive(null);
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, inactive);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DemoWifiRepository.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(DemoWifiRepository.this.dataSource.wifiEvents);
                DemoWifiRepository demoWifiRepository = DemoWifiRepository.this;
                C04401 c04401 = new C04401();
                c04401.this$0 = demoWifiRepository;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull.collect(c04401, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow getSecondaryNetworks() {
        return this.secondaryNetworks;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow getWifiActivity() {
        return this.wifiActivity;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow getWifiNetwork() {
        return this.wifiNetwork;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow getWifiScanResults() {
        return this.wifiScanResults;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow getWifiToggleState() {
        return this.wifiToggleState;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow isWifiDefault() {
        return this.isWifiDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow isWifiEnabled() {
        return this.isWifiEnabled;
    }

    public final void startProcessingCommands() {
        this.demoCommandJob = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void disableWifi() {
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void enableWifi() {
    }
}
