package androidx.compose.ui.platform;

import android.view.MotionEvent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidComposeView$resendMotionEventRunnable$1 implements Runnable {
    public /* synthetic */ AndroidComposeView this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.removeCallbacks(this);
        MotionEvent motionEvent = this.this$0.previousMotionEvent;
        if (motionEvent != null) {
            boolean z = motionEvent.getToolType(0) == 3;
            int actionMasked = motionEvent.getActionMasked();
            if (z) {
                if (actionMasked == 10 || actionMasked == 1) {
                    return;
                }
            } else if (actionMasked == 1) {
                return;
            }
            int i = 7;
            if (actionMasked != 7 && actionMasked != 9) {
                i = 2;
            }
            AndroidComposeView androidComposeView = this.this$0;
            androidComposeView.sendSimulatedEvent(motionEvent, i, androidComposeView.relayoutTime, false);
        }
    }
}
