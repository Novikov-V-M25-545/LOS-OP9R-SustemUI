package com.android.systemui.communal.data.repository;

import android.app.UiModeManager;
import java.util.Set;
import kotlin.Unit;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CarProjectionRepositoryImpl$projectionActive$1$listener$1 implements UiModeManager.OnProjectionStateChangedListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public final void onProjectionStateChanged(int i, Set set) {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Unit.INSTANCE);
    }
}
