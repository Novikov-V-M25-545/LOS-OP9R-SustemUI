package com.android.systemui.unfold.data.repository;

import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.unfold.data.repository.UnfoldTransitionStatus;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnfoldTransitionRepositoryImpl$transitionStatus$1$callback$1 implements UnfoldTransitionProgressProvider.TransitionProgressListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionFinished() {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(UnfoldTransitionStatus.TransitionFinished.INSTANCE);
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionProgress(float f) {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        UnfoldTransitionStatus.TransitionInProgress transitionInProgress = new UnfoldTransitionStatus.TransitionInProgress();
        transitionInProgress.progress = f;
        VarHandle.storeStoreFence();
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(transitionInProgress);
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionStarted() {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(UnfoldTransitionStatus.TransitionStarted.INSTANCE);
    }
}
