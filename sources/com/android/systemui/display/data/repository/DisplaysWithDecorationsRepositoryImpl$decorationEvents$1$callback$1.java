package com.android.systemui.display.data.repository;

import android.window.DesktopExperienceFlags;
import com.android.systemui.display.data.repository.DisplaysWithDecorationsRepositoryImpl;
import com.android.systemui.statusbar.CommandQueue;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplaysWithDecorationsRepositoryImpl$decorationEvents$1$callback$1 implements CommandQueue.Callbacks {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ DisplaysWithDecorationsRepositoryImpl this$0;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onDisplayAddSystemDecorations(int i) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        if (DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue()) {
            ChannelResult.m2677boximpl(((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(new DisplaysWithDecorationsRepositoryImpl.Event.Add(i)));
        } else if (this.this$0.windowManager.shouldShowSystemDecors(i)) {
            ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(new DisplaysWithDecorationsRepositoryImpl.Event.Add(i));
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onDisplayRemoveSystemDecorations(int i) {
        ((ProducerCoroutine) this.$$this$callbackFlow).mo2676trySendJP2dKIU(new DisplaysWithDecorationsRepositoryImpl.Event.Remove(i));
    }
}
