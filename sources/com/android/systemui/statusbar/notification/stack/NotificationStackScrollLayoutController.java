package com.android.systemui.statusbar.notification.stack;

import android.animation.ObjectAnimator;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Trace;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import com.android.app.animation.Interpolators;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.accessibility.MagnificationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.controls.ui.controller.KeyguardMediaController;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.notification.ColorUpdateLogger;
import com.android.systemui.statusbar.notification.DynamicPrivacyController;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineDumpable;
import com.android.systemui.statusbar.notification.collection.PipelineDumper;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.provider.NotificationDismissibilityProviderImpl;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManagerImpl;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.statusbar.notification.headsup.HeadsUpAnimationEvent;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.android.systemui.statusbar.notification.init.NotificationsController;
import com.android.systemui.statusbar.notification.row.ActivatableNotificationView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.row.NotificationGutsManager;
import com.android.systemui.statusbar.notification.row.NotificationSnooze;
import com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManagerImpl;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;
import com.android.systemui.statusbar.phone.HeadsUpAppearanceController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionController;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;
import com.android.wm.shell.R;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationStackScrollLayoutController implements Dumpable {
    public static final boolean DEBUG = Log.isLoggable("StackScrollerController", 3);
    public static final AnonymousClass2 HIDE_ALPHA_PROPERTY;
    public static final AnonymousClass2 HIDE_DURING_REBINDING_PROPERTY;
    public ActivityStarter mActivityStarter;
    public boolean mAllowLongPress;
    public int mBarState;
    public ColorUpdateLogger mColorUpdateLogger;
    public ConfigurationController mConfigurationController;
    ConfigurationController.ConfigurationListener mConfigurationListener;
    public NotificationDismissibilityProviderImpl mDismissibilityProvider;
    public DynamicPrivacyController mDynamicPrivacyController;
    public FalsingCollector mFalsingCollector;
    public FalsingManager mFalsingManager;
    public GroupExpansionManagerImpl mGroupExpansionManager;
    public HeadsUpAppearanceController mHeadsUpAppearanceController;
    public HeadsUpManager mHeadsUpManager;
    public ObjectAnimator mHideAlphaAnimator;
    public InteractionJankMonitor mJankMonitor;
    public KeyguardMediaController mKeyguardMediaController;
    public NotificationStackScrollLayoutController$$ExternalSyntheticLambda0 mLockscreenModeChangedListener;
    public AnonymousClass7 mLockscreenUserChangeListener;
    public NotificationLockscreenUserManager mLockscreenUserManager;
    public NotificationStackScrollLogger mLogger;
    public ExpandableView mLongPressedView;
    public MagneticNotificationRowManagerImpl mMagneticNotificationRowManager;
    public float mMaxAlphaForGlanceableHub;
    public float mMaxAlphaForKeyguard;
    public String mMaxAlphaForKeyguardSource;
    public float mMaxAlphaForRebind;
    public float mMaxAlphaForUnhide;
    public float mMaxAlphaFromView;
    public AnonymousClass8 mMenuEventListener;
    public MetricsLogger mMetricsLogger;
    public NotifCollection mNotifCollection;
    NotificationSwipeHelper.NotificationCallback mNotificationCallback;
    public NotificationGutsManager mNotificationGutsManager;
    public NotificationListContainerImpl mNotificationListContainer;
    public NotificationRoundnessManager mNotificationRoundnessManager;
    public NotificationStackSizeCalculator mNotificationStackSizeCalculator;
    public NotificationsController mNotificationsController;
    View.OnAttachStateChangeListener mOnAttachStateChangeListener;
    public AnonymousClass11 mOnHeadsUpChangedListener;
    public PowerInteractor mPowerInteractor;
    public ObjectAnimator mRebindAlphaAnimator;
    public NotificationSectionsManager mSectionsManager;
    public SensitiveNotificationProtectionController mSensitiveNotificationProtectionController;
    public AnonymousClass4 mSensitiveStateChangedListener;
    public ShadeController mShadeController;
    public AnonymousClass6 mStateListener;
    public StatusBarStateControllerImpl mStatusBarStateController;
    public NotificationSwipeHelper mSwipeHelper;
    public TouchHandler mTouchHandler;
    public UiEventLogger mUiEventLogger;
    public NotificationStackScrollLayout mView;
    public NotificationVisibilityProvider mVisibilityProvider;
    public Map mVisibleStatusBarChips;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.this$0.mColorUpdateLogger.getClass();
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            notificationStackScrollLayoutController.mConfigurationController.addCallback(notificationStackScrollLayoutController.mConfigurationListener);
            NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = this.this$0;
            int i = notificationStackScrollLayoutController2.mStatusBarStateController.mState;
            if (i != notificationStackScrollLayoutController2.mBarState) {
                notificationStackScrollLayoutController2.mStateListener.onStateChanged(i);
                this.this$0.mStateListener.onStatePostChange();
            }
            NotificationStackScrollLayoutController notificationStackScrollLayoutController3 = this.this$0;
            StatusBarStateControllerImpl statusBarStateControllerImpl = notificationStackScrollLayoutController3.mStatusBarStateController;
            AnonymousClass6 anonymousClass6 = notificationStackScrollLayoutController3.mStateListener;
            synchronized (statusBarStateControllerImpl.mListeners) {
                statusBarStateControllerImpl.addListenerInternalLocked(anonymousClass6, 2);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            this.this$0.mColorUpdateLogger.getClass();
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            notificationStackScrollLayoutController.mConfigurationController.removeCallback(notificationStackScrollLayoutController.mConfigurationListener);
            NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = this.this$0;
            notificationStackScrollLayoutController2.mStatusBarStateController.removeCallback((StatusBarStateController.StateListener) notificationStackScrollLayoutController2.mStateListener);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$11, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass11 implements OnHeadsUpChangedListener {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
        public final void onHeadsUpPinnedModeChanged(boolean z) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0.mView;
            notificationStackScrollLayout.mInHeadsUpPinnedMode = z;
            notificationStackScrollLayout.updateClipping$1();
        }

        @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
        public final void onHeadsUpStateChanged(NotificationEntry notificationEntry, boolean z) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            HeadsUpManagerImpl.HeadsUpEntry topHeadsUpEntry = ((HeadsUpManagerImpl) notificationStackScrollLayoutController.mHeadsUpManager).getTopHeadsUpEntry();
            NotificationEntry notificationEntry2 = topHeadsUpEntry != null ? topHeadsUpEntry.mEntry : null;
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            notificationStackScrollLayout.mTopHeadsUpRow = notificationEntry2 != null ? notificationEntry2.row : null;
            Iterator it = notificationStackScrollLayout.mHeadsUpHeightChangedListeners.listeners.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            notificationStackScrollLayoutController.generateHeadsUpAnimation(notificationEntry, z);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$12, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass12 implements NotifCollectionListener {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryUpdated(NotificationEntry notificationEntry) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0.mView;
            notificationStackScrollLayout.getClass();
            if (!notificationEntry.rowExists() || notificationEntry.mSbn.isClearable()) {
                return;
            }
            ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
            boolean z = notificationStackScrollLayout.mIsExpanded || NotificationStackScrollLayout.isPinnedHeadsUp(expandableNotificationRow);
            NotificationMenuRowPlugin notificationMenuRowPlugin = expandableNotificationRow.mMenuRow;
            if (notificationMenuRowPlugin != null) {
                notificationStackScrollLayout.mSwipeHelper.snapChildIfNeeded(expandableNotificationRow, notificationMenuRowPlugin.isMenuVisible() ? expandableNotificationRow.getTranslation() : 0.0f, z);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends Property {
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Class cls, String str, int i) {
            super(cls, str);
            this.$r8$classId = i;
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    return Float.valueOf(((NotificationStackScrollLayoutController) obj).mMaxAlphaForUnhide);
                default:
                    return Float.valueOf(((NotificationStackScrollLayoutController) obj).mMaxAlphaForRebind);
            }
        }

        @Override // android.util.Property
        public final void set(Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case 0:
                    NotificationStackScrollLayoutController notificationStackScrollLayoutController = (NotificationStackScrollLayoutController) obj;
                    notificationStackScrollLayoutController.mMaxAlphaForUnhide = ((Float) obj2).floatValue();
                    notificationStackScrollLayoutController.updateAlpha();
                    break;
                default:
                    NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = (NotificationStackScrollLayoutController) obj;
                    notificationStackScrollLayoutController2.mMaxAlphaForRebind = ((Float) obj2).floatValue();
                    notificationStackScrollLayoutController2.updateAlpha();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements Runnable {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.updateSensitivenessWithAnimation(false);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            this.this$0.mNotificationStackSizeCalculator.updateResources();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            this.this$0.mView.mSectionsManager.reinflateViews();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            ColorUpdateLogger colorUpdateLogger = notificationStackScrollLayoutController.mColorUpdateLogger;
            notificationStackScrollLayoutController.mConfigurationController.getNightModeName();
            colorUpdateLogger.getClass();
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            int dimensionPixelSize = notificationStackScrollLayout.getResources().getDimensionPixelSize(R.dimen.notification_corner_radius);
            if (notificationStackScrollLayout.mCornerRadius != dimensionPixelSize) {
                notificationStackScrollLayout.mCornerRadius = dimensionPixelSize;
                notificationStackScrollLayout.invalidate();
            }
            for (int i = 0; i < notificationStackScrollLayout.getChildCount(); i++) {
                View childAt = notificationStackScrollLayout.getChildAt(i);
                if (childAt instanceof ActivatableNotificationView) {
                    ((ActivatableNotificationView) childAt).updateBackgroundColors();
                }
            }
            notificationStackScrollLayout.updateDecorViews();
            notificationStackScrollLayout.mSectionsManager.reinflateViews();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onUiModeChanged() {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            ColorUpdateLogger colorUpdateLogger = notificationStackScrollLayoutController.mColorUpdateLogger;
            notificationStackScrollLayoutController.mConfigurationController.getNightModeName();
            colorUpdateLogger.getClass();
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            for (int i = 0; i < notificationStackScrollLayout.getChildCount(); i++) {
                View childAt = notificationStackScrollLayout.getChildAt(i);
                if (childAt instanceof ActivatableNotificationView) {
                    ((ActivatableNotificationView) childAt).updateBackgroundColors();
                }
            }
            notificationStackScrollLayout.updateDecorViews();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements StatusBarStateController.StateListener {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            notificationStackScrollLayoutController.mBarState = i;
            notificationStackScrollLayoutController.mView.setStatusBarState(i);
            if (i == 1) {
                notificationStackScrollLayoutController.mGroupExpansionManager.collapseGroups();
            }
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStatePostChange() {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            StatusBarStateControllerImpl statusBarStateControllerImpl = notificationStackScrollLayoutController.mStatusBarStateController;
            notificationStackScrollLayoutController.updateSensitivenessWithAnimation(statusBarStateControllerImpl.mState == 0 && statusBarStateControllerImpl.mLeaveOpenOnKeyguardHide);
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            int i = statusBarStateControllerImpl.mLastState;
            notificationStackScrollLayout.mExpandHelper.mEnabled = !notificationStackScrollLayout.onKeyguard();
            notificationStackScrollLayout.requestChildrenUpdate();
            notificationStackScrollLayout.changeViewPosition(notificationStackScrollLayout.mFooterView, notificationStackScrollLayout.getChildCount() - 1);
            notificationStackScrollLayout.changeViewPosition(notificationStackScrollLayout.mEmptyShadeView, notificationStackScrollLayout.getChildCount() - 2);
            notificationStackScrollLayout.changeViewPosition(notificationStackScrollLayout.mShelf, notificationStackScrollLayout.getChildCount() - 3);
            notificationStackScrollLayout.updateVisibility$4();
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStatePreChange(int i, int i2) {
            if (i == 2 && i2 == 1) {
                NotificationStackScrollLayout notificationStackScrollLayout = this.this$0.mView;
                if (notificationStackScrollLayout.mIsExpanded && notificationStackScrollLayout.mAnimationsEnabled) {
                    notificationStackScrollLayout.mEverythingNeedsAnimation = true;
                    notificationStackScrollLayout.mNeedsAnimation = true;
                    notificationStackScrollLayout.requestChildrenUpdate();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass7 implements NotificationLockscreenUserManager.UserChangedListener {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.UserChangedListener
        public final void onUserChanged(int i) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            notificationStackScrollLayoutController.updateSensitivenessWithAnimation(false);
            notificationStackScrollLayoutController.getClass();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$8, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass8 implements NotificationSwipeHelper.NotificationCallback, NotificationMenuRowPlugin.OnMenuEventListener {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        public boolean canChildBeDismissed(View view) {
            int i = NotificationStackScrollLayout.$r8$clinit;
            if (view instanceof ExpandableNotificationRow) {
                return ((ExpandableNotificationRow) view).canExpandableViewBeDismissed();
            }
            return false;
        }

        public ExpandableView getChildAtPosition(MotionEvent motionEvent) {
            ExpandableNotificationRow expandableNotificationRow;
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            ExpandableView childAtPosition = notificationStackScrollLayoutController.mView.getChildAtPosition(motionEvent.getX(), motionEvent.getY(), true, false);
            if ((childAtPosition instanceof NotificationShelf) && !NotificationSwipeHelper.isTouchInView((NotificationShelf) childAtPosition, motionEvent)) {
                return null;
            }
            if ((childAtPosition instanceof ExpandableNotificationRow) && (expandableNotificationRow = ((ExpandableNotificationRow) childAtPosition).mNotificationParent) != null && expandableNotificationRow.mChildrenExpanded) {
                if (expandableNotificationRow.areGutsExposed() || notificationStackScrollLayoutController.mSwipeHelper.mMenuExposedView == expandableNotificationRow) {
                    return expandableNotificationRow;
                }
                if (((ArrayList) expandableNotificationRow.getAttachedChildren()).size() == 1) {
                    notificationStackScrollLayoutController.mDismissibilityProvider.nonDismissableEntryKeys.contains(expandableNotificationRow.mKey);
                    return childAtPosition;
                }
            }
            return childAtPosition;
        }

        public ExpandableNotificationRow getSwipeTarget(ExpandableNotificationRow expandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow2 = expandableNotificationRow.mNotificationParent;
            if (expandableNotificationRow2 != null && expandableNotificationRow2.mChildrenExpanded && ((ArrayList) expandableNotificationRow2.getAttachedChildren()).size() == 1) {
                NotificationDismissibilityProviderImpl notificationDismissibilityProviderImpl = this.this$0.mDismissibilityProvider;
                if (!notificationDismissibilityProviderImpl.nonDismissableEntryKeys.contains(expandableNotificationRow2.mKey)) {
                    return getSwipeTarget(expandableNotificationRow2);
                }
            }
            return expandableNotificationRow;
        }

        public void handleChildViewDismissed(View view) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            notificationStackScrollLayoutController.mMagneticNotificationRowManager.resetRoundness();
            NotificationStackScrollLogger notificationStackScrollLogger = notificationStackScrollLayoutController.mLogger;
            if (notificationStackScrollLogger != null && (view instanceof ExpandableNotificationRow)) {
                String str = ((ExpandableNotificationRow) view).mLoggingKey;
                boolean z = notificationStackScrollLayout.mClearAllInProgress;
                LogBuffer logBuffer = notificationStackScrollLogger.notificationRenderBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("NotificationStackScroll", LogLevel.INFO, new NotificationStackScrollLogger$$ExternalSyntheticLambda0(3), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = str;
                logMessageImpl.str2 = "handleChildViewDismissed";
                logMessageImpl.bool1 = z;
                logBuffer.commit(logMessageObtain);
            }
            notificationStackScrollLayout.updateFirstAndLastBackgroundViews();
            notificationStackScrollLayout.mShelf.updateAppearance();
            if (notificationStackScrollLayout.mClearAllInProgress) {
                return;
            }
            boolean z2 = view instanceof ExpandableNotificationRow;
            if (z2) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                if (expandableNotificationRow.mIsHeadsUp) {
                    HeadsUpManager headsUpManager = notificationStackScrollLayoutController.mHeadsUpManager;
                    ((HeadsUpManagerImpl) headsUpManager).mSwipedOutKeys.add(expandableNotificationRow.mKey);
                }
                expandableNotificationRow.performDismiss(false);
            }
            NotificationStackScrollLogger notificationStackScrollLogger2 = notificationStackScrollLayout.mLogger;
            if (notificationStackScrollLogger2 != null && z2) {
                String str2 = ((ExpandableNotificationRow) view).mLoggingKey;
                boolean z3 = notificationStackScrollLayout.mClearAllInProgress;
                LogBuffer logBuffer2 = notificationStackScrollLogger2.notificationRenderBuffer;
                LogMessage logMessageObtain2 = logBuffer2.obtain("NotificationStackScroll", LogLevel.INFO, new NotificationStackScrollLogger$$ExternalSyntheticLambda0(2), null);
                LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                logMessageImpl2.str1 = str2;
                logMessageImpl2.bool1 = z3;
                logBuffer2.commit(logMessageObtain2);
            }
            notificationStackScrollLayout.mSwipedOutViews.add(view);
            notificationStackScrollLayoutController.mFalsingCollector.getClass();
        }

        public void onBeginDrag(View view) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0.mView;
            notificationStackScrollLayout.getClass();
            if (view instanceof ExpandableNotificationRow) {
                notificationStackScrollLayout.mSectionsManager.updateFirstAndLastViewsForAllSections(notificationStackScrollLayout.mSections, notificationStackScrollLayout.getChildrenWithBackground());
                notificationStackScrollLayout.updateFirstAndLastBackgroundViews();
                notificationStackScrollLayout.requestDisallowInterceptTouchEvent(true);
                notificationStackScrollLayout.updateContinuousShadowDrawing();
                notificationStackScrollLayout.requestChildrenUpdate();
            }
        }

        public void onMagneticInteractionEnd(View view, float f, boolean z) {
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                MagneticNotificationRowManagerImpl magneticNotificationRowManagerImpl = this.this$0.mMagneticNotificationRowManager;
                Float fValueOf = Float.valueOf(f);
                MSDLPlayer mSDLPlayer = magneticNotificationRowManagerImpl.msdlPlayer;
                magneticNotificationRowManagerImpl.detachDirectionEstimator.reset();
                Object obj = null;
                if (!Intrinsics.areEqual(expandableNotificationRow.mMagneticRowListener, MagneticNotificationRowManagerImpl.swipedListener(magneticNotificationRowManagerImpl.currentMagneticListeners))) {
                    Iterator it = magneticNotificationRowManagerImpl.currentMagneticListeners.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual((MagneticRowListener) next, expandableNotificationRow.mMagneticRowListener)) {
                            obj = next;
                            break;
                        }
                    }
                    MagneticRowListener magneticRowListener = (MagneticRowListener) obj;
                    if (magneticRowListener != null) {
                        ((ExpandableView.AnonymousClass2) magneticRowListener).cancelMagneticAnimations();
                        return;
                    }
                    return;
                }
                int iOrdinal = magneticNotificationRowManagerImpl.currentState.ordinal();
                if (iOrdinal == 1) {
                    if (z) {
                        MSDLToken mSDLToken = MSDLToken.SWIPE_THRESHOLD_INDICATOR;
                        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
                        mSDLPlayer.playToken(mSDLToken, null);
                    }
                    magneticNotificationRowManagerImpl.setCurrentState(MagneticNotificationRowManagerImpl.State.IDLE);
                    return;
                }
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        return;
                    }
                    MagneticRowListener magneticRowListenerSwipedListener = MagneticNotificationRowManagerImpl.swipedListener(magneticNotificationRowManagerImpl.currentMagneticListeners);
                    if (magneticRowListenerSwipedListener != null) {
                        ((ExpandableView.AnonymousClass2) magneticRowListenerSwipedListener).cancelMagneticAnimations();
                    }
                    magneticNotificationRowManagerImpl.setCurrentState(MagneticNotificationRowManagerImpl.State.IDLE);
                    return;
                }
                if (z) {
                    MSDLToken mSDLToken2 = MSDLToken.SWIPE_THRESHOLD_INDICATOR;
                    MSDLPlayer.Companion companion2 = MSDLPlayer.Companion;
                    mSDLPlayer.playToken(mSDLToken2, null);
                }
                magneticNotificationRowManagerImpl.snapNeighborsBack(fValueOf);
                magneticNotificationRowManagerImpl.setCurrentState(MagneticNotificationRowManagerImpl.State.IDLE);
            }
        }

        @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin.OnMenuEventListener
        public void onMenuClicked(View view, int i, int i2, NotificationMenuRowPlugin.MenuItem menuItem) {
            StatusBarNotification sbn;
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            if (notificationStackScrollLayoutController.mAllowLongPress) {
                if ((view instanceof ExpandableNotificationRow) && (sbn = ((ExpandableNotificationRow) view).mEntryAdapter.getSbn()) != null) {
                    notificationStackScrollLayoutController.mMetricsLogger.write(sbn.getLogMaker().setCategory(333).setType(4));
                }
                notificationStackScrollLayoutController.mNotificationGutsManager.openGuts(view, i, i2, menuItem);
            }
        }

        @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin.OnMenuEventListener
        public void onMenuReset(View view) {
            NotificationSwipeHelper notificationSwipeHelper = this.this$0.mSwipeHelper;
            View view2 = notificationSwipeHelper.mTranslatingParentView;
            if (view2 == null || view != view2) {
                return;
            }
            notificationSwipeHelper.mMenuExposedView = null;
            notificationSwipeHelper.setTranslatingParentView(null);
        }

        @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin.OnMenuEventListener
        public void onMenuShown(View view) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            NotificationGutsManager notificationGutsManager = notificationStackScrollLayoutController.mNotificationGutsManager;
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                StatusBarNotification sbn = expandableNotificationRow.mEntryAdapter.getSbn();
                if (sbn != null) {
                    notificationStackScrollLayoutController.mMetricsLogger.write(sbn.getLogMaker().setCategory(332).setType(4));
                }
                NotificationSwipeHelper notificationSwipeHelper = notificationStackScrollLayoutController.mSwipeHelper;
                notificationSwipeHelper.mMenuExposedView = notificationSwipeHelper.mTranslatingParentView;
                NotificationSwipeHelper.NotificationCallback notificationCallback = notificationSwipeHelper.mCallback;
                notificationCallback.getClass();
                Handler handler = notificationSwipeHelper.getHandler();
                if (((AnonymousClass8) notificationCallback).this$0.mView.onKeyguard()) {
                    handler.removeCallbacks(notificationSwipeHelper.getFalsingCheck());
                    handler.postDelayed(notificationSwipeHelper.getFalsingCheck(), 4000L);
                }
                notificationGutsManager.closeAndSaveGuts(true, false, false, false);
                NotificationMenuRowPlugin notificationMenuRowPlugin = expandableNotificationRow.mMenuRow;
                if (notificationMenuRowPlugin.shouldShowGutsOnSnapOpen()) {
                    NotificationMenuRowPlugin.MenuItem menuItemMenuItemToExposeOnSnap = notificationMenuRowPlugin.menuItemToExposeOnSnap();
                    if (menuItemMenuItemToExposeOnSnap != null) {
                        Point revealAnimationOrigin = notificationMenuRowPlugin.getRevealAnimationOrigin();
                        notificationGutsManager.openGuts(view, revealAnimationOrigin.x, revealAnimationOrigin.y, menuItemMenuItemToExposeOnSnap);
                    } else {
                        Log.e("StackScrollerController", "Provider has shouldShowGutsOnSnapOpen, but provided no menu item in menuItemtoExposeOnSnap. Skipping.");
                    }
                    notificationStackScrollLayoutController.mSwipeHelper.resetExposedMenuView(false, true);
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NotificationListContainerImpl implements NotificationListContainer, PipelineDumpable {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
        public final void dumpPipeline(PipelineDumper pipelineDumper) {
            pipelineDumper.dump(this.this$0, "NotificationStackScrollLayoutController.this");
        }

        @Override // com.android.systemui.statusbar.notification.VisibilityLocationProvider
        public final boolean isInVisibleLocation(NotificationEntry notificationEntry) {
            ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
            return (expandableNotificationRow == null || (expandableNotificationRow.mViewState.location & 5) == 0 || expandableNotificationRow.getVisibility() != 0) ? false : true;
        }

        public final void onHeightChanged(ExpandableView expandableView, boolean z) {
            this.this$0.mView.onChildHeightChanged(expandableView, z);
        }

        public final void setExpandingNotification(ExpandableNotificationRow expandableNotificationRow) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0.mView;
            ExpandableNotificationRow expandableNotificationRow2 = notificationStackScrollLayout.mExpandingNotificationRow;
            if (expandableNotificationRow2 != null && expandableNotificationRow == null) {
                expandableNotificationRow2.mExpandingClipPath = null;
                expandableNotificationRow2.invalidate();
                ExpandableNotificationRow expandableNotificationRow3 = notificationStackScrollLayout.mExpandingNotificationRow.mNotificationParent;
                if (expandableNotificationRow3 != null) {
                    expandableNotificationRow3.mExpandingClipPath = null;
                    expandableNotificationRow3.invalidate();
                }
            }
            notificationStackScrollLayout.mExpandingNotificationRow = expandableNotificationRow;
            notificationStackScrollLayout.updateLaunchedNotificationClipPath();
            notificationStackScrollLayout.requestChildrenUpdate();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    enum NotificationPanelEvent implements UiEventLogger.UiEventEnum {
        INVALID(0),
        DISMISS_ALL_NOTIFICATIONS_PANEL(312),
        DISMISS_SILENT_NOTIFICATIONS_PANEL(314);

        private final int mId;

        NotificationPanelEvent(int i) {
            this.mId = i;
        }

        public final int getId() {
            return this.mId;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TouchHandler implements Gefingerpoken {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            NotificationGutsManager notificationGutsManager = notificationStackScrollLayoutController.mNotificationGutsManager;
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            notificationStackScrollLayout.getClass();
            if (motionEvent.getAction() == 0) {
                notificationStackScrollLayout.mExpandedInThisMotion = false;
                notificationStackScrollLayout.mOnlyScrollingInThisMotion = !notificationStackScrollLayout.mScroller.delegate.isFinished();
                notificationStackScrollLayout.mDisallowScrollingInThisMotion = false;
                notificationStackScrollLayout.mDisallowDismissInThisMotion = false;
                notificationStackScrollLayout.mTouchIsClick = true;
                notificationStackScrollLayout.mInitialTouchX = motionEvent.getX();
                notificationStackScrollLayout.mInitialTouchY = motionEvent.getY();
            }
            notificationStackScrollLayout.handleEmptySpaceClick(motionEvent);
            NotificationGuts notificationGuts = notificationGutsManager.mNotificationGutsExposed;
            boolean zOnInterceptTouchEvent = notificationStackScrollLayoutController.mLongPressedView != null ? notificationStackScrollLayoutController.mSwipeHelper.onInterceptTouchEvent(motionEvent) : false;
            boolean zOnInterceptTouchEvent2 = (notificationStackScrollLayoutController.mLongPressedView != null || notificationStackScrollLayoutController.mSwipeHelper.mIsSwiping || notificationStackScrollLayout.mOnlyScrollingInThisMotion || notificationGuts != null) ? false : notificationStackScrollLayout.mExpandHelper.onInterceptTouchEvent(motionEvent);
            boolean zOnInterceptTouchEventScroll = (notificationStackScrollLayoutController.mLongPressedView != null || notificationStackScrollLayoutController.mSwipeHelper.mIsSwiping || notificationStackScrollLayout.mExpandingNotification) ? false : notificationStackScrollLayout.onInterceptTouchEventScroll(motionEvent);
            boolean zOnInterceptTouchEvent3 = (notificationStackScrollLayoutController.mLongPressedView != null || notificationStackScrollLayout.mIsBeingDragged || notificationStackScrollLayout.mExpandingNotification || notificationStackScrollLayout.mExpandedInThisMotion || notificationStackScrollLayout.mOnlyScrollingInThisMotion || notificationStackScrollLayout.mDisallowDismissInThisMotion) ? false : notificationStackScrollLayoutController.mSwipeHelper.onInterceptTouchEvent(motionEvent);
            boolean z = motionEvent.getActionMasked() == 1;
            if (!NotificationSwipeHelper.isTouchInView(notificationGuts, motionEvent) && z && !zOnInterceptTouchEvent3 && !zOnInterceptTouchEvent2 && !zOnInterceptTouchEventScroll) {
                notificationStackScrollLayout.mCheckForLeavebehind = false;
                notificationGutsManager.closeAndSaveGuts(true, false, false, false);
            }
            if (motionEvent.getActionMasked() == 1) {
                notificationStackScrollLayout.mCheckForLeavebehind = true;
            }
            if (notificationStackScrollLayoutController.mJankMonitor != null && zOnInterceptTouchEventScroll && motionEvent.getActionMasked() != 0) {
                notificationStackScrollLayoutController.mJankMonitor.begin(notificationStackScrollLayout, 2);
            }
            return zOnInterceptTouchEvent3 || zOnInterceptTouchEventScroll || zOnInterceptTouchEvent2 || zOnInterceptTouchEvent;
        }

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            boolean zOnTouchEvent;
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            NotificationGuts notificationGuts = notificationStackScrollLayoutController.mNotificationGutsManager.mNotificationGutsExposed;
            boolean z = motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 1;
            notificationStackScrollLayout.handleEmptySpaceClick(motionEvent);
            boolean zOnTouchEvent2 = (notificationGuts == null || notificationStackScrollLayoutController.mLongPressedView == null) ? false : notificationStackScrollLayoutController.mSwipeHelper.onTouchEvent(motionEvent);
            boolean z2 = notificationStackScrollLayout.mOnlyScrollingInThisMotion;
            boolean z3 = notificationStackScrollLayout.mExpandingNotification;
            if (notificationStackScrollLayoutController.mLongPressedView == null && notificationStackScrollLayout.mIsExpanded && !notificationStackScrollLayoutController.mSwipeHelper.mIsSwiping && !z2 && notificationGuts == null) {
                ExpandHelper expandHelper = notificationStackScrollLayout.mExpandHelper;
                if (z) {
                    expandHelper.mOnlyMovements = false;
                }
                zOnTouchEvent = expandHelper.onTouchEvent(motionEvent);
                boolean z4 = notificationStackScrollLayout.mExpandingNotification;
                if (notificationStackScrollLayout.mExpandedInThisMotion && !z4 && z3 && !notificationStackScrollLayout.mDisallowScrollingInThisMotion) {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(0);
                    notificationStackScrollLayout.onScrollTouch(motionEventObtain);
                    motionEventObtain.recycle();
                }
                z3 = z4;
            } else {
                zOnTouchEvent = false;
            }
            boolean zOnTouchEvent3 = (notificationStackScrollLayoutController.mLongPressedView != null || notificationStackScrollLayout.mIsBeingDragged || z3 || notificationStackScrollLayout.mExpandedInThisMotion || z2 || notificationStackScrollLayout.mDisallowDismissInThisMotion) ? false : notificationStackScrollLayoutController.mSwipeHelper.onTouchEvent(motionEvent);
            boolean zOnScrollTouch = (notificationStackScrollLayoutController.mLongPressedView != null || !notificationStackScrollLayout.mIsExpanded || notificationStackScrollLayoutController.mSwipeHelper.mIsSwiping || z3 || notificationStackScrollLayout.mDisallowScrollingInThisMotion) ? false : notificationStackScrollLayout.onScrollTouch(motionEvent);
            if (notificationGuts != null && !NotificationSwipeHelper.isTouchInView(notificationGuts, motionEvent)) {
                NotificationGuts.GutsContent gutsContent = notificationGuts.mGutsContent;
                if ((gutsContent instanceof NotificationSnooze) && ((((NotificationSnooze) gutsContent).mExpanded && z) || (!zOnTouchEvent3 && zOnScrollTouch))) {
                    notificationStackScrollLayoutController.checkSnoozeLeavebehind();
                }
            }
            if (motionEvent.getActionMasked() == 1) {
                if (!zOnTouchEvent3) {
                    notificationStackScrollLayoutController.mFalsingManager.isFalseTouch(11);
                }
                notificationStackScrollLayout.mCheckForLeavebehind = true;
            }
            int actionMasked = motionEvent.getActionMasked();
            InteractionJankMonitor interactionJankMonitor = notificationStackScrollLayoutController.mJankMonitor;
            if (interactionJankMonitor == null) {
                Log.w("StackScrollerController", "traceJankOnTouchEvent, mJankMonitor is null");
            } else if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 3 && zOnScrollTouch) {
                        interactionJankMonitor.cancel(2);
                    }
                } else if (zOnScrollTouch && !notificationStackScrollLayout.mFlingAfterUpEvent) {
                    interactionJankMonitor.end(2);
                }
            } else if (zOnScrollTouch) {
                interactionJankMonitor.begin(notificationStackScrollLayout, 2);
            }
            return zOnTouchEvent3 || zOnScrollTouch || zOnTouchEvent || zOnTouchEvent2;
        }
    }

    static {
        Class<Float> cls = Float.class;
        HIDE_ALPHA_PROPERTY = new AnonymousClass2(cls, "HideNotificationsAlpha", 0);
        HIDE_DURING_REBINDING_PROPERTY = new AnonymousClass2(cls, "HideNotificationsAlphaDuringRebind", 1);
    }

    public final void checkSnoozeLeavebehind() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.mView;
        if (notificationStackScrollLayout.mCheckForLeavebehind) {
            this.mNotificationGutsManager.closeAndSaveGuts(true, false, false, false);
            notificationStackScrollLayout.mCheckForLeavebehind = false;
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = MagnificationImpl$$ExternalSyntheticOutline0.m(MagnificationImpl$$ExternalSyntheticOutline0.m(MagnificationImpl$$ExternalSyntheticOutline0.m(MagnificationImpl$$ExternalSyntheticOutline0.m(MagnificationImpl$$ExternalSyntheticOutline0.m(new StringBuilder("mMaxAlphaFromView="), this.mMaxAlphaFromView, printWriter, "mMaxAlphaForUnhide="), this.mMaxAlphaForUnhide, printWriter, "mMaxAlphaForRebind="), this.mMaxAlphaForRebind, printWriter, "mMaxAlphaForGlanceableHub="), this.mMaxAlphaForGlanceableHub, printWriter, "mMaxAlphaForKeyguard="), this.mMaxAlphaForKeyguard, printWriter, "mMaxAlphaForKeyguardSource=");
        sbM.append(this.mMaxAlphaForKeyguardSource);
        printWriter.println(sbM.toString());
    }

    public final void generateHeadsUpAnimation(NotificationEntry notificationEntry, boolean z) {
        RectF rectF = (RectF) this.mVisibleStatusBarChips.getOrDefault(notificationEntry.key, null);
        NotificationStackScrollLayout notificationStackScrollLayout = this.mView;
        notificationStackScrollLayout.getClass();
        ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
        notificationStackScrollLayout.getClass();
        boolean z2 = false;
        boolean z3 = rectF != null;
        boolean z4 = notificationStackScrollLayout.mAnimationsEnabled && (z || notificationStackScrollLayout.mHeadsUpGoingAwayAnimationsAllowed);
        EntryAdapter entryAdapter = expandableNotificationRow.mEntryAdapter;
        boolean z5 = !notificationStackScrollLayout.mIsExpanded && (entryAdapter != null ? entryAdapter.isSeenInShade() : false);
        if (!z4 || z5) {
            return;
        }
        if (notificationStackScrollLayout.mHeadsUpChangeAnimations.containsKey(expandableNotificationRow) && ((HeadsUpAnimationEvent) notificationStackScrollLayout.mHeadsUpChangeAnimations.get(expandableNotificationRow)).isHeadsUpAppearance) {
            z2 = true;
        }
        if (!z && z2) {
            notificationStackScrollLayout.mHeadsUpChangeAnimations.remove(expandableNotificationRow);
            notificationStackScrollLayout.logHunAnimationSkipped(expandableNotificationRow, "previous hun appear animation cancelled");
            return;
        }
        Map map = notificationStackScrollLayout.mHeadsUpChangeAnimations;
        HeadsUpAnimationEvent headsUpAnimationEvent = new HeadsUpAnimationEvent();
        headsUpAnimationEvent.row = expandableNotificationRow;
        headsUpAnimationEvent.isHeadsUpAppearance = z;
        headsUpAnimationEvent.hasStatusBarChip = z3;
        VarHandle.storeStoreFence();
        map.put(expandableNotificationRow, headsUpAnimationEvent);
        notificationStackScrollLayout.mNeedsAnimation = true;
        if (!notificationStackScrollLayout.mIsExpanded && !notificationStackScrollLayout.mWillExpand && !z) {
            expandableNotificationRow.setHeadsUpAnimatingAway(true);
        }
        expandableNotificationRow.mHasStatusBarChipDuringHeadsUpAnimation = z3;
        notificationStackScrollLayout.requestChildrenUpdate();
    }

    public final int getNotGoneChildCount() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.mView;
        int childCount = notificationStackScrollLayout.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            ExpandableView expandableView = (ExpandableView) notificationStackScrollLayout.getChildAt(i2);
            if (expandableView.getVisibility() != 8 && !expandableView.mWillBeGone && expandableView != notificationStackScrollLayout.mShelf) {
                i++;
            }
        }
        return i;
    }

    public TouchHandler getTouchHandler() {
        return this.mTouchHandler;
    }

    public final void setMaxAlphaForKeyguard(String str, float f) {
        this.mMaxAlphaForKeyguard = f;
        this.mMaxAlphaForKeyguardSource = str;
        updateAlpha();
        if (DEBUG) {
            Log.d("StackScrollerController", "setMaxAlphaForKeyguard=" + f + " --- from: " + str);
        }
    }

    public final void setOverExpansion(float f) {
        NotificationStackScrollLayout notificationStackScrollLayout = this.mView;
        notificationStackScrollLayout.mAmbientState.mOverExpansion = f;
        int i = notificationStackScrollLayout.mShouldUseSplitNotificationShade ? (int) f : 0;
        if (notificationStackScrollLayout.mRoundedRectClippingYTranslation != i) {
            notificationStackScrollLayout.mRoundedRectClippingYTranslation = i;
            notificationStackScrollLayout.updateRoundedClipPath();
        }
        notificationStackScrollLayout.updateStackPosition(false);
        notificationStackScrollLayout.requestChildrenUpdate();
    }

    public final void setOverScrollAmount(int i) {
        NotificationStackScrollLayout notificationStackScrollLayout = this.mView;
        notificationStackScrollLayout.mExtraTopInsetForFullShadeTransition = i;
        notificationStackScrollLayout.updateStackPosition(false);
        notificationStackScrollLayout.requestChildrenUpdate();
    }

    public final void setPanelFlinging(boolean z) {
        NotificationStackScrollLayout notificationStackScrollLayout = this.mView;
        AmbientState ambientState = notificationStackScrollLayout.mAmbientState;
        if (ambientState.isOnKeyguard() && !z && ambientState.mIsFlinging) {
            ambientState.mIsFlingRequiredAfterLockScreenSwipeUp = false;
        }
        ambientState.mIsFlinging = z;
        if (z) {
            return;
        }
        notificationStackScrollLayout.updateStackPosition(false);
    }

    public final void updateAlpha() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.mView;
        if (notificationStackScrollLayout != null) {
            notificationStackScrollLayout.setAlpha(Math.min(this.mMaxAlphaForRebind, Math.min(Math.min(this.mMaxAlphaFromView, this.mMaxAlphaForKeyguard), Math.min(this.mMaxAlphaForUnhide, this.mMaxAlphaForGlanceableHub))));
        }
    }

    public final void updateNotificationsContainerVisibility(boolean z, boolean z2) {
        ObjectAnimator objectAnimator = this.mHideAlphaAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        float f = z ? 1.0f : 0.0f;
        AnonymousClass2 anonymousClass2 = HIDE_ALPHA_PROPERTY;
        if (!z2) {
            anonymousClass2.set(this, Float.valueOf(f));
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, anonymousClass2, f);
        objectAnimatorOfFloat.setInterpolator(Interpolators.STANDARD);
        objectAnimatorOfFloat.setDuration(360L);
        this.mHideAlphaAnimator = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }

    public final void updateSensitivenessWithAnimation(boolean z) {
        Trace.beginSection("NSSLC.updateSensitivenessWithAnimation");
        boolean zIsAnyProfilePublicMode = ((NotificationLockscreenUserManagerImpl) this.mLockscreenUserManager).isAnyProfilePublicMode();
        boolean zIsSensitiveStateActive = ((SensitiveNotificationProtectionControllerImpl) this.mSensitiveNotificationProtectionController).isSensitiveStateActive();
        boolean z2 = zIsAnyProfilePublicMode || zIsSensitiveStateActive;
        boolean z3 = z && !zIsSensitiveStateActive;
        LogBuffer logBuffer = this.mLogger.notificationRenderBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("NotificationStackScroll", LogLevel.INFO, new NotificationStackScrollLogger$$ExternalSyntheticLambda0(9), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.bool1 = z3;
        logMessageImpl.bool2 = z2;
        logMessageImpl.bool3 = zIsSensitiveStateActive;
        logMessageImpl.bool4 = zIsAnyProfilePublicMode;
        logBuffer.commit(logMessageObtain);
        NotificationStackScrollLayout notificationStackScrollLayout = this.mView;
        if (z2 != notificationStackScrollLayout.mAmbientState.mHideSensitive) {
            int childCount = notificationStackScrollLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                ((ExpandableView) notificationStackScrollLayout.getChildAt(i)).setHideSensitiveForIntrinsicHeight(z2);
            }
            notificationStackScrollLayout.mAmbientState.mHideSensitive = z2;
            if (z3 && notificationStackScrollLayout.mAnimationsEnabled) {
                notificationStackScrollLayout.mHideSensitiveNeedsAnimation = true;
                notificationStackScrollLayout.mNeedsAnimation = true;
            }
            notificationStackScrollLayout.updateContentHeight();
            notificationStackScrollLayout.requestChildrenUpdate();
        }
        Trace.endSection();
    }
}
