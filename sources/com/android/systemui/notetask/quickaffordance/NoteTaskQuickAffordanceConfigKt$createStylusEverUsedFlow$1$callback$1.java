package com.android.systemui.notetask.quickaffordance;

import android.content.Context;
import android.hardware.input.InputSettings;
import com.android.systemui.stylus.StylusManager;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoteTaskQuickAffordanceConfigKt$createStylusEverUsedFlow$1$callback$1 implements StylusManager.StylusCallback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ Context $context;

    @Override // com.android.systemui.stylus.StylusManager.StylusCallback
    public final void onStylusFirstUsed() {
        ChannelsKt.trySendBlocking(this.$$this$callbackFlow, Boolean.valueOf(InputSettings.isStylusEverUsed(this.$context)));
    }
}
