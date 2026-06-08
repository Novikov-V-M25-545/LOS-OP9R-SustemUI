package com.android.app.displaylib;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Trace;
import android.view.Display;
import dagger.internal.InstanceFactory;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayRepositoryImpl_Factory implements Provider {
    public InstanceFactory backgroundCoroutineDispatcherProvider;
    public InstanceFactory backgroundHandlerProvider;
    public InstanceFactory bgApplicationScopeProvider;
    public InstanceFactory displayManagerProvider;

    @Override // javax.inject.Provider
    public final Object get() {
        Set set;
        DisplayManager displayManager = (DisplayManager) this.displayManagerProvider.instance;
        Handler handler = (Handler) this.backgroundHandlerProvider.instance;
        CoroutineScope coroutineScope = (CoroutineScope) this.bgApplicationScopeProvider.instance;
        CoroutineDispatcher coroutineDispatcher = (CoroutineDispatcher) this.backgroundCoroutineDispatcherProvider.instance;
        DisplayRepositoryImpl displayRepositoryImpl = new DisplayRepositoryImpl();
        displayRepositoryImpl.displayManager = displayManager;
        Flow flowFlowOn = FlowKt.flowOn(DisplayRepositoryImpl.debugLog(FlowKt.onStart(FlowKt.buffer$default(FlowKt.callbackFlow(new DisplayRepositoryImpl$allDisplayEvents$1(displayRepositoryImpl, handler, null)), -1, 2), new DisplayRepositoryImpl$allDisplayEvents$2(2, null)), "allDisplayEvents"), coroutineDispatcher);
        displayRepositoryImpl.allDisplayEvents = flowFlowOn;
        DisplayRepositoryImpl$special$$inlined$map$4 displayRepositoryImpl$special$$inlined$map$4 = new DisplayRepositoryImpl$special$$inlined$map$4(2);
        displayRepositoryImpl$special$$inlined$map$4.$this_unsafeTransform$inlined = flowFlowOn;
        VarHandle.storeStoreFence();
        DisplayRepositoryImpl$special$$inlined$map$1 displayRepositoryImpl$special$$inlined$map$1 = new DisplayRepositoryImpl$special$$inlined$map$1(0);
        displayRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = displayRepositoryImpl$special$$inlined$map$4;
        VarHandle.storeStoreFence();
        displayRepositoryImpl.displayChangeEvent = displayRepositoryImpl$special$$inlined$map$1;
        DisplayRepositoryImpl$special$$inlined$map$4 displayRepositoryImpl$special$$inlined$map$42 = new DisplayRepositoryImpl$special$$inlined$map$4(3);
        displayRepositoryImpl$special$$inlined$map$42.$this_unsafeTransform$inlined = flowFlowOn;
        VarHandle.storeStoreFence();
        DisplayRepositoryImpl$special$$inlined$map$1 displayRepositoryImpl$special$$inlined$map$12 = new DisplayRepositoryImpl$special$$inlined$map$1(2);
        displayRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = displayRepositoryImpl$special$$inlined$map$42;
        VarHandle.storeStoreFence();
        displayRepositoryImpl.displayRemovalEvent = displayRepositoryImpl$special$$inlined$map$12;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "DisplayRepository#initialDisplays");
        }
        try {
            Display[] displays = displayManager.getDisplays();
            if (displays == null || (set = ArraysKt.toSet(displays)) == null) {
                set = EmptySet.INSTANCE;
            }
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            displayRepositoryImpl.initialDisplays = set;
            Set set2 = set;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set2, 10));
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((Display) it.next()).getDisplayId()));
            }
            Set set3 = CollectionsKt.toSet(arrayList);
            ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(DisplayRepositoryImpl.debugLog(FlowKt.distinctUntilChanged(FlowKt.runningFold(displayRepositoryImpl.allDisplayEvents, set3, new DisplayRepositoryImpl$enabledDisplayIds$1(3, null))), "enabledDisplayIds"), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), set3);
            displayRepositoryImpl.enabledDisplayIds = readonlyStateFlowStateIn;
            DisplayRepositoryImpl$$ExternalSyntheticLambda0 displayRepositoryImpl$$ExternalSyntheticLambda0 = new DisplayRepositoryImpl$$ExternalSyntheticLambda0();
            displayRepositoryImpl$$ExternalSyntheticLambda0.f$0 = displayRepositoryImpl;
            VarHandle.storeStoreFence();
            Lazy lazy = LazyKt__LazyJVMKt.lazy(displayRepositoryImpl$$ExternalSyntheticLambda0);
            displayRepositoryImpl.defaultDisplay$delegate = lazy;
            DisplayRepositoryImpl$$ExternalSyntheticLambda1 displayRepositoryImpl$$ExternalSyntheticLambda1 = new DisplayRepositoryImpl$$ExternalSyntheticLambda1();
            displayRepositoryImpl$$ExternalSyntheticLambda1.f$0 = displayRepositoryImpl;
            VarHandle.storeStoreFence();
            EmptySet emptySet = EmptySet.INSTANCE;
            DisplayRepositoryImpl$mapElementsLazily$State displayRepositoryImpl$mapElementsLazily$State = new DisplayRepositoryImpl$mapElementsLazily$State(emptySet, MapsKt.emptyMap(), emptySet);
            FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1RunningFold = FlowKt.runningFold(readonlyStateFlowStateIn, displayRepositoryImpl$mapElementsLazily$State, new DisplayRepositoryImpl$mapElementsLazily$1(null, displayRepositoryImpl$$ExternalSyntheticLambda1));
            DisplayRepositoryImpl$special$$inlined$map$3 displayRepositoryImpl$special$$inlined$map$3 = new DisplayRepositoryImpl$special$$inlined$map$3(1);
            displayRepositoryImpl$special$$inlined$map$3.$this_unsafeTransform$inlined = flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1RunningFold;
            displayRepositoryImpl$special$$inlined$map$3.this$0 = displayRepositoryImpl$mapElementsLazily$State;
            VarHandle.storeStoreFence();
            DisplayRepositoryImpl$special$$inlined$map$1 displayRepositoryImpl$special$$inlined$map$13 = new DisplayRepositoryImpl$special$$inlined$map$1(1);
            displayRepositoryImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = displayRepositoryImpl$special$$inlined$map$3;
            VarHandle.storeStoreFence();
            ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(DisplayRepositoryImpl.debugLog(FlowKt.flowOn(FlowKt.onEach(displayRepositoryImpl$special$$inlined$map$13, new DisplayRepositoryImpl$enabledDisplays$2(2, null)), coroutineDispatcher), "enabledDisplays"), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), displayRepositoryImpl.initialDisplays);
            displayRepositoryImpl.enabledDisplays = readonlyStateFlowStateIn2;
            displayRepositoryImpl.displays = readonlyStateFlowStateIn2;
            displayRepositoryImpl.displayIds = readonlyStateFlowStateIn;
            displayRepositoryImpl.displayAdditionEvent = FlowKt.transformLatest(FlowKt.flow(new DisplayRepositoryKt$pairwiseBy$1(readonlyStateFlowStateIn2, new DisplayRepositoryImpl$displayAdditionEvent$1(3, null), null)), new DisplayRepositoryImpl$special$$inlined$flatMapLatest$1(3, null));
            StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(emptySet);
            displayRepositoryImpl._ignoredDisplayIds = stateFlowImplMutableStateFlow;
            Flow flowDebugLog = DisplayRepositoryImpl.debugLog(stateFlowImplMutableStateFlow, "ignoredDisplayIds");
            ReadonlyStateFlow readonlyStateFlowStateIn3 = FlowKt.stateIn(DisplayRepositoryImpl.debugLog(FlowKt.distinctUntilChanged(FlowKt.buffer$default(FlowKt.callbackFlow(new DisplayRepositoryImpl$connectedDisplayIds$1(displayRepositoryImpl, handler, null)), -1, 2)), "connectedDisplayIds"), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), emptySet);
            displayRepositoryImpl.connectedDisplayIds = readonlyStateFlowStateIn3;
            DisplayRepositoryImpl$special$$inlined$map$3 displayRepositoryImpl$special$$inlined$map$32 = new DisplayRepositoryImpl$special$$inlined$map$3(0);
            displayRepositoryImpl$special$$inlined$map$32.$this_unsafeTransform$inlined = readonlyStateFlowStateIn3;
            displayRepositoryImpl$special$$inlined$map$32.this$0 = displayRepositoryImpl;
            VarHandle.storeStoreFence();
            Flow flowDebugLog2 = DisplayRepositoryImpl.debugLog(FlowKt.combine(readonlyStateFlowStateIn, DisplayRepositoryImpl.debugLog(FlowKt.flowOn(displayRepositoryImpl$special$$inlined$map$32, coroutineDispatcher), "connectedExternalDisplayIds"), flowDebugLog, new DisplayRepositoryImpl$pendingDisplayIds$1(4, null)), "allPendingDisplayIds");
            DisplayRepositoryImpl$special$$inlined$map$4 displayRepositoryImpl$special$$inlined$map$43 = new DisplayRepositoryImpl$special$$inlined$map$4(0);
            displayRepositoryImpl$special$$inlined$map$43.$this_unsafeTransform$inlined = flowDebugLog2;
            VarHandle.storeStoreFence();
            Flow flowDebugLog3 = DisplayRepositoryImpl.debugLog(FlowKt.distinctUntilChanged(displayRepositoryImpl$special$$inlined$map$43), "pendingDisplayId");
            DisplayRepositoryImpl$special$$inlined$map$3 displayRepositoryImpl$special$$inlined$map$33 = new DisplayRepositoryImpl$special$$inlined$map$3(2);
            displayRepositoryImpl$special$$inlined$map$33.$this_unsafeTransform$inlined = flowDebugLog3;
            displayRepositoryImpl$special$$inlined$map$33.this$0 = displayRepositoryImpl;
            VarHandle.storeStoreFence();
            displayRepositoryImpl.pendingDisplay = DisplayRepositoryImpl.debugLog(displayRepositoryImpl$special$$inlined$map$33, "pendingDisplay");
            DisplayRepositoryImpl$special$$inlined$map$1 displayRepositoryImpl$special$$inlined$map$14 = displayRepositoryImpl.displayChangeEvent;
            DisplayRepositoryImpl$special$$inlined$map$4 displayRepositoryImpl$special$$inlined$map$44 = new DisplayRepositoryImpl$special$$inlined$map$4(1);
            displayRepositoryImpl$special$$inlined$map$44.$this_unsafeTransform$inlined = displayRepositoryImpl$special$$inlined$map$14;
            VarHandle.storeStoreFence();
            DisplayRepositoryImpl$special$$inlined$map$3 displayRepositoryImpl$special$$inlined$map$34 = new DisplayRepositoryImpl$special$$inlined$map$3(3);
            displayRepositoryImpl$special$$inlined$map$34.$this_unsafeTransform$inlined = displayRepositoryImpl$special$$inlined$map$44;
            displayRepositoryImpl$special$$inlined$map$34.this$0 = displayRepositoryImpl;
            VarHandle.storeStoreFence();
            displayRepositoryImpl.defaultDisplayOff = FlowKt.stateIn(displayRepositoryImpl$special$$inlined$map$34, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(((Display) lazy.getValue()).getState() == 1));
            VarHandle.storeStoreFence();
            return displayRepositoryImpl;
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }
}
