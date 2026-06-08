package com.android.systemui.shade;

import com.android.systemui.plugins.qs.QS;
import com.android.systemui.shade.QuickSettingsControllerImpl;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$$ExternalSyntheticLambda6 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ QuickSettingsControllerImpl$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                QuickSettingsControllerImpl quickSettingsControllerImpl = (QuickSettingsControllerImpl) obj2;
                quickSettingsControllerImpl.mExpansionEnabledPolicy = ((Boolean) obj).booleanValue();
                QS qs = quickSettingsControllerImpl.mQs;
                if (qs != null) {
                    qs.setHeaderClickable(quickSettingsControllerImpl.isExpansionEnabled());
                }
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                QS qs2 = ((QuickSettingsControllerImpl) obj2).mQs;
                if (qs2 != null) {
                    qs2.setShouldUpdateSquishinessOnMedia(zBooleanValue);
                }
                break;
            case 2:
                QuickSettingsControllerImpl quickSettingsControllerImpl2 = (QuickSettingsControllerImpl) obj2;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                if (quickSettingsControllerImpl2.isQsFragmentCreated()) {
                    if (zBooleanValue2) {
                        quickSettingsControllerImpl2.mAnimateNextNotificationBounds = true;
                        quickSettingsControllerImpl2.mNotificationBoundsAnimationDuration = 360L;
                        quickSettingsControllerImpl2.mNotificationBoundsAnimationDelay = 0L;
                    }
                    quickSettingsControllerImpl2.setClippingBounds();
                }
                break;
            case 3:
                ((Integer) obj).intValue();
                ((QuickSettingsControllerImpl) obj2).updateExpansionEnabledAmbient();
                break;
            default:
                QuickSettingsControllerImpl.QsFragmentListener qsFragmentListener = (QuickSettingsControllerImpl.QsFragmentListener) obj2;
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue3 = bool.booleanValue();
                QuickSettingsControllerImpl quickSettingsControllerImpl3 = qsFragmentListener.this$0;
                boolean z = false;
                if (zBooleanValue3 != quickSettingsControllerImpl3.mLastMediaVisibility) {
                    quickSettingsControllerImpl3.mLastMediaVisibility = bool.booleanValue();
                    ((NotificationPanelViewController) quickSettingsControllerImpl3.mPanelViewControllerLazy.get()).positionClockAndNotifications(false);
                }
                if (ShadeWindowGoesAround.FLAG.isTrue() && qsFragmentListener.mLastDisplayIdWithMediaVisibilityChange != quickSettingsControllerImpl3.mPanelView.getContext().getDisplayId()) {
                    qsFragmentListener.mLastDisplayIdWithMediaVisibilityChange = quickSettingsControllerImpl3.mPanelView.getContext().getDisplayId();
                    z = true;
                }
                if (quickSettingsControllerImpl3.mQs.isHeaderShown() && !z) {
                    quickSettingsControllerImpl3.mAnimateNextNotificationBounds = true;
                    quickSettingsControllerImpl3.mNotificationBoundsAnimationDuration = 360L;
                    quickSettingsControllerImpl3.mNotificationBoundsAnimationDelay = 0L;
                    quickSettingsControllerImpl3.mNotificationStackScrollLayoutController.mView.mAnimateNextTopPaddingChange = true;
                    break;
                }
                break;
        }
    }
}
