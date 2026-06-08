package com.android.systemui.notetask.quickaffordance;

import android.os.UserManager;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoteTaskQuickAffordanceConfigKt$createUserUnlockedFlow$1$callback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ UserManager $this_createUserUnlockedFlow;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserUnlocked() {
        ChannelsKt.trySendBlocking(this.$$this$callbackFlow, Boolean.valueOf(this.$this_createUserUnlockedFlow.isUserUnlocked()));
    }
}
