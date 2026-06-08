package com.android.app.displaylib;

import android.hardware.display.DisplayManager;
import com.android.app.displaylib.DisplayEvent;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayRepositoryImpl$allDisplayEvents$1$callback$1 implements DisplayManager.DisplayListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        DisplayEvent.Added added = new DisplayEvent.Added();
        added.displayId = i;
        VarHandle.storeStoreFence();
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(added);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        ((ProducerCoroutine) this.$$this$callbackFlow).mo2676trySendJP2dKIU(new DisplayEvent.Changed(i));
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        DisplayEvent.Removed removed = new DisplayEvent.Removed();
        removed.displayId = i;
        VarHandle.storeStoreFence();
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(removed);
    }
}
