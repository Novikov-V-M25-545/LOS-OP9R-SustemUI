package com.android.wm.shell.onehanded;

import android.graphics.Rect;
import android.hardware.input.InputManagerGlobal;
import android.os.Looper;
import android.view.InputChannel;
import android.view.InputEventReceiver;
import android.view.InputMonitor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OneHandedTouchHandler implements OneHandedTransitionCallback {
    InputEventReceiver mInputEventReceiver;
    InputMonitor mInputMonitor;
    public boolean mIsEnabled;
    public boolean mIsInOutsideRegion;
    public boolean mIsOnStopTransitioning;
    public Rect mLastUpdatedBounds;
    public ShellExecutor mMainExecutor;
    public OneHandedTimeoutHandler mTimeoutHandler;
    OneHandedTouchEventCallback mTouchEventCallback;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EventReceiver extends InputEventReceiver {
        public EventReceiver(InputChannel inputChannel, Looper looper) {
            super(inputChannel, looper);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onInputEvent(android.view.InputEvent r8) {
            /*
                r7 = this;
                com.android.wm.shell.onehanded.OneHandedTouchHandler r0 = com.android.wm.shell.onehanded.OneHandedTouchHandler.this
                r0.getClass()
                boolean r1 = r8 instanceof android.view.MotionEvent
                r2 = 1
                if (r1 == 0) goto L55
                r1 = r8
                android.view.MotionEvent r1 = (android.view.MotionEvent) r1
                com.android.wm.shell.onehanded.OneHandedTimeoutHandler r3 = r0.mTimeoutHandler
                r1.getX()
                float r4 = r1.getY()
                int r4 = java.lang.Math.round(r4)
                android.graphics.Rect r5 = r0.mLastUpdatedBounds
                int r5 = r5.top
                r6 = 0
                if (r4 >= r5) goto L23
                r4 = r2
                goto L24
            L23:
                r4 = r6
            L24:
                r0.mIsInOutsideRegion = r4
                int r1 = r1.getAction()
                if (r1 == 0) goto L4e
                r4 = 2
                if (r1 == r2) goto L35
                if (r1 == r4) goto L4e
                r5 = 3
                if (r1 == r5) goto L35
                goto L55
            L35:
                r3.resetTimer()
                boolean r1 = r0.mIsInOutsideRegion
                if (r1 == 0) goto L4b
                boolean r1 = r0.mIsOnStopTransitioning
                if (r1 != 0) goto L4b
                com.android.wm.shell.onehanded.OneHandedTouchHandler$OneHandedTouchEventCallback r1 = r0.mTouchEventCallback
                com.android.wm.shell.onehanded.OneHandedController$$ExternalSyntheticLambda11 r1 = (com.android.wm.shell.onehanded.OneHandedController$$ExternalSyntheticLambda11) r1
                com.android.wm.shell.onehanded.OneHandedController r1 = r1.f$0
                r1.stopOneHanded(r4)
                r0.mIsOnStopTransitioning = r2
            L4b:
                r0.mIsInOutsideRegion = r6
                goto L55
            L4e:
                boolean r0 = r0.mIsInOutsideRegion
                if (r0 != 0) goto L55
                r3.resetTimer()
            L55:
                r7.finishInputEvent(r8, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.onehanded.OneHandedTouchHandler.EventReceiver.onInputEvent(android.view.InputEvent):void");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OneHandedTouchEventCallback {
    }

    @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
    public final void onStartFinished(Rect rect) {
        this.mLastUpdatedBounds.set(rect);
    }

    @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
    public final void onStopFinished(Rect rect) {
        this.mLastUpdatedBounds.set(rect);
        this.mIsOnStopTransitioning = false;
    }

    public final void updateIsEnabled() {
        InputEventReceiver inputEventReceiver = this.mInputEventReceiver;
        if (inputEventReceiver != null) {
            inputEventReceiver.dispose();
            this.mInputEventReceiver = null;
        }
        InputMonitor inputMonitor = this.mInputMonitor;
        if (inputMonitor != null) {
            inputMonitor.dispose();
            this.mInputMonitor = null;
        }
        if (this.mIsEnabled) {
            this.mInputMonitor = InputManagerGlobal.getInstance().monitorGestureInput("onehanded-touch", 0);
            try {
                ShellExecutor shellExecutor = this.mMainExecutor;
                OneHandedTouchHandler$$ExternalSyntheticLambda0 oneHandedTouchHandler$$ExternalSyntheticLambda0 = new OneHandedTouchHandler$$ExternalSyntheticLambda0();
                oneHandedTouchHandler$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor.executeBlocking(oneHandedTouchHandler$$ExternalSyntheticLambda0);
            } catch (InterruptedException e) {
                throw new RuntimeException("Failed to create input event receiver", e);
            }
        }
    }
}
