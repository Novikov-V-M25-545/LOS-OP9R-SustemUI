package com.android.systemui.biometrics.domain.interactor;

import android.content.Context;
import android.hardware.biometrics.SensorLocationInternal;
import com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl;
import com.android.systemui.biometrics.shared.model.FingerprintSensorType;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractorImpl;
import com.android.systemui.shared.customization.data.SensorLocation;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FingerprintPropertyInteractor {
    public static final Companion Companion = null;
    public final Context context;
    public final ReadonlyStateFlow isUdfps;
    public final Flow propertiesInitialized;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 sensorInfo;
    public final ReadonlyStateFlow sensorLocation;
    public final ReadonlyStateFlow uniqueDisplayId;
    public final ReadonlyStateFlow unscaledSensorLocation;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final ReadonlyStateFlow access$combineStates(ReadonlyStateFlow readonlyStateFlow, StateFlow stateFlow, CoroutineScope coroutineScope, Function2 function2) {
            return FlowKt.stateIn(FlowKt.flowCombine(readonlyStateFlow, stateFlow, new FingerprintPropertyInteractor$Companion$combineStates$1(null, function2)), coroutineScope, SharingStarted.Companion.Eagerly, function2.invoke(readonlyStateFlow.$$delegate_0.getValue(), stateFlow.getValue()));
        }
    }

    public FingerprintPropertyInteractor(CoroutineScope coroutineScope, Context context, FingerprintPropertyRepositoryImpl fingerprintPropertyRepositoryImpl, ConfigurationInteractor configurationInteractor, DisplayStateInteractor displayStateInteractor) {
        this.context = context;
        this.propertiesInitialized = fingerprintPropertyRepositoryImpl.propertiesInitialized;
        ReadonlyStateFlow readonlyStateFlow = fingerprintPropertyRepositoryImpl.sensorType;
        FingerprintPropertyInteractor$special$$inlined$map$1 fingerprintPropertyInteractor$special$$inlined$map$1 = new FingerprintPropertyInteractor$special$$inlined$map$1();
        fingerprintPropertyInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        Boolean boolValueOf = Boolean.valueOf(((FingerprintSensorType) readonlyStateFlow.$$delegate_0.getValue()).isUdfps());
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.isUdfps = FlowKt.stateIn(fingerprintPropertyInteractor$special$$inlined$map$1, coroutineScope, startedEagerly, boolValueOf);
        Flow flow = ((DisplayStateInteractorImpl) displayStateInteractor).displayChanges;
        FingerprintPropertyInteractor$special$$inlined$map$2 fingerprintPropertyInteractor$special$$inlined$map$2 = new FingerprintPropertyInteractor$special$$inlined$map$2();
        fingerprintPropertyInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = flow;
        fingerprintPropertyInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.filterNotNull(fingerprintPropertyInteractor$special$$inlined$map$2)), coroutineScope, startedEagerly, "");
        this.uniqueDisplayId = readonlyStateFlowStateIn;
        final int i = 0;
        ReadonlyStateFlow readonlyStateFlowAccess$combineStates = Companion.access$combineStates(fingerprintPropertyRepositoryImpl.sensorLocations, readonlyStateFlowStateIn, coroutineScope, new Function2() { // from class: com.android.systemui.biometrics.domain.interactor.FingerprintPropertyInteractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        Map map = (Map) obj;
                        return (SensorLocationInternal) map.getOrDefault((String) obj2, map.getOrDefault("", SensorLocationInternal.DEFAULT));
                    default:
                        SensorLocationInternal sensorLocationInternal = (SensorLocationInternal) obj;
                        float fFloatValue = ((Float) obj2).floatValue();
                        int i2 = sensorLocationInternal.sensorLocationX;
                        int i3 = sensorLocationInternal.sensorLocationY;
                        int i4 = sensorLocationInternal.sensorRadius;
                        SensorLocation sensorLocation = new SensorLocation();
                        sensorLocation.naturalCenterX = i2;
                        sensorLocation.naturalCenterY = i3;
                        sensorLocation.naturalRadius = i4;
                        sensorLocation.scale = fFloatValue;
                        VarHandle.storeStoreFence();
                        return sensorLocation;
                }
            }
        });
        this.unscaledSensorLocation = readonlyStateFlowAccess$combineStates;
        this.sensorInfo = FlowKt.flowCombine(readonlyStateFlow, fingerprintPropertyRepositoryImpl.strength, new FingerprintPropertyInteractor$sensorInfo$1(3, null));
        StateFlow stateFlow = ((ConfigurationInteractorImpl) configurationInteractor).scaleForResolution;
        final int i2 = 1;
        this.sensorLocation = Companion.access$combineStates(readonlyStateFlowAccess$combineStates, stateFlow, coroutineScope, new Function2() { // from class: com.android.systemui.biometrics.domain.interactor.FingerprintPropertyInteractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        Map map = (Map) obj;
                        return (SensorLocationInternal) map.getOrDefault((String) obj2, map.getOrDefault("", SensorLocationInternal.DEFAULT));
                    default:
                        SensorLocationInternal sensorLocationInternal = (SensorLocationInternal) obj;
                        float fFloatValue = ((Float) obj2).floatValue();
                        int i22 = sensorLocationInternal.sensorLocationX;
                        int i3 = sensorLocationInternal.sensorLocationY;
                        int i4 = sensorLocationInternal.sensorRadius;
                        SensorLocation sensorLocation = new SensorLocation();
                        sensorLocation.naturalCenterX = i22;
                        sensorLocation.naturalCenterY = i3;
                        sensorLocation.naturalRadius = i4;
                        sensorLocation.scale = fFloatValue;
                        VarHandle.storeStoreFence();
                        return sensorLocation;
                }
            }
        });
    }
}
