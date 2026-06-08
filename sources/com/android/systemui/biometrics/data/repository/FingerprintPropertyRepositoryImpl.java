package com.android.systemui.biometrics.data.repository;

import android.hardware.biometrics.SensorLocationInternal;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import com.android.systemui.biometrics.shared.model.FingerprintSensorTypeKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FingerprintPropertyRepositoryImpl {
    public static final FingerprintSensorPropertiesInternal DEFAULT_PROPS;
    public static final FingerprintSensorPropertiesInternal UNINITIALIZED_PROPS;
    public final CoroutineDispatcher backgroundDispatcher;
    public final FingerprintManager fingerprintManager;
    public final Flow propertiesInitialized;
    public final ReadonlyStateFlow props;
    public final FingerprintPropertyRepositoryImpl$special$$inlined$map$1 sensorId;
    public final ReadonlyStateFlow sensorLocations;
    public final ReadonlyStateFlow sensorType;
    public final FingerprintPropertyRepositoryImpl$special$$inlined$map$1 strength;

    static {
        EmptyList emptyList = EmptyList.INSTANCE;
        SensorLocationInternal sensorLocationInternal = SensorLocationInternal.DEFAULT;
        UNINITIALIZED_PROPS = new FingerprintSensorPropertiesInternal(-2, 0, 0, emptyList, 0, false, false, true, Collections.singletonList(sensorLocationInternal));
        DEFAULT_PROPS = new FingerprintSensorPropertiesInternal(-1, 0, 0, emptyList, 0, false, false, true, Collections.singletonList(sensorLocationInternal));
    }

    public FingerprintPropertyRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, FingerprintManager fingerprintManager) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.fingerprintManager = fingerprintManager;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new FingerprintPropertyRepositoryImpl$props$1(this, null));
        FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal = UNINITIALIZED_PROPS;
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(flowConflatedCallbackFlow, coroutineScope, startedEagerly, fingerprintSensorPropertiesInternal);
        this.props = readonlyStateFlowStateIn;
        int i = 0;
        FingerprintPropertyRepositoryImpl$special$$inlined$map$1 fingerprintPropertyRepositoryImpl$special$$inlined$map$1 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$1(i);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        this.sensorId = fingerprintPropertyRepositoryImpl$special$$inlined$map$1;
        int i2 = 1;
        FingerprintPropertyRepositoryImpl$special$$inlined$map$1 fingerprintPropertyRepositoryImpl$special$$inlined$map$12 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$1(i2);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        this.strength = fingerprintPropertyRepositoryImpl$special$$inlined$map$12;
        FingerprintPropertyRepositoryImpl$special$$inlined$map$1 fingerprintPropertyRepositoryImpl$special$$inlined$map$13 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$1(2);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        StateFlow stateFlow = readonlyStateFlowStateIn.$$delegate_0;
        this.sensorType = FlowKt.stateIn(fingerprintPropertyRepositoryImpl$special$$inlined$map$13, coroutineScope, startedWhileSubscribedWhileSubscribed, FingerprintSensorTypeKt.toSensorType(((FingerprintSensorPropertiesInternal) stateFlow.getValue()).sensorType));
        FingerprintPropertyRepositoryImpl$special$$inlined$map$1 fingerprintPropertyRepositoryImpl$special$$inlined$map$14 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$1(3);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$14.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        List allLocations = ((FingerprintSensorPropertiesInternal) stateFlow.getValue()).getAllLocations();
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(allLocations, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity < 16 ? 16 : iMapCapacity);
        for (Object obj : allLocations) {
            linkedHashMap.put(((SensorLocationInternal) obj).displayId, obj);
        }
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(fingerprintPropertyRepositoryImpl$special$$inlined$map$14, coroutineScope, startedEagerly, linkedHashMap);
        this.sensorLocations = readonlyStateFlowStateIn2;
        ReadonlyStateFlow readonlyStateFlow = this.props;
        FingerprintPropertyRepositoryImpl$special$$inlined$map$1 fingerprintPropertyRepositoryImpl$special$$inlined$map$15 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$1(4);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$15.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(fingerprintPropertyRepositoryImpl$special$$inlined$map$15, new FingerprintPropertyRepositoryImpl$propertiesInitialized$2(this, null));
        FingerprintPropertyRepositoryImpl$special$$inlined$map$1 fingerprintPropertyRepositoryImpl$special$$inlined$map$16 = this.sensorId;
        FingerprintPropertyRepositoryImpl$special$$inlined$map$6 fingerprintPropertyRepositoryImpl$special$$inlined$map$6 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$6(i);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$6.$this_unsafeTransform$inlined = fingerprintPropertyRepositoryImpl$special$$inlined$map$16;
        VarHandle.storeStoreFence();
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart2 = FlowKt.onStart(fingerprintPropertyRepositoryImpl$special$$inlined$map$6, new FingerprintPropertyRepositoryImpl$propertiesInitialized$4(this, null));
        FingerprintPropertyRepositoryImpl$special$$inlined$map$1 fingerprintPropertyRepositoryImpl$special$$inlined$map$17 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$1(5);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$17.$this_unsafeTransform$inlined = readonlyStateFlowStateIn2;
        VarHandle.storeStoreFence();
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart3 = FlowKt.onStart(fingerprintPropertyRepositoryImpl$special$$inlined$map$17, new FingerprintPropertyRepositoryImpl$propertiesInitialized$6(this, null));
        ReadonlyStateFlow readonlyStateFlow2 = this.sensorType;
        FingerprintPropertyRepositoryImpl$special$$inlined$map$1 fingerprintPropertyRepositoryImpl$special$$inlined$map$18 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$1(6);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$18.$this_unsafeTransform$inlined = readonlyStateFlow2;
        VarHandle.storeStoreFence();
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart4 = FlowKt.onStart(fingerprintPropertyRepositoryImpl$special$$inlined$map$18, new FingerprintPropertyRepositoryImpl$propertiesInitialized$8(this, null));
        FingerprintPropertyRepositoryImpl$special$$inlined$map$1 fingerprintPropertyRepositoryImpl$special$$inlined$map$19 = this.strength;
        FingerprintPropertyRepositoryImpl$special$$inlined$map$6 fingerprintPropertyRepositoryImpl$special$$inlined$map$62 = new FingerprintPropertyRepositoryImpl$special$$inlined$map$6(i2);
        fingerprintPropertyRepositoryImpl$special$$inlined$map$62.$this_unsafeTransform$inlined = fingerprintPropertyRepositoryImpl$special$$inlined$map$19;
        VarHandle.storeStoreFence();
        this.propertiesInitialized = FlowKt.distinctUntilChanged(FlowKt.combine(flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart2, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart3, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart4, FlowKt.onStart(fingerprintPropertyRepositoryImpl$special$$inlined$map$62, new FingerprintPropertyRepositoryImpl$propertiesInitialized$10(this, null)), new FingerprintPropertyRepositoryImpl$propertiesInitialized$11(null)));
    }
}
