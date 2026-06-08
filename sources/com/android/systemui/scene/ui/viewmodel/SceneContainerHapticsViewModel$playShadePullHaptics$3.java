package com.android.systemui.scene.ui.viewmodel;

import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SceneContainerHapticsViewModel$playShadePullHaptics$3 implements FlowCollector {
    public /* synthetic */ SceneContainerHapticsViewModel this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        ((Boolean) obj).getClass();
        MSDLPlayer mSDLPlayer = this.this$0.msdlPlayer;
        MSDLToken mSDLToken = MSDLToken.SWIPE_THRESHOLD_INDICATOR;
        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
        mSDLPlayer.playToken(mSDLToken, null);
        return Unit.INSTANCE;
    }
}
