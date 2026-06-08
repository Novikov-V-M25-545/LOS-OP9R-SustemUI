package com.android.systemui.shade;

import com.android.systemui.plugins.qs.QS;
import com.android.systemui.shade.QuickSettingsControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                QuickSettingsControllerImpl quickSettingsControllerImpl = (QuickSettingsControllerImpl) obj;
                if (!quickSettingsControllerImpl.mSplitShadeEnabled) {
                    quickSettingsControllerImpl.onExpansionStarted();
                    if (quickSettingsControllerImpl.getExpanded()) {
                        quickSettingsControllerImpl.flingQs(0.0f, 1, null, true);
                    } else if (quickSettingsControllerImpl.isExpansionEnabled()) {
                        quickSettingsControllerImpl.mLockscreenGestureLogger.write(195, 0, 0);
                        quickSettingsControllerImpl.flingQs(0.0f, 0, null, true);
                    }
                    break;
                }
                break;
            case 1:
                QS qs = ((QuickSettingsControllerImpl) obj).mQs;
                if (qs != null) {
                    qs.animateHeaderSlidingOut();
                }
                break;
            default:
                QuickSettingsControllerImpl quickSettingsControllerImpl2 = ((QuickSettingsControllerImpl.NsslOverscrollTopChangedListener) obj).this$0;
                quickSettingsControllerImpl2.mStackScrollerOverscrolling = false;
                QS qs2 = quickSettingsControllerImpl2.mQs;
                if (qs2 != null) {
                    qs2.setOverscrolling(false);
                }
                quickSettingsControllerImpl2.updateQsState$1();
                break;
        }
    }
}
