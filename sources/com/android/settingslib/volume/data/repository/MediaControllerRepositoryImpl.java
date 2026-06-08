package com.android.settingslib.volume.data.repository;

import android.media.session.MediaSessionManager;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.LocalBluetoothManagerExtKt;
import com.android.settingslib.media.session.MediaSessionManagerExtKt;
import com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl;
import com.android.settingslib.volume.shared.model.AudioManagerEvent;
import java.lang.invoke.VarHandle;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MediaControllerRepositoryImpl {
    public final ReadonlyStateFlow activeSessions;
    public final MediaSessionManager mediaSessionManager;

    public MediaControllerRepositoryImpl(AudioManagerEventsReceiverImpl audioManagerEventsReceiverImpl, MediaSessionManager mediaSessionManager, LocalBluetoothManager localBluetoothManager, CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
        Flow flow;
        this.mediaSessionManager = mediaSessionManager;
        Flow defaultRemoteSessionChanged = MediaSessionManagerExtKt.getDefaultRemoteSessionChanged(mediaSessionManager);
        MediaControllerRepositoryImpl$special$$inlined$map$1 mediaControllerRepositoryImpl$special$$inlined$map$1 = new MediaControllerRepositoryImpl$special$$inlined$map$1(0);
        mediaControllerRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = defaultRemoteSessionChanged;
        mediaControllerRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(MediaSessionManagerExtKt.getActiveMediaChanges(mediaSessionManager));
        if (localBluetoothManager != null) {
            CallbackFlowBuilder headsetAudioModeChanges = LocalBluetoothManagerExtKt.getHeadsetAudioModeChanges(localBluetoothManager);
            MediaControllerRepositoryImpl$special$$inlined$map$1 mediaControllerRepositoryImpl$special$$inlined$map$12 = new MediaControllerRepositoryImpl$special$$inlined$map$1(1);
            mediaControllerRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = headsetAudioModeChanges;
            mediaControllerRepositoryImpl$special$$inlined$map$12.this$0 = this;
            VarHandle.storeStoreFence();
            flow = mediaControllerRepositoryImpl$special$$inlined$map$12;
        } else {
            flow = EmptyFlow.INSTANCE;
        }
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1FilterIsInstance = FlowKt.filterIsInstance(audioManagerEventsReceiverImpl.events, Reflection.getOrCreateKotlinClass(AudioManagerEvent.StreamDevicesChanged.class));
        MediaControllerRepositoryImpl$special$$inlined$map$1 mediaControllerRepositoryImpl$special$$inlined$map$13 = new MediaControllerRepositoryImpl$special$$inlined$map$1(2);
        mediaControllerRepositoryImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1FilterIsInstance;
        mediaControllerRepositoryImpl$special$$inlined$map$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.activeSessions = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(FlowKt.merge(mediaControllerRepositoryImpl$special$$inlined$map$1, flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull, flow, mediaControllerRepositoryImpl$special$$inlined$map$13), new MediaControllerRepositoryImpl$activeSessions$4(this, null)), coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), EmptyList.INSTANCE);
    }
}
