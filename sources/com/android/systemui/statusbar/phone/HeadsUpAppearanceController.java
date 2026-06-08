package com.android.systemui.statusbar.phone;

import android.util.MathUtils;
import android.view.View;
import com.android.internal.widget.ViewClippingUtil;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.HeadsUpStatusBarView;
import com.android.systemui.statusbar.headsup.shared.StatusBarNoHunBehavior;
import com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator;
import com.android.systemui.statusbar.notification.SourceType$Companion$from$1;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationIconInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.android.systemui.statusbar.notification.headsup.PinnedStatus;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationRoundnessManager;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.policy.Clock;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.util.ViewController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class HeadsUpAppearanceController extends ViewController implements OnHeadsUpChangedListener, DarkIconDispatcher.DarkReceiver, NotificationWakeUpCoordinator.WakeUpListener {
    public static final SourceType$Companion$from$1 HEADS_UP = SourceType$Companion$from$1.from("HeadsUp");
    public static final SourceType$Companion$from$1 PULSING = SourceType$Companion$from$1.from("Pulsing");
    float mAppearFraction;
    public final Clock mClockView;
    public final DarkIconDispatcher mDarkIconDispatcher;
    float mExpandedHeight;
    public final HeadsUpManager mHeadsUpManager;
    public final NotificationRoundnessManager mNotificationRoundnessManager;
    public final AnonymousClass1 mParentClippingParams;
    public final PhoneStatusBarTransitions mPhoneStatusBarTransitions;
    public final HeadsUpAppearanceController$$ExternalSyntheticLambda1 mSetExpandedHeight;
    public final HeadsUpAppearanceController$$ExternalSyntheticLambda0 mSetTrackingHeadsUp;
    public final ShadeViewController mShadeViewController;
    public final NotificationStackScrollLayoutController mStackScrollerController;
    public final StatusBarStateController mStatusBarStateController;
    public ExpandableNotificationRow mTrackedChild;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.HeadsUpAppearanceController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ViewClippingUtil.ClippingParameters {
        public final boolean shouldFinish(View view) {
            return view.getId() == R.id.status_bar;
        }
    }

    public HeadsUpAppearanceController(HeadsUpManager headsUpManager, StatusBarStateController statusBarStateController, PhoneStatusBarTransitions phoneStatusBarTransitions, KeyguardBypassController keyguardBypassController, NotificationWakeUpCoordinator notificationWakeUpCoordinator, DarkIconDispatcher darkIconDispatcher, KeyguardStateController keyguardStateController, CommandQueue commandQueue, NotificationStackScrollLayoutController notificationStackScrollLayoutController, ShadeViewController shadeViewController, NotificationRoundnessManager notificationRoundnessManager, HeadsUpStatusBarView headsUpStatusBarView, Clock clock, HeadsUpNotificationIconInteractor headsUpNotificationIconInteractor, Optional optional) {
        super(headsUpStatusBarView);
        HeadsUpAppearanceController$$ExternalSyntheticLambda0 headsUpAppearanceController$$ExternalSyntheticLambda0 = new HeadsUpAppearanceController$$ExternalSyntheticLambda0(0);
        headsUpAppearanceController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSetTrackingHeadsUp = headsUpAppearanceController$$ExternalSyntheticLambda0;
        HeadsUpAppearanceController$$ExternalSyntheticLambda1 headsUpAppearanceController$$ExternalSyntheticLambda1 = new HeadsUpAppearanceController$$ExternalSyntheticLambda1();
        headsUpAppearanceController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSetExpandedHeight = headsUpAppearanceController$$ExternalSyntheticLambda1;
        PinnedStatus pinnedStatus = PinnedStatus.NotPinned;
        this.mParentClippingParams = new AnonymousClass1();
        this.mNotificationRoundnessManager = notificationRoundnessManager;
        this.mHeadsUpManager = headsUpManager;
        this.mTrackedChild = shadeViewController.getShadeHeadsUpTracker$1().getTrackedHeadsUpNotification();
        NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
        this.mAppearFraction = notificationStackScrollLayout.mLastSentAppear;
        this.mExpandedHeight = notificationStackScrollLayout.mLastSentExpandedHeight;
        this.mStackScrollerController = notificationStackScrollLayoutController;
        this.mShadeViewController = shadeViewController;
        notificationStackScrollLayoutController.mHeadsUpAppearanceController = this;
        this.mClockView = clock;
        this.mDarkIconDispatcher = darkIconDispatcher;
        this.mStatusBarStateController = statusBarStateController;
        this.mPhoneStatusBarTransitions = phoneStatusBarTransitions;
    }

    public static void updateHeader(ExpandableNotificationRow expandableNotificationRow) {
        if (expandableNotificationRow.mHeaderVisibleAmount != 1.0f) {
            expandableNotificationRow.mHeaderVisibleAmount = 1.0f;
            for (NotificationContentView notificationContentView : expandableNotificationRow.mLayouts) {
                NotificationViewWrapper notificationViewWrapper = notificationContentView.mContractedWrapper;
                if (notificationViewWrapper != null) {
                    notificationViewWrapper.setHeaderVisibleAmount(1.0f);
                }
                NotificationViewWrapper notificationViewWrapper2 = notificationContentView.mHeadsUpWrapper;
                if (notificationViewWrapper2 != null) {
                    notificationViewWrapper2.setHeaderVisibleAmount(1.0f);
                }
                NotificationViewWrapper notificationViewWrapper3 = notificationContentView.mExpandedWrapper;
                if (notificationViewWrapper3 != null) {
                    notificationViewWrapper3.setHeaderVisibleAmount(1.0f);
                }
            }
            NotificationChildrenContainer notificationChildrenContainer = expandableNotificationRow.mChildrenContainer;
            if (notificationChildrenContainer != null) {
                notificationChildrenContainer.mHeaderVisibleAmount = 1.0f;
                notificationChildrenContainer.mCurrentHeaderTranslation = (int) (0.0f * notificationChildrenContainer.mTranslationForHeader);
            }
            expandableNotificationRow.notifyHeightChanged(false);
        }
    }

    public PinnedStatus getPinnedStatus() {
        return PinnedStatus.NotPinned;
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher.DarkReceiver
    public final void onDarkChanged(ArrayList arrayList, float f, int i) {
        StatusBarNoHunBehavior.assertInLegacyMode();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator.WakeUpListener
    public final void onFullyHiddenChanged(boolean z) {
        StatusBarNoHunBehavior.assertInLegacyMode();
        throw null;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public final void onHeadsUpPinned(NotificationEntry notificationEntry) {
        updateHeader(notificationEntry.row);
        updateHeadsUpAndPulsingRoundness(notificationEntry.row);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public final void onHeadsUpStateChanged(NotificationEntry notificationEntry, boolean z) {
        updateHeadsUpAndPulsingRoundness(notificationEntry.row);
        PhoneStatusBarTransitions phoneStatusBarTransitions = this.mPhoneStatusBarTransitions;
        phoneStatusBarTransitions.mIsHeadsUp = z;
        phoneStatusBarTransitions.applyMode(phoneStatusBarTransitions.mMode, false);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
    public final void onHeadsUpUnPinned(NotificationEntry notificationEntry) {
        updateHeader(notificationEntry.row);
        updateHeadsUpAndPulsingRoundness(notificationEntry.row);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        ((HeadsUpManagerImpl) this.mHeadsUpManager).addListener(this);
        ShadeViewController shadeViewController = this.mShadeViewController;
        shadeViewController.getShadeHeadsUpTracker$1().addTrackingHeadsUpListener(this.mSetTrackingHeadsUp);
        shadeViewController.getShadeHeadsUpTracker$1().setHeadsUpAppearanceController(this);
        this.mStackScrollerController.mView.mExpandedHeightListeners.add(this.mSetExpandedHeight);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        ((HeadsUpManagerImpl) this.mHeadsUpManager).mListeners.remove(this);
        ShadeViewController shadeViewController = this.mShadeViewController;
        shadeViewController.getShadeHeadsUpTracker$1().removeTrackingHeadsUpListener(this.mSetTrackingHeadsUp);
        shadeViewController.getShadeHeadsUpTracker$1().setHeadsUpAppearanceController(null);
        this.mStackScrollerController.mView.mExpandedHeightListeners.remove(this.mSetExpandedHeight);
    }

    public final void updateHeadsUpAndPulsingRoundness(ExpandableNotificationRow expandableNotificationRow) {
        boolean z = expandableNotificationRow == this.mTrackedChild;
        boolean zIsPinned = expandableNotificationRow.mPinnedStatus.isPinned();
        SourceType$Companion$from$1 sourceType$Companion$from$1 = HEADS_UP;
        if (zIsPinned || expandableNotificationRow.mHeadsupDisappearRunning || z) {
            float fSaturate = MathUtils.saturate(1.0f - this.mAppearFraction);
            expandableNotificationRow.requestRoundness(fSaturate, fSaturate, sourceType$Companion$from$1, expandableNotificationRow.getRoundableState().targetView.isShown());
        } else {
            expandableNotificationRow.requestRoundnessReset(sourceType$Companion$from$1);
        }
        if (this.mNotificationRoundnessManager.mRoundForPulsingViews) {
            boolean zShowingPulsing = expandableNotificationRow.showingPulsing();
            SourceType$Companion$from$1 sourceType$Companion$from$12 = PULSING;
            if (zShowingPulsing) {
                expandableNotificationRow.requestRoundness(1.0f, 1.0f, sourceType$Companion$from$12, expandableNotificationRow.getRoundableState().targetView.isShown());
            } else {
                expandableNotificationRow.requestRoundnessReset(sourceType$Companion$from$12);
            }
        }
    }

    public void setAnimationsEnabled(boolean z) {
    }
}
