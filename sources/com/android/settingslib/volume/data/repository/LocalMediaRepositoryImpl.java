package com.android.settingslib.volume.data.repository;

import com.android.settingslib.media.LocalMediaManager;
import com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl;
import com.android.settingslib.volume.shared.model.AudioManagerEvent;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LocalMediaRepositoryImpl {
    public final ReadonlyStateFlow currentConnectedDevice;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 devicesChanges;
    public final LocalMediaManager localMediaManager;
    public final ReadonlySharedFlow mediaDevicesUpdates;

    public LocalMediaRepositoryImpl(AudioManagerEventsReceiverImpl audioManagerEventsReceiverImpl, LocalMediaManager localMediaManager, CoroutineScope coroutineScope) {
        this.localMediaManager = localMediaManager;
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1FilterIsInstance = FlowKt.filterIsInstance(audioManagerEventsReceiverImpl.events, Reflection.getOrCreateKotlinClass(AudioManagerEvent.StreamDevicesChanged.class));
        this.devicesChanges = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1FilterIsInstance;
        CallbackFlowBuilder callbackFlowBuilderCallbackFlow = FlowKt.callbackFlow(new LocalMediaRepositoryImpl$mediaDevicesUpdates$1(this, null));
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlySharedFlow readonlySharedFlowShareIn = FlowKt.shareIn(callbackFlowBuilderCallbackFlow, coroutineScope, startedEagerly, 0);
        this.mediaDevicesUpdates = readonlySharedFlowShareIn;
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1FilterIsInstance, readonlySharedFlowShareIn);
        LocalMediaRepositoryImpl$special$$inlined$map$1 localMediaRepositoryImpl$special$$inlined$map$1 = new LocalMediaRepositoryImpl$special$$inlined$map$1();
        localMediaRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
        localMediaRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.currentConnectedDevice = FlowKt.stateIn(FlowKt.onStart(localMediaRepositoryImpl$special$$inlined$map$1, new LocalMediaRepositoryImpl$currentConnectedDevice$2(this, null)), coroutineScope, startedEagerly, localMediaManager.getCurrentConnectedDevice());
    }
}
