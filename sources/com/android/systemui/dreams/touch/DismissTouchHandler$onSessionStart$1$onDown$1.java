package com.android.systemui.dreams.touch;

import android.view.InputEvent;
import android.view.MotionEvent;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.dreams.DreamOverlayService;
import com.android.systemui.dreams.DreamOverlayService$$ExternalSyntheticLambda4;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DismissTouchHandler$onSessionStart$1$onDown$1 implements InputChannelCompat$InputEventListener {
    public /* synthetic */ TouchMonitor.TouchSessionImpl $session;
    public /* synthetic */ DismissTouchHandler this$0;

    @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
    public final void onInputEvent(InputEvent inputEvent) {
        if (inputEvent instanceof MotionEvent) {
            MotionEvent motionEvent = (MotionEvent) inputEvent;
            if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                this.$session.pop();
                if (motionEvent.getAction() == 1) {
                    DreamOverlayService dreamOverlayService = this.this$0.dismissCallback.this$0;
                    DelayableExecutor delayableExecutor = dreamOverlayService.mExecutor;
                    DreamOverlayService$$ExternalSyntheticLambda4 dreamOverlayService$$ExternalSyntheticLambda4 = new DreamOverlayService$$ExternalSyntheticLambda4(2);
                    dreamOverlayService$$ExternalSyntheticLambda4.f$0 = dreamOverlayService;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor).execute(dreamOverlayService$$ExternalSyntheticLambda4);
                }
            }
        }
    }
}
