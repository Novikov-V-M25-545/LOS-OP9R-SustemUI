package com.android.app.displaylib;

import android.hardware.display.DisplayManager;
import android.util.Log;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayRepositoryImpl$connectedDisplayIds$1$callback$1 implements DisplayManager.DisplayListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ Set $connectedIds;
    public /* synthetic */ DisplayRepositoryImpl this$0;

    public final void onDisplayConnected(int i) {
        if (DisplayRepositoryImpl.DEBUG) {
            Log.d("DisplayRepository", "display with id=" + i + " connected.");
        }
        this.$connectedIds.add(Integer.valueOf(i));
        StateFlowImpl stateFlowImpl = this.this$0._ignoredDisplayIds;
        stateFlowImpl.updateState(null, SetsKt.minus((Set) stateFlowImpl.getValue(), Integer.valueOf(i)));
        ((ProducerCoroutine) this.$$this$callbackFlow).mo2676trySendJP2dKIU(CollectionsKt.toSet(this.$connectedIds));
    }

    public final void onDisplayDisconnected(int i) {
        this.$connectedIds.remove(Integer.valueOf(i));
        if (DisplayRepositoryImpl.DEBUG) {
            Log.d("DisplayRepository", "display with id=" + i + " disconnected.");
        }
        StateFlowImpl stateFlowImpl = this.this$0._ignoredDisplayIds;
        stateFlowImpl.updateState(null, SetsKt.minus((Set) stateFlowImpl.getValue(), Integer.valueOf(i)));
        ((ProducerCoroutine) this.$$this$callbackFlow).mo2676trySendJP2dKIU(CollectionsKt.toSet(this.$connectedIds));
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
