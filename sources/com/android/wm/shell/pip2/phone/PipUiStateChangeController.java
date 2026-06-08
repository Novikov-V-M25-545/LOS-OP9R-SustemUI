package com.android.wm.shell.pip2.phone;

import android.app.PictureInPictureUiState;
import android.os.Bundle;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipUiStateChangeController implements PipTransitionState.PipTransitionStateChangedListener {
    public Consumer mPictureInPictureUiStateConsumer;
    public PipTransitionState mPipTransitionState;

    public final void onIsTransitioningToPipUiStateChange(boolean z) {
        Consumer consumer = this.mPictureInPictureUiStateConsumer;
        if (consumer != null) {
            consumer.accept(new PictureInPictureUiState.Builder().setTransitioningToPip(z).build());
        }
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public final void onPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        if (i2 == 1) {
            onIsTransitioningToPipUiStateChange(true);
            return;
        }
        if (i2 == 3 && !this.mPipTransitionState.mInSwipePipToHomeTransition) {
            onIsTransitioningToPipUiStateChange(true);
        } else if (i2 == 4) {
            onIsTransitioningToPipUiStateChange(false);
        }
    }

    public void setPictureInPictureUiStateConsumer(Consumer consumer) {
        this.mPictureInPictureUiStateConsumer = consumer;
    }
}
