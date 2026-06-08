package com.android.wm.shell.pip2.phone;

import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import java.io.PrintWriter;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTouchHandler$$ExternalSyntheticLambda8 implements BiConsumer {
    public /* synthetic */ PipTouchHandler f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        PipTouchHandler pipTouchHandler = this.f$0;
        PrintWriter printWriter = (PrintWriter) obj;
        String str = (String) obj2;
        String strM = TextUndoManager$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + "PipTouchHandler");
        printWriter.println(strM + "mMenuState=" + pipTouchHandler.mMenuState);
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("mIsImeShowing=");
        StringBuilder sbM = BackAnimationController$$ExternalSyntheticOutline0.m(sb, pipTouchHandler.mIsImeShowing, printWriter, strM, "mImeHeight=");
        sbM.append(pipTouchHandler.mImeHeight);
        printWriter.println(sbM.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strM);
        sb2.append("mIsShelfShowing=");
        StringBuilder sbM2 = BackAnimationController$$ExternalSyntheticOutline0.m(sb2, pipTouchHandler.mIsShelfShowing, printWriter, strM, "mShelfHeight=");
        sbM2.append(pipTouchHandler.mShelfHeight);
        printWriter.println(sbM2.toString());
        printWriter.println(strM + "mSavedSnapFraction=" + pipTouchHandler.mSavedSnapFraction);
        printWriter.println(strM.concat("mMovementBoundsExtraOffsets=0"));
        pipTouchHandler.mPipBoundsAlgorithm.dump$1(strM, printWriter);
        PipTouchState pipTouchState = pipTouchHandler.mTouchState;
        pipTouchState.getClass();
        String strConcat = strM.concat("  ");
        printWriter.println(strM.concat("PipTouchState"));
        StringBuilder sb3 = new StringBuilder();
        sb3.append(strConcat);
        sb3.append("mAllowTouches=");
        StringBuilder sbM3 = BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(sb3, pipTouchState.mAllowTouches, printWriter, strConcat, "mAllowInputEvents="), pipTouchState.mAllowInputEvents, printWriter, strConcat, "mActivePointerId=");
        sbM3.append(pipTouchState.mActivePointerId);
        printWriter.println(sbM3.toString());
        printWriter.println(strConcat + "mLastTouchDisplayId=" + pipTouchState.mLastTouchDisplayId);
        printWriter.println(strConcat + "mDownTouch=" + pipTouchState.mDownTouch);
        printWriter.println(strConcat + "mDownDelta=" + pipTouchState.mDownDelta);
        printWriter.println(strConcat + "mLastTouch=" + pipTouchState.mLastTouch);
        printWriter.println(strConcat + "mLastDelta=" + pipTouchState.mLastDelta);
        printWriter.println(strConcat + "mVelocity=" + pipTouchState.mVelocity);
        printWriter.println(strConcat + "mLatestMotionEvent=" + pipTouchState.mLatestMotionEvent);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(strConcat);
        sb4.append("mIsUserInteracting=");
        KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(sb4, pipTouchState.mIsUserInteracting, printWriter, strConcat, "mIsDragging="), pipTouchState.mIsDragging, printWriter, strConcat, "mStartedDragging="), pipTouchState.mStartedDragging, printWriter, strConcat, "mAllowDraggingOffscreen="), pipTouchState.mAllowDraggingOffscreen, printWriter);
        PipResizeGestureHandler pipResizeGestureHandler = pipTouchHandler.mPipResizeGestureHandler;
        if (pipResizeGestureHandler != null) {
            String strConcat2 = strM.concat("  ");
            printWriter.println(strM.concat("PipResizeGestureHandler"));
            StringBuilder sb5 = new StringBuilder();
            sb5.append(strConcat2);
            sb5.append("mAllowGesture=");
            StringBuilder sbM4 = BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(sb5, pipResizeGestureHandler.mAllowGesture, printWriter, strConcat2, "mIsAttached="), pipResizeGestureHandler.mIsAttached, printWriter, strConcat2, "mIsEnabled="), pipResizeGestureHandler.mIsEnabled, printWriter, strConcat2, "mEnablePinchResize="), pipResizeGestureHandler.mEnablePinchResize, printWriter, strConcat2, "mEnableDragCornerResize="), pipResizeGestureHandler.mEnableDragCornerResize, printWriter, strConcat2, "mThresholdCrossed=");
            sbM4.append(pipResizeGestureHandler.mThresholdCrossed);
            printWriter.println(sbM4.toString());
            printWriter.println(strConcat2.concat("mOhmOffset=0"));
        }
    }
}
