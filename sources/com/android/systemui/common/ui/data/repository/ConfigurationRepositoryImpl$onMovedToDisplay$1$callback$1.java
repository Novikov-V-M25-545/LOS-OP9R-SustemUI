package com.android.systemui.common.ui.data.repository;

import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ConfigurationRepositoryImpl$onMovedToDisplay$1$callback$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onMovedToDisplay(int i, Configuration configuration) {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Integer.valueOf(i));
    }
}
