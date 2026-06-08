package com.android.wm.shell.pip.phone;

import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.MagnificationImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import java.io.PrintWriter;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ PipController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        PipController pipController = this.f$0;
        PrintWriter printWriter = (PrintWriter) obj;
        printWriter.println("PipController");
        PhonePipMenuController phonePipMenuController = pipController.mMenuController;
        phonePipMenuController.getClass();
        printWriter.println("  PhonePipMenuController");
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("    mMenuState="), phonePipMenuController.mMenuState, printWriter, "    mPipMenuView=");
        sbM.append(phonePipMenuController.mPipMenuView);
        printWriter.println(sbM.toString());
        printWriter.println("    mListeners=" + phonePipMenuController.mListeners.size());
        PipTouchHandler pipTouchHandler = pipController.mTouchHandler;
        pipTouchHandler.getClass();
        printWriter.println("  PipTouchHandler");
        StringBuilder sbM2 = MagnificationImpl$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("    mMenuState="), pipTouchHandler.mMenuState, printWriter, "    mIsImeShowing="), pipTouchHandler.mIsImeShowing, printWriter, "    mImeHeight="), pipTouchHandler.mImeHeight, printWriter, "    mIsShelfShowing="), pipTouchHandler.mIsShelfShowing, printWriter, "    mShelfHeight="), pipTouchHandler.mShelfHeight, printWriter, "    mSavedSnapFraction="), pipTouchHandler.mSavedSnapFraction, printWriter, "    mMovementBoundsExtraOffsets=");
        sbM2.append(pipTouchHandler.mMovementBoundsExtraOffsets);
        printWriter.println(sbM2.toString());
        pipTouchHandler.mPipBoundsAlgorithm.dump$1("    ", printWriter);
        PipTouchState pipTouchState = pipTouchHandler.mTouchState;
        pipTouchState.getClass();
        String strConcat = "    ".concat("  ");
        printWriter.println("    ".concat("PipTouchState"));
        StringBuilder sb = new StringBuilder();
        sb.append(strConcat);
        sb.append("mAllowTouches=");
        StringBuilder sbM3 = BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(sb, pipTouchState.mAllowTouches, printWriter, strConcat, "mAllowInputEvents="), pipTouchState.mAllowInputEvents, printWriter, strConcat, "mActivePointerId=");
        sbM3.append(pipTouchState.mActivePointerId);
        printWriter.println(sbM3.toString());
        printWriter.println(strConcat + "mLastTouchDisplayId=" + pipTouchState.mLastTouchDisplayId);
        printWriter.println(strConcat + "mDownTouch=" + pipTouchState.mDownTouch);
        printWriter.println(strConcat + "mDownDelta=" + pipTouchState.mDownDelta);
        printWriter.println(strConcat + "mLastTouch=" + pipTouchState.mLastTouch);
        printWriter.println(strConcat + "mLastDelta=" + pipTouchState.mLastDelta);
        printWriter.println(strConcat + "mVelocity=" + pipTouchState.mVelocity);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strConcat);
        sb2.append("mIsUserInteracting=");
        KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(sb2, pipTouchState.mIsUserInteracting, printWriter, strConcat, "mIsDragging="), pipTouchState.mIsDragging, printWriter, strConcat, "mStartedDragging="), pipTouchState.mStartedDragging, printWriter, strConcat, "mAllowDraggingOffscreen="), pipTouchState.mAllowDraggingOffscreen, printWriter);
        PipResizeGestureHandler pipResizeGestureHandler = pipTouchHandler.mPipResizeGestureHandler;
        if (pipResizeGestureHandler != null) {
            String strConcat2 = "    ".concat("  ");
            printWriter.println("    ".concat("PipResizeGestureHandler"));
            StringBuilder sb3 = new StringBuilder();
            sb3.append(strConcat2);
            sb3.append("mAllowGesture=");
            StringBuilder sbM4 = BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(sb3, pipResizeGestureHandler.mAllowGesture, printWriter, strConcat2, "mIsAttached="), pipResizeGestureHandler.mIsAttached, printWriter, strConcat2, "mIsEnabled="), pipResizeGestureHandler.mIsEnabled, printWriter, strConcat2, "mEnablePinchResize="), pipResizeGestureHandler.mEnablePinchResize, printWriter, strConcat2, "mThresholdCrossed="), pipResizeGestureHandler.mThresholdCrossed, printWriter, strConcat2, "mOhmOffset=");
            sbM4.append(pipResizeGestureHandler.mOhmOffset);
            printWriter.println(sbM4.toString());
            printWriter.println(strConcat2 + "mMinSize=" + pipResizeGestureHandler.mMinSize);
            printWriter.println(strConcat2 + "mMaxSize=" + pipResizeGestureHandler.mMaxSize);
        }
        pipController.mPipBoundsAlgorithm.dump$1("  ", printWriter);
        pipController.mPipTaskOrganizer.dump$1("  ", printWriter);
        pipController.mPipBoundsState.dump$1("  ", printWriter);
        PipInputConsumer pipInputConsumer = pipController.mPipInputConsumer;
        pipInputConsumer.getClass();
        printWriter.println("  PipInputConsumer");
        KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("    registered="), pipInputConsumer.mInputEventReceiver != null, printWriter);
        pipController.mPipDisplayLayoutState.dump(printWriter);
    }
}
