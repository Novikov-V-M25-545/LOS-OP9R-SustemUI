package com.android.wm.shell.bubbles;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.Icon;
import android.os.UserHandle;
import android.util.Log;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$BubblesImpl$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ BubbleController.BubblesImpl f$0;
    public /* synthetic */ Intent f$1;
    public /* synthetic */ UserHandle f$2;
    public /* synthetic */ Icon f$3;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        BubbleController.BubblesImpl bubblesImpl = this.f$0;
        Intent intent = this.f$1;
        UserHandle userHandle = this.f$2;
        Icon icon = this.f$3;
        BubbleController bubbleController = bubblesImpl.this$0;
        BubbleData bubbleData = bubbleController.mBubbleData;
        if (intent == null || intent.getPackage() == null) {
            StringBuilder sb = new StringBuilder("Notes bubble failed to show, invalid intent: ");
            sb.append(intent);
            if (intent != null) {
                str = " with package: " + intent.getPackage();
            } else {
                str = " ";
            }
            sb.append(str);
            Log.w("Bubbles", sb.toString());
            return;
        }
        String noteBubbleKeyForApp = Bubble.getNoteBubbleKeyForApp(intent.getPackage(), userHandle);
        PackageManager packageManagerForUser = BubbleController.getPackageManagerForUser(userHandle.getIdentifier(), bubbleController.mContext);
        bubbleController.mResizabilityChecker.getClass();
        if (BubbleResizabilityChecker.isResizableActivity(intent, packageManagerForUser, noteBubbleKeyForApp)) {
            Bubble bubbleInStackWithKey = bubbleData.getBubbleInStackWithKey(noteBubbleKeyForApp);
            BubbleStackView bubbleStackView = bubbleController.mStackView;
            BubbleLog.d$default(4, "BubbleController.showOrHideNotesBubble() key=%s existingAppBubble=%s  stackVisibility=%s statusBarShade=%s", new Object[]{noteBubbleKeyForApp, bubbleInStackWithKey, bubbleStackView != null ? Integer.valueOf(bubbleStackView.getVisibility()) : "null", Boolean.valueOf(bubbleController.mIsStatusBarShade)});
            if (bubbleInStackWithKey != null) {
                BubbleViewProvider bubbleViewProvider = bubbleData.mSelectedBubble;
                if (!bubbleData.mExpanded) {
                    BubbleLog.d$default(4, "BubbleController.showOrHideNotesBubble() %s", new Object[]{noteBubbleKeyForApp});
                    bubbleData.setSelectedBubbleAndExpandStack(bubbleInStackWithKey);
                    return;
                } else if (bubbleViewProvider != null && noteBubbleKeyForApp.equals(bubbleViewProvider.getKey())) {
                    BubbleLog.d$default(4, "BubbleController.showOrHideNotesBubble() collapseStack for %s", new Object[]{noteBubbleKeyForApp});
                    bubbleController.collapseStack();
                    return;
                } else {
                    BubbleLog.d$default(4, "BubbleController.showOrHideNotesBubble() setSelected for %s", new Object[]{noteBubbleKeyForApp});
                    bubbleData.setSelectedBubbleInternal(bubbleInStackWithKey);
                    bubbleData.dispatchPendingChanges();
                    return;
                }
            }
            Bubble overflowBubbleWithKey = bubbleData.getOverflowBubbleWithKey(noteBubbleKeyForApp);
            if (overflowBubbleWithKey != null) {
                bubbleData.dismissBubbleWithKey(5, noteBubbleKeyForApp);
                overflowBubbleWithKey.mIntent = intent;
            } else {
                ShellExecutor shellExecutor = bubbleController.mMainExecutor;
                ShellExecutor shellExecutor2 = bubbleController.mBackgroundExecutor;
                String noteBubbleKeyForApp2 = Bubble.getNoteBubbleKeyForApp(intent.getPackage(), userHandle);
                Bubble bubble = new Bubble();
                bubble.mAppUid = -1;
                bubble.mGroupKey = null;
                bubble.mLocusId = null;
                bubble.mFlags = 0;
                bubble.mUser = userHandle;
                bubble.mIcon = icon;
                bubble.mType = Bubble.BubbleType.TYPE_NOTE;
                bubble.mKey = noteBubbleKeyForApp2;
                bubble.mShowBubbleUpdateDot = false;
                bubble.mMainExecutor = shellExecutor;
                bubble.mBgExecutor = shellExecutor2;
                bubble.mTaskId = -1;
                bubble.mIntent = intent;
                bubble.mDesiredHeight = Integer.MAX_VALUE;
                bubble.mPackageName = intent.getPackage();
                overflowBubbleWithKey = bubble;
            }
            BubbleLog.d$default(4, "BubbleController.showOrHideNotesBubble() inflateAndAdd %s", new Object[]{noteBubbleKeyForApp});
            overflowBubbleWithKey.setShouldAutoExpand(true);
            bubbleController.inflateAndAdd(overflowBubbleWithKey, true, false);
        }
    }
}
