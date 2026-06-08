package com.android.wm.shell.transition;

import android.graphics.Insets;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.InsetsSource;
import android.view.InsetsState;
import android.window.TransitionInfo;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.shared.TransitionUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TransitionAnimationHelper {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RoundedContentPerDisplay implements DisplayInsetsController.OnInsetsChangedListener {
        public Rect mBounds;

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public final void insetsChanged(InsetsState insetsState) {
            Insets insetsMax = Insets.NONE;
            for (int iSourceSize = insetsState.sourceSize() - 1; iSourceSize >= 0; iSourceSize--) {
                InsetsSource insetsSourceSourceAt = insetsState.sourceAt(iSourceSize);
                if (insetsSourceSourceAt.hasFlags(2)) {
                    Rect displayFrame = insetsState.getDisplayFrame();
                    insetsMax = Insets.max(insetsSourceSourceAt.calculateInsets(displayFrame, displayFrame, false), insetsMax);
                }
            }
            this.mBounds.set(insetsState.getDisplayFrame());
            this.mBounds.inset(insetsMax);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RoundedContentTracker implements DisplayController.OnDisplaysChangedListener {
        public DisplayController mDisplayController;
        public DisplayInsetsController mDisplayInsetsController;
        public SparseArray mPerDisplay;

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onDisplayAdded(int i) {
            RoundedContentPerDisplay roundedContentPerDisplay = new RoundedContentPerDisplay();
            Rect rect = new Rect();
            roundedContentPerDisplay.mBounds = rect;
            VarHandle.storeStoreFence();
            this.mDisplayInsetsController.addInsetsChangedListener(i, roundedContentPerDisplay);
            this.mPerDisplay.put(i, roundedContentPerDisplay);
            DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(i);
            rect.set(0, 0, displayLayout.mWidth, displayLayout.mHeight);
        }

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onDisplayRemoved(int i) {
            RoundedContentPerDisplay roundedContentPerDisplay = (RoundedContentPerDisplay) this.mPerDisplay.removeReturnOld(i);
            if (roundedContentPerDisplay != null) {
                this.mDisplayInsetsController.removeInsetsChangedListener(i, roundedContentPerDisplay);
            }
        }
    }

    public static int getTransitionTypeFromInfo(TransitionInfo transitionInfo) {
        int type = transitionInfo.getType();
        if ((type == 13 || type == 14) && !transitionInfo.getChanges().isEmpty()) {
            return TransitionUtil.isOpeningMode(((TransitionInfo.Change) transitionInfo.getChanges().get(0)).getMode()) ? 1 : 2;
        }
        if (type == 1) {
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                if ((change.getTaskInfo() == null && !change.hasFlags(32)) || TransitionUtil.isOrderOnly(change)) {
                    if (change.getTaskInfo() == null || !change.hasFlags(65826)) {
                        if (change.getMode() == 1) {
                            return type;
                        }
                    }
                }
            }
            return 2;
        }
        return type;
    }

    public static boolean isCoveredByOpaqueFullscreenChange(TransitionInfo.Change change, TransitionInfo transitionInfo) {
        boolean z;
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            TransitionInfo.Change change2 = (TransitionInfo.Change) it.next();
            if (change2 == change) {
                return false;
            }
            if ((change2.getFlags() & 4) == 0 && change2.getTaskInfo() != null) {
                z = true;
                if (change2.getTaskInfo().getWindowingMode() == 1) {
                    break;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.view.animation.Animation loadAttributeAnimation(int r18, android.window.TransitionInfo r19, android.window.TransitionInfo.Change r20, int r21, com.android.internal.policy.TransitionAnimation r22, boolean r23) {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.transition.TransitionAnimationHelper.loadAttributeAnimation(int, android.window.TransitionInfo, android.window.TransitionInfo$Change, int, com.android.internal.policy.TransitionAnimation, boolean):android.view.animation.Animation");
    }
}
