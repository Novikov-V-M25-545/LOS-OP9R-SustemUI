package com.android.systemui.qs.pipeline.domain.autoaddable;

import android.hardware.display.NightDisplayListener;
import com.android.systemui.qs.pipeline.domain.model.AutoAddSignal;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NightDisplayAutoAddable$autoAddSignal$1$callback$1 implements NightDisplayListener.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ NightDisplayAutoAddable this$0;

    public final void onActivated(boolean z) {
        if (z) {
            ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(new AutoAddSignal.Add(this.this$0.spec, -1));
        }
    }

    public final void onAutoModeChanged(int i) {
        if (i == 1 || i == 2) {
            ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(new AutoAddSignal.Add(this.this$0.spec, -1));
        }
    }
}
