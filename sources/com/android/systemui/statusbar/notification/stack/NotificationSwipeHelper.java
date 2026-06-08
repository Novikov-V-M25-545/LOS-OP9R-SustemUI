package com.android.systemui.statusbar.notification.stack;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.SwipeHelper;
import com.android.systemui.SwipeHelper$$ExternalSyntheticLambda1;
import com.android.systemui.SwipeHelper$$ExternalSyntheticLambda2;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.plugins.statusbar.NotificationSwipeActionHelper;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.notification.SourceType$Companion$from$1;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationRowLogger;
import com.android.systemui.statusbar.notification.row.NotificationRowLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManagerImpl;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationSwipeHelper extends SwipeHelper implements NotificationSwipeActionHelper {
    protected static final long COVER_MENU_DELAY = 4000;
    public static final SourceType$Companion$from$1 SWIPE_DISMISS = SourceType$Companion$from$1.from("SwipeDismiss");
    public NotificationCallback mCallback;
    public WeakReference mCurrMenuRowRef;
    public NotificationSwipeHelper$$ExternalSyntheticLambda0 mFalsingCheck;
    public boolean mIsExpanded;
    public View mMenuExposedView;
    public NotificationStackScrollLayoutController.AnonymousClass8 mMenuListener;
    public NotificationRoundnessManager mNotificationRoundnessManager;
    public boolean mPulsing;
    public View mTranslatingParentView;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder {
        public DumpManager mDumpManager;
        public FalsingManager mFalsingManager;
        public FeatureFlags mFeatureFlags;
        public NotificationCallback mNotificationCallback;
        public NotificationRoundnessManager mNotificationRoundnessManager;
        public NotificationStackScrollLayoutController.AnonymousClass8 mOnMenuEventListener;
        public Resources mResources;
        public ViewConfiguration mViewConfiguration;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface NotificationCallback {
    }

    public static boolean isTouchInView(View view, MotionEvent motionEvent) {
        if (view == null) {
            return false;
        }
        int height = view instanceof ExpandableView ? ((ExpandableView) view).mActualHeight : view.getHeight();
        int actualWidth = view instanceof NotificationShelf ? ((NotificationShelf) view).getActualWidth() : view.getWidth();
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return new Rect(i, i2, actualWidth + i, height + i2).contains(rawX, rawY);
    }

    public Animator createTranslationAnimation(View view, float f, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, f);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        return objectAnimatorOfFloat;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationSwipeActionHelper
    public final void dismiss(View view, float f) {
        dismissChild(view, f, !swipedFastEnough());
    }

    @Override // com.android.systemui.SwipeHelper
    public final void dismissChild(View view, float f, boolean z) {
        superDismissChild(view, f, z);
        NotificationStackScrollLayoutController.AnonymousClass8 anonymousClass8 = (NotificationStackScrollLayoutController.AnonymousClass8) this.mCallback;
        NotificationStackScrollLayout notificationStackScrollLayout = anonymousClass8.this$0.mView;
        if (notificationStackScrollLayout.mIsExpanded && notificationStackScrollLayout.mAmbientState.mDozeAmount == 0.0f) {
            anonymousClass8.handleChildViewDismissed(view);
        }
        anonymousClass8.this$0.mNotificationGutsManager.closeAndSaveGuts(true, false, false, false);
        handleMenuCoveredOrDismissed();
    }

    public final NotificationMenuRowPlugin getCurrentMenuRow() {
        WeakReference weakReference = this.mCurrMenuRowRef;
        if (weakReference == null) {
            return null;
        }
        return (NotificationMenuRowPlugin) weakReference.get();
    }

    @Override // com.android.systemui.SwipeHelper
    public float getEscapeVelocity() {
        return 500.0f * this.mDensityScale;
    }

    public Runnable getFalsingCheck() {
        return this.mFalsingCheck;
    }

    public Handler getHandler() {
        return this.mHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.SwipeHelper
    public final float getTranslation(View view) {
        if (view instanceof SwipeableView) {
            return ((ExpandableNotificationRow) ((SwipeableView) view)).getTranslation();
        }
        return 0.0f;
    }

    @Override // com.android.systemui.SwipeHelper
    public Animator getViewTranslationAnimator(View view, float f, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        PhysicsAnimator.Companion.getInstance(view).cancel();
        return view instanceof ExpandableNotificationRow ? ((ExpandableNotificationRow) view).getTranslateViewAnimator(f, animatorUpdateListener) : createTranslationAnimation(view, f, animatorUpdateListener);
    }

    public void handleMenuCoveredOrDismissed() {
        View view = this.mMenuExposedView;
        if (view == null || view != this.mTranslatingParentView) {
            return;
        }
        this.mMenuExposedView = null;
    }

    public void handleMenuRowSwipe(MotionEvent motionEvent, View view, float f, NotificationMenuRowPlugin notificationMenuRowPlugin) {
        if (!notificationMenuRowPlugin.shouldShowMenu()) {
            if (isDismissGesture(motionEvent)) {
                dismiss(view, f);
                return;
            } else {
                snapClosed(view, f);
                notificationMenuRowPlugin.onSnapClosed();
                return;
            }
        }
        if (notificationMenuRowPlugin.isSnappedAndOnSameSide()) {
            boolean zIsDismissGesture = isDismissGesture(motionEvent);
            if (notificationMenuRowPlugin.isWithinSnapMenuThreshold() && !zIsDismissGesture) {
                notificationMenuRowPlugin.onSnapOpen();
                snapChild(view, notificationMenuRowPlugin.getMenuSnapTarget(), f);
                return;
            } else if (!zIsDismissGesture || (notificationMenuRowPlugin.shouldSnapBack() && !isSwipeDismissible())) {
                snapClosed(view, f);
                notificationMenuRowPlugin.onSnapClosed();
                return;
            } else {
                dismiss(view, f);
                notificationMenuRowPlugin.onDismiss();
                return;
            }
        }
        boolean zIsDismissGesture2 = isDismissGesture(motionEvent);
        boolean zIsTowardsMenu = notificationMenuRowPlugin.isTowardsMenu(f);
        boolean z = false;
        boolean z2 = getEscapeVelocity() <= Math.abs(f);
        boolean z3 = !notificationMenuRowPlugin.canBeDismissed() && ((double) (motionEvent.getEventTime() - motionEvent.getDownTime())) >= 200.0d;
        boolean z4 = zIsTowardsMenu && !zIsDismissGesture2;
        boolean z5 = (!swipedFarEnough() && notificationMenuRowPlugin.isSwipedEnoughToShowMenu() && (!z2 || z3)) || ((z2 && !zIsTowardsMenu && !zIsDismissGesture2) && (notificationMenuRowPlugin.shouldShowGutsOnSnapOpen() || (this.mIsExpanded && !this.mPulsing)));
        int menuSnapTarget = notificationMenuRowPlugin.getMenuSnapTarget();
        if (z5 && !isFalseGesture()) {
            z = true;
        }
        if ((z4 || z) && menuSnapTarget != 0) {
            snapChild(view, menuSnapTarget, f);
            notificationMenuRowPlugin.onSnapOpen();
        } else if (!zIsDismissGesture2 || (zIsTowardsMenu && !isSwipeDismissible())) {
            snapClosed(view, f);
            notificationMenuRowPlugin.onSnapClosed();
        } else {
            dismiss(view, f);
            notificationMenuRowPlugin.onDismiss();
        }
    }

    public void initializeRow(SwipeableView swipeableView) {
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) swipeableView;
        if (expandableNotificationRow.hasFinishedInitialization()) {
            NotificationMenuRowPlugin notificationMenuRowPluginCreateMenu = expandableNotificationRow.createMenu();
            setCurrentMenuRow(notificationMenuRowPluginCreateMenu);
            if (notificationMenuRowPluginCreateMenu != null) {
                notificationMenuRowPluginCreateMenu.setMenuClickListener(this.mMenuListener);
                notificationMenuRowPluginCreateMenu.onTouchStart();
            }
        }
    }

    @Override // com.android.systemui.SwipeHelper
    public final void onChildSnappedBack(View view, float f) {
        NotificationStackScrollLayoutController.AnonymousClass8 anonymousClass8 = (NotificationStackScrollLayoutController.AnonymousClass8) super.mCallback;
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = anonymousClass8.this$0;
        NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
        notificationStackScrollLayout.updateFirstAndLastBackgroundViews();
        notificationStackScrollLayout.mShelf.updateAppearance();
        if (view instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
            boolean zIsFullScreenCapable = expandableNotificationRow.mEntryAdapter.isFullScreenCapable();
            if (expandableNotificationRow.mPinnedStatus.isPinned() && !anonymousClass8.canChildBeDismissed(expandableNotificationRow) && !zIsFullScreenCapable && !expandableNotificationRow.areGutsExposed()) {
                ((HeadsUpManagerImpl) notificationStackScrollLayoutController.mHeadsUpManager).removeNotification(expandableNotificationRow.mKey, "onChildSnappedBack", true);
            }
        }
        NotificationMenuRowPlugin currentMenuRow = getCurrentMenuRow();
        if (currentMenuRow != null && f == 0.0f) {
            currentMenuRow.resetMenu();
            setCurrentMenuRow(null);
        }
        InteractionJankMonitor.getInstance().end(4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        if (r7 != 3) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01bb  */
    @Override // com.android.systemui.SwipeHelper, com.android.systemui.Gefingerpoken
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r27) {
        /*
            Method dump skipped, instruction units count: 1009
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void resetExposedMenuView(boolean z, boolean z2) {
        if (shouldResetMenu(z2)) {
            View view = this.mMenuExposedView;
            if (z) {
                Animator viewTranslationAnimator = getViewTranslationAnimator(view, 0.0f, null);
                if (viewTranslationAnimator != null) {
                    viewTranslationAnimator.start();
                }
            } else if (view instanceof SwipeableView) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((SwipeableView) view);
                if (!expandableNotificationRow.mRemoved) {
                    expandableNotificationRow.resetTranslation();
                }
            }
            this.mMenuExposedView = null;
        }
    }

    public void setCurrentMenuRow(NotificationMenuRowPlugin notificationMenuRowPlugin) {
        this.mCurrMenuRowRef = notificationMenuRowPlugin != null ? new WeakReference(notificationMenuRowPlugin) : null;
    }

    public void setTranslatingParentView(View view) {
        this.mTranslatingParentView = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.SwipeHelper
    public final void setTranslation(View view, float f) {
        float xVelocity;
        NotificationSwipeHelper notificationSwipeHelper;
        VelocityTracker velocityTracker;
        float xVelocity2;
        NotificationSwipeHelper notificationSwipeHelper2;
        VelocityTracker velocityTracker2;
        if (view instanceof SwipeableView) {
            SwipeableView swipeableView = (SwipeableView) view;
            NotificationStackScrollLayoutController.AnonymousClass8 anonymousClass8 = (NotificationStackScrollLayoutController.AnonymousClass8) this.mCallback;
            anonymousClass8.getClass();
            int i = 0;
            if (swipeableView instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) swipeableView;
                MagneticNotificationRowManagerImpl magneticNotificationRowManagerImpl = anonymousClass8.this$0.mMagneticNotificationRowManager;
                MSDLPlayer mSDLPlayer = magneticNotificationRowManagerImpl.msdlPlayer;
                MagneticNotificationRowManagerImpl.DirectionEstimator directionEstimator = magneticNotificationRowManagerImpl.detachDirectionEstimator;
                if (Intrinsics.areEqual(expandableNotificationRow.mMagneticRowListener, MagneticNotificationRowManagerImpl.swipedListener(magneticNotificationRowManagerImpl.currentMagneticListeners))) {
                    MagneticRowListener magneticRowListenerSwipedListener = MagneticNotificationRowManagerImpl.swipedListener(magneticNotificationRowManagerImpl.currentMagneticListeners);
                    boolean zCanExpandableViewBeDismissed = magneticRowListenerSwipedListener != null ? ((ExpandableView.AnonymousClass2) magneticRowListenerSwipedListener).this$0.canExpandableViewBeDismissed() : false;
                    int iOrdinal = magneticNotificationRowManagerImpl.currentState.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            directionEstimator.recordTranslation(f);
                            magneticNotificationRowManagerImpl.pullTargets(f, zCanExpandableViewBeDismissed);
                            magneticNotificationRowManagerImpl.setCurrentState(MagneticNotificationRowManagerImpl.State.PULLING);
                        } else if (iOrdinal == 2) {
                            directionEstimator.recordTranslation(f);
                            magneticNotificationRowManagerImpl.updateRoundness(f, false);
                            if (!zCanExpandableViewBeDismissed) {
                                magneticNotificationRowManagerImpl.pullTargets(f, false);
                            } else if (Math.abs(f) >= magneticNotificationRowManagerImpl.magneticDetachThreshold) {
                                directionEstimator.acceptTranslations = false;
                                float[] fArr = directionEstimator.translationBuffer;
                                ArrayList arrayList = new ArrayList();
                                int length = directionEstimator.bufferHead;
                                int length2 = fArr.length;
                                for (int i2 = 0; i2 < length2; i2++) {
                                    arrayList.add(Float.valueOf(fArr[length]));
                                    length = (length + 1) % fArr.length;
                                }
                                float[] fArr2 = directionEstimator.kernel;
                                int length3 = fArr2.length;
                                ArrayList arrayList2 = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10), length3));
                                int size = arrayList.size();
                                int i3 = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    if (i3 >= length3) {
                                        break;
                                    }
                                    arrayList2.add(Float.valueOf(((Number) obj).floatValue() * fArr2[i3]));
                                    i3++;
                                }
                                int size2 = arrayList2.size();
                                int i4 = 0;
                                float fFloatValue = 0.0f;
                                while (i4 < size2) {
                                    Object obj2 = arrayList2.get(i4);
                                    i4++;
                                    fFloatValue += ((Number) obj2).floatValue();
                                }
                                directionEstimator.direction = Math.signum(fFloatValue / fArr.length);
                                magneticNotificationRowManagerImpl.snapNeighborsBack(null);
                                MagneticRowListener magneticRowListenerSwipedListener2 = MagneticNotificationRowManagerImpl.swipedListener(magneticNotificationRowManagerImpl.currentMagneticListeners);
                                if (magneticRowListenerSwipedListener2 != null) {
                                    float f2 = directionEstimator.direction;
                                    NotificationStackScrollLayoutController.AnonymousClass8 anonymousClass82 = magneticNotificationRowManagerImpl.magneticSwipeInfoProvider;
                                    if (anonymousClass82 == null || (velocityTracker = (notificationSwipeHelper = anonymousClass82.this$0.mSwipeHelper).mVelocityTracker) == null) {
                                        xVelocity = 0.0f;
                                    } else {
                                        velocityTracker.computeCurrentVelocity(1000, notificationSwipeHelper.mDensityScale * 4000.0f);
                                        xVelocity = notificationSwipeHelper.mVelocityTracker.getXVelocity();
                                    }
                                    ExpandableView.AnonymousClass2 anonymousClass2 = (ExpandableView.AnonymousClass2) magneticRowListenerSwipedListener2;
                                    anonymousClass2.cancelMagneticAnimations();
                                    SpringForce springForce = magneticNotificationRowManagerImpl.detachForce;
                                    float fAbs = Math.abs(xVelocity) * f2;
                                    ExpandableView expandableView = anonymousClass2.this$0;
                                    expandableView.cancelTranslationAnimations();
                                    SpringAnimation springAnimation = expandableView.mMagneticAnimator;
                                    springAnimation.mSpring = springForce;
                                    springAnimation.mVelocity = fAbs;
                                    springAnimation.animateToFinalPosition(f);
                                    magneticNotificationRowManagerImpl.notificationRoundnessManager.setRoundnessForAffectedViews(magneticNotificationRowManagerImpl.detachedRoundnessSet, true);
                                    MSDLToken mSDLToken = MSDLToken.SWIPE_THRESHOLD_INDICATOR;
                                    MSDLPlayer.Companion companion = MSDLPlayer.Companion;
                                    mSDLPlayer.playToken(mSDLToken, null);
                                }
                                magneticNotificationRowManagerImpl.setCurrentState(MagneticNotificationRowManagerImpl.State.DETACHED);
                            } else {
                                magneticNotificationRowManagerImpl.pullTargets(f, true);
                            }
                        } else {
                            if (iOrdinal != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            directionEstimator.recordTranslation(f);
                            if (Math.abs(f) <= magneticNotificationRowManagerImpl.magneticAttachThreshold) {
                                magneticNotificationRowManagerImpl.updateRoundness(f, true);
                                float f3 = directionEstimator.direction;
                                NotificationStackScrollLayoutController.AnonymousClass8 anonymousClass83 = magneticNotificationRowManagerImpl.magneticSwipeInfoProvider;
                                if (anonymousClass83 == null || (velocityTracker2 = (notificationSwipeHelper2 = anonymousClass83.this$0.mSwipeHelper).mVelocityTracker) == null) {
                                    xVelocity2 = 0.0f;
                                } else {
                                    velocityTracker2.computeCurrentVelocity(1000, notificationSwipeHelper2.mDensityScale * 4000.0f);
                                    xVelocity2 = notificationSwipeHelper2.mVelocityTracker.getXVelocity();
                                }
                                MSDLToken mSDLToken2 = MSDLToken.SWIPE_THRESHOLD_INDICATOR;
                                MSDLPlayer.Companion companion2 = MSDLPlayer.Companion;
                                mSDLPlayer.playToken(mSDLToken2, null);
                                for (Object obj3 : magneticNotificationRowManagerImpl.currentMagneticListeners) {
                                    int i5 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        throw null;
                                    }
                                    MagneticRowListener magneticRowListener = (MagneticRowListener) obj3;
                                    float fFloatValue2 = ((Number) MagneticNotificationRowManagerImpl.MAGNETIC_TRANSLATION_MULTIPLIERS.get(i)).floatValue() * f;
                                    SpringForce springForce2 = new SpringForce();
                                    springForce2.setStiffness(850.0f);
                                    springForce2.setDampingRatio(0.95f);
                                    float fAbs2 = i == magneticNotificationRowManagerImpl.currentMagneticListeners.size() / 2 ? Math.abs(xVelocity2) * (-f3) : 0.0f;
                                    if (magneticRowListener != null) {
                                        ((ExpandableView.AnonymousClass2) magneticRowListener).cancelMagneticAnimations();
                                    }
                                    if (magneticRowListener != null) {
                                        ExpandableView expandableView2 = ((ExpandableView.AnonymousClass2) magneticRowListener).this$0;
                                        expandableView2.cancelTranslationAnimations();
                                        SpringAnimation springAnimation2 = expandableView2.mMagneticAnimator;
                                        springAnimation2.mSpring = springForce2;
                                        springAnimation2.mVelocity = fAbs2;
                                        springAnimation2.animateToFinalPosition(fFloatValue2);
                                    }
                                    i = i5;
                                }
                                directionEstimator.reset();
                                magneticNotificationRowManagerImpl.setCurrentState(MagneticNotificationRowManagerImpl.State.PULLING);
                            } else {
                                MagneticRowListener magneticRowListenerSwipedListener3 = MagneticNotificationRowManagerImpl.swipedListener(magneticNotificationRowManagerImpl.currentMagneticListeners);
                                if (magneticRowListenerSwipedListener3 != null) {
                                    ExpandableView expandableView3 = ((ExpandableView.AnonymousClass2) magneticRowListenerSwipedListener3).this$0;
                                    SpringAnimation springAnimation3 = expandableView3.mMagneticAnimator;
                                    if (springAnimation3.mRunning) {
                                        springAnimation3.animateToFinalPosition(f);
                                    } else {
                                        expandableView3.setTranslation(f);
                                    }
                                }
                            }
                        }
                        i = 1;
                    } else {
                        NotificationRowLogger notificationRowLogger = magneticNotificationRowManagerImpl.logger;
                        MagneticNotificationRowManagerImpl.State state = magneticNotificationRowManagerImpl.currentState;
                        String str = expandableNotificationRow.mLoggingKey;
                        LogBuffer logBuffer = notificationRowLogger.buffer;
                        LogMessage logMessageObtain = logBuffer.obtain("NotifRow", LogLevel.ERROR, new NotificationRowLogger$$ExternalSyntheticLambda0(2), null);
                        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                        logMessageImpl.str1 = str;
                        logMessageImpl.str2 = state.name();
                        logBuffer.commit(logMessageObtain);
                    }
                }
            }
            if (i == 0) {
                ((ExpandableNotificationRow) swipeableView).setTranslation(f);
            }
        }
    }

    public boolean shouldResetMenu(boolean z) {
        View view = this.mMenuExposedView;
        if (view != null) {
            return z || view != this.mTranslatingParentView;
        }
        return false;
    }

    @Override // com.android.systemui.SwipeHelper
    public final void snapChild(View view, float f, float f2) {
        NotificationCallback notificationCallback = this.mCallback;
        if (view instanceof SwipeableView) {
            superSnapChild(view, f, f2);
        }
        ((NotificationStackScrollLayoutController.AnonymousClass8) notificationCallback).onMagneticInteractionEnd(view, f2, false);
        notificationCallback.getClass();
        if (f == 0.0f) {
            handleMenuCoveredOrDismissed();
        }
    }

    public void snapClosed(View view, float f) {
        snapChild(view, 0.0f, f);
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationSwipeActionHelper
    public final void snapOpen(View view, int i, float f) {
        snapChild(view, i, f);
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationSwipeActionHelper
    public final void snooze(StatusBarNotification statusBarNotification, NotificationSwipeActionHelper.SnoozeOption snoozeOption) {
        ((NotificationStackScrollLayoutController.AnonymousClass8) this.mCallback).this$0.mNotificationsController.setNotificationSnoozed(statusBarNotification, snoozeOption);
    }

    public void superDismissChild(View view, float f, boolean z) {
        dismissChild(view, f, null, 0L, z, 0L, false);
    }

    public void superSnapChild(View view, float f, float f2) {
        PhysicsAnimator companion;
        Animator animator;
        boolean zCanChildBeDismissed = ((NotificationStackScrollLayoutController.AnonymousClass8) super.mCallback).canChildBeDismissed(view);
        this.mSnapBackDirection = getTranslation(view) - f;
        boolean z = view instanceof ExpandableNotificationRow;
        if (z && (animator = ((ExpandableNotificationRow) view).mTranslateAnim) != null) {
            animator.cancel();
        }
        PhysicsAnimator.Companion.getInstance(view).cancel();
        PhysicsAnimator.SpringConfig springConfig = this.mSnapBackSpringConfig;
        if (z) {
            companion = PhysicsAnimator.Companion.getInstance((ExpandableNotificationRow) view);
            ExpandableNotificationRow.AnonymousClass2 anonymousClass2 = ExpandableNotificationRow.TRANSLATE_CONTENT;
            anonymousClass2.getName();
            FloatPropertyCompat.AnonymousClass1 anonymousClass1 = new FloatPropertyCompat.AnonymousClass1();
            anonymousClass1.val$property = anonymousClass2;
            VarHandle.storeStoreFence();
            companion.spring(anonymousClass1, f, f2, springConfig);
        } else {
            companion = PhysicsAnimator.Companion.getInstance(view);
            companion.spring(DynamicAnimation.TRANSLATION_X, f, f2, springConfig);
        }
        SwipeHelper$$ExternalSyntheticLambda1 swipeHelper$$ExternalSyntheticLambda1 = new SwipeHelper$$ExternalSyntheticLambda1();
        swipeHelper$$ExternalSyntheticLambda1.f$0 = this;
        swipeHelper$$ExternalSyntheticLambda1.f$1 = zCanChildBeDismissed;
        swipeHelper$$ExternalSyntheticLambda1.f$2 = f;
        VarHandle.storeStoreFence();
        companion.updateListeners.add(swipeHelper$$ExternalSyntheticLambda1);
        SwipeHelper$$ExternalSyntheticLambda2 swipeHelper$$ExternalSyntheticLambda2 = new SwipeHelper$$ExternalSyntheticLambda2();
        swipeHelper$$ExternalSyntheticLambda2.f$0 = this;
        swipeHelper$$ExternalSyntheticLambda2.f$1 = view;
        swipeHelper$$ExternalSyntheticLambda2.f$2 = zCanChildBeDismissed;
        swipeHelper$$ExternalSyntheticLambda2.f$3 = f;
        VarHandle.storeStoreFence();
        companion.endListeners.add(swipeHelper$$ExternalSyntheticLambda2);
        this.mSnappingChild = true;
        companion.start();
    }

    public boolean swipedFarEnough() {
        return Math.abs(getTranslation(this.mTouchedView)) > ((float) this.mTouchedView.getMeasuredWidth()) * 0.6f;
    }

    @Override // com.android.systemui.SwipeHelper
    public boolean swipedFastEnough() {
        float xVelocity = this.mVelocityTracker.getXVelocity();
        float translation = getTranslation(this.mTouchedView);
        if (Math.abs(xVelocity) > getEscapeVelocity()) {
            if ((xVelocity > 0.0f) == (translation > 0.0f)) {
                return true;
            }
        }
        return false;
    }
}
