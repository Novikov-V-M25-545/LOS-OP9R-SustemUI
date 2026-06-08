package com.android.settingslib.volume.shared;

import android.content.Context;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioManagerEventsReceiverImpl {
    public final Context context;
    public final ReadonlySharedFlow events;

    public AudioManagerEventsReceiverImpl(Context context, CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
        this.context = context;
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(FlowKt.callbackFlow(new AudioManagerEventsReceiverImpl$events$1(this, null)));
        AudioManagerEventsReceiverImpl$special$$inlined$filter$1 audioManagerEventsReceiverImpl$special$$inlined$filter$1 = new AudioManagerEventsReceiverImpl$special$$inlined$filter$1(0);
        audioManagerEventsReceiverImpl$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull;
        audioManagerEventsReceiverImpl$special$$inlined$filter$1.this$0 = this;
        VarHandle.storeStoreFence();
        AudioManagerEventsReceiverImpl$special$$inlined$filter$1 audioManagerEventsReceiverImpl$special$$inlined$filter$12 = new AudioManagerEventsReceiverImpl$special$$inlined$filter$1(1);
        audioManagerEventsReceiverImpl$special$$inlined$filter$12.$this_unsafeTransform$inlined = audioManagerEventsReceiverImpl$special$$inlined$filter$1;
        audioManagerEventsReceiverImpl$special$$inlined$filter$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.events = FlowKt.shareIn(FlowKt.flowOn(audioManagerEventsReceiverImpl$special$$inlined$filter$12, coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 0);
    }
}
