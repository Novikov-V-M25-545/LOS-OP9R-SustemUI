package com.android.wm.shell.onehanded;

import android.content.ContentResolver;
import android.provider.Settings;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import java.io.PrintWriter;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OneHandedController$$ExternalSyntheticLambda8 implements BiConsumer {
    public /* synthetic */ OneHandedController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        OneHandedController oneHandedController = this.f$0;
        PrintWriter printWriter = (PrintWriter) obj;
        printWriter.println();
        printWriter.println("OneHandedController");
        printWriter.print("  mOffSetFraction=");
        printWriter.println(oneHandedController.mOffSetFraction);
        printWriter.print("  mLockedDisabled=");
        printWriter.println(oneHandedController.mLockedDisabled);
        printWriter.print("  mUserId=");
        printWriter.println(oneHandedController.mUserId);
        printWriter.print("  isShortcutEnabled=");
        printWriter.println(oneHandedController.isShortcutEnabled());
        printWriter.print("  mIsSwipeToNotificationEnabled=");
        printWriter.println(oneHandedController.mIsSwipeToNotificationEnabled);
        OneHandedDisplayAreaOrganizer oneHandedDisplayAreaOrganizer = oneHandedController.mDisplayAreaOrganizer;
        if (oneHandedDisplayAreaOrganizer != null) {
            printWriter.println("OneHandedDisplayAreaOrganizer");
            printWriter.print("  mDisplayLayout.rotation()=");
            printWriter.println(oneHandedDisplayAreaOrganizer.mDisplayLayout.mRotation);
            printWriter.print("  mDisplayAreaTokenMap=");
            printWriter.println(oneHandedDisplayAreaOrganizer.mDisplayAreaTokenMap);
            printWriter.print("  mDefaultDisplayBounds=");
            printWriter.println(oneHandedDisplayAreaOrganizer.mDefaultDisplayBounds);
            printWriter.print("  mIsReady=");
            printWriter.println(oneHandedDisplayAreaOrganizer.mIsReady);
            printWriter.print("  mLastVisualDisplayBounds=");
            printWriter.println(oneHandedDisplayAreaOrganizer.mLastVisualDisplayBounds);
            printWriter.print("  mLastVisualOffset=");
            printWriter.println(oneHandedDisplayAreaOrganizer.mLastVisualOffset);
            OneHandedAnimationController oneHandedAnimationController = oneHandedDisplayAreaOrganizer.mAnimationController;
            if (oneHandedAnimationController != null) {
                printWriter.println("OneHandedAnimationControllerstates: ");
                printWriter.print("  mAnimatorMap=");
                printWriter.println(oneHandedAnimationController.mAnimatorMap);
                OneHandedSurfaceTransactionHelper oneHandedSurfaceTransactionHelper = oneHandedAnimationController.mSurfaceTransactionHelper;
                if (oneHandedSurfaceTransactionHelper != null) {
                    printWriter.println("OneHandedSurfaceTransactionHelperstates: ");
                    printWriter.print("  mEnableCornerRadius=");
                    printWriter.println(oneHandedSurfaceTransactionHelper.mEnableCornerRadius);
                    printWriter.print("  mCornerRadiusAdjustment=");
                    printWriter.println(oneHandedSurfaceTransactionHelper.mCornerRadiusAdjustment);
                    printWriter.print("  mCornerRadius=");
                    printWriter.println(oneHandedSurfaceTransactionHelper.mCornerRadius);
                }
            }
        }
        OneHandedTouchHandler oneHandedTouchHandler = oneHandedController.mTouchHandler;
        if (oneHandedTouchHandler != null) {
            printWriter.println("OneHandedTouchHandler");
            printWriter.print("  mLastUpdatedBounds=");
            printWriter.println(oneHandedTouchHandler.mLastUpdatedBounds);
        }
        OneHandedTimeoutHandler oneHandedTimeoutHandler = oneHandedController.mTimeoutHandler;
        if (oneHandedTimeoutHandler != null) {
            printWriter.println("OneHandedTimeoutHandler");
            printWriter.print("  sTimeout=");
            printWriter.println(oneHandedTimeoutHandler.mTimeout);
            printWriter.print("  sListeners=");
            printWriter.println(oneHandedTimeoutHandler.mListeners);
        }
        if (oneHandedController.mState != null) {
            StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "OneHandedState", "  sCurrentState=");
            sbM.append(OneHandedState.sCurrentState);
            printWriter.println(sbM.toString());
        }
        OneHandedTutorialHandler oneHandedTutorialHandler = oneHandedController.mTutorialHandler;
        if (oneHandedTutorialHandler != null) {
            printWriter.println("OneHandedTutorialHandler");
            printWriter.print("  isAttached=");
            printWriter.println(oneHandedTutorialHandler.isAttached());
            printWriter.print("  mCurrentState=");
            printWriter.println(oneHandedTutorialHandler.mCurrentState);
            printWriter.print("  mDisplayBounds=");
            printWriter.println(oneHandedTutorialHandler.mDisplayBounds);
            printWriter.print("  mTutorialAreaHeight=");
            printWriter.println(oneHandedTutorialHandler.mTutorialAreaHeight);
            printWriter.print("  mAlphaTransitionStart=");
            printWriter.println(oneHandedTutorialHandler.mAlphaTransitionStart);
            printWriter.print("  mAlphaAnimationDurationMs=");
            printWriter.println(oneHandedTutorialHandler.mAlphaAnimationDurationMs);
            BackgroundWindowManager backgroundWindowManager = oneHandedTutorialHandler.mBackgroundWindowManager;
            printWriter.println("BackgroundWindowManager");
            printWriter.print("  mDisplayBounds=");
            printWriter.println(backgroundWindowManager.mDisplayBounds);
            printWriter.print("  mViewHost=");
            printWriter.println(backgroundWindowManager.mViewHost);
            printWriter.print("  mLeash=");
            printWriter.println(backgroundWindowManager.mLeash);
            printWriter.print("  mBackgroundView=");
            printWriter.println(backgroundWindowManager.mBackgroundView);
        }
        OneHandedAccessibilityUtil oneHandedAccessibilityUtil = oneHandedController.mOneHandedAccessibilityUtil;
        if (oneHandedAccessibilityUtil != null) {
            printWriter.println("OneHandedAccessibilityUtil");
            printWriter.print("  mPackageName=");
            printWriter.println(oneHandedAccessibilityUtil.mPackageName);
            printWriter.print("  mDescription=");
            printWriter.println(oneHandedAccessibilityUtil.mDescription);
        }
        OneHandedSettingsUtil oneHandedSettingsUtil = oneHandedController.mOneHandedSettingsUtil;
        ContentResolver contentResolver = oneHandedController.mContext.getContentResolver();
        int i = oneHandedController.mUserId;
        oneHandedSettingsUtil.getClass();
        printWriter.println("OneHandedSettingsUtil");
        printWriter.print("  isOneHandedModeEnable=");
        printWriter.println(OneHandedSettingsUtil.getSettingsOneHandedModeEnabled(contentResolver, i));
        printWriter.print("  isSwipeToNotificationEnabled=");
        printWriter.println(OneHandedSettingsUtil.getSettingsSwipeToNotificationEnabled(contentResolver, i));
        printWriter.print("  oneHandedTimeOut=");
        printWriter.println(Settings.Secure.getIntForUser(contentResolver, "one_handed_mode_timeout", 8, i));
        printWriter.print("  tapsAppToExit=");
        printWriter.println(Settings.Secure.getIntForUser(contentResolver, "taps_app_to_exit", 1, i) == 1);
        printWriter.print("  shortcutActivated=");
        printWriter.println(Settings.Secure.getIntForUser(contentResolver, "one_handed_mode_activated", 0, i) == 1);
        printWriter.print("  tutorialShownCounts=");
        printWriter.println(Settings.Secure.getIntForUser(contentResolver, "one_handed_tutorial_show_count", 0, i));
    }
}
