package com.android.systemui.qs.composefragment.viewmodel;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSFragmentComposeViewModel$statusBarState$2$callback$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Integer.valueOf(i));
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onUpcomingStateChanged(int i) {
        if (i == 1) {
            ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Integer.valueOf(i));
        }
    }
}
