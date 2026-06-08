package com.android.systemui.statusbar.notification.headsup;

import android.os.RemoteException;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpTouchHelper implements Gefingerpoken {
    public NotificationStackScrollLayout.AnonymousClass6 mCallback;
    public boolean mCollapseSnoozes;
    public HeadsUpManager mHeadsUpManager;
    public float mInitialTouchX;
    public float mInitialTouchY;
    public NotificationPanelViewController.AnonymousClass11 mPanel;
    public ExpandableNotificationRow mPickedChild;
    public IStatusBarService mStatusBarService;
    public float mTouchSlop;
    public boolean mTouchingHeadsUpView;
    public boolean mTrackingHeadsUp;
    public int mTrackingPointer;

    @Override // com.android.systemui.Gefingerpoken
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        HeadsUpManagerImpl headsUpManagerImpl;
        HeadsUpManagerImpl.HeadsUpEntry headsUpEntry;
        int pointerId;
        NotificationPanelViewController notificationPanelViewController = this.mPanel.this$0;
        NotificationStackScrollLayout.AnonymousClass6 anonymousClass6 = this.mCallback;
        HeadsUpManager headsUpManager = this.mHeadsUpManager;
        if (this.mTouchingHeadsUpView || motionEvent.getActionMasked() == 0) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.mTrackingPointer);
            if (iFindPointerIndex < 0) {
                this.mTrackingPointer = motionEvent.getPointerId(0);
                iFindPointerIndex = 0;
            }
            float x = motionEvent.getX(iFindPointerIndex);
            float y = motionEvent.getY(iFindPointerIndex);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        float f = y - this.mInitialTouchY;
                        if (this.mTouchingHeadsUpView && Math.abs(f) > this.mTouchSlop && Math.abs(f) > Math.abs(x - this.mInitialTouchX)) {
                            setTrackingHeadsUp$1(true);
                            this.mCollapseSnoozes = f < 0.0f;
                            this.mInitialTouchX = x;
                            this.mInitialTouchY = y;
                            int translationY = (int) (this.mPickedChild.getTranslationY() + r11.mActualHeight);
                            notificationPanelViewController.setHeadsUpDraggingStartingHeight(translationY);
                            NotificationPanelViewController.m2563$$Nest$mstartExpandMotion(notificationPanelViewController, x, y, true, translationY);
                            ((HeadsUpManagerImpl) headsUpManager).unpinAll();
                            try {
                                this.mStatusBarService.clearNotificationEffects();
                            } catch (RemoteException unused) {
                            }
                            this.mTrackingPointer = -1;
                            this.mPickedChild = null;
                            this.mTouchingHeadsUpView = false;
                            return true;
                        }
                    } else if (actionMasked != 3) {
                        if (actionMasked == 6 && this.mTrackingPointer == (pointerId = motionEvent.getPointerId(motionEvent.getActionIndex()))) {
                            int i = motionEvent.getPointerId(0) != pointerId ? 0 : 1;
                            this.mTrackingPointer = motionEvent.getPointerId(i);
                            this.mInitialTouchX = motionEvent.getX(i);
                            this.mInitialTouchY = motionEvent.getY(i);
                            return false;
                        }
                    }
                }
                ExpandableNotificationRow expandableNotificationRow = this.mPickedChild;
                if (expandableNotificationRow != null && this.mTouchingHeadsUpView && (headsUpEntry = (headsUpManagerImpl = (HeadsUpManagerImpl) headsUpManager).getHeadsUpEntry(expandableNotificationRow.mKey)) != null) {
                    ((SystemClockImpl) headsUpManagerImpl.mSystemClock).getClass();
                    if (SystemClock.elapsedRealtime() < headsUpEntry.mPostTime) {
                        this.mTrackingPointer = -1;
                        this.mPickedChild = null;
                        this.mTouchingHeadsUpView = false;
                        return true;
                    }
                }
                this.mTrackingPointer = -1;
                this.mPickedChild = null;
                this.mTouchingHeadsUpView = false;
                return false;
            }
            this.mInitialTouchY = y;
            this.mInitialTouchX = x;
            setTrackingHeadsUp$1(false);
            NotificationStackScrollLayout notificationStackScrollLayout = anonymousClass6.this$0;
            NotificationStackScrollLayout notificationStackScrollLayout2 = anonymousClass6.this$0;
            ExpandableView childAtRawPosition = notificationStackScrollLayout.getChildAtRawPosition(x, y);
            this.mTouchingHeadsUpView = false;
            if (childAtRawPosition instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) childAtRawPosition;
                boolean z = !notificationStackScrollLayout2.mIsExpanded && expandableNotificationRow2.mIsHeadsUp && expandableNotificationRow2.mPinnedStatus.isPinned();
                this.mTouchingHeadsUpView = z;
                if (z) {
                    this.mPickedChild = expandableNotificationRow2;
                    return false;
                }
            } else if (childAtRawPosition == null && !notificationStackScrollLayout2.mIsExpanded) {
                HeadsUpManagerImpl.HeadsUpEntry topHeadsUpEntry = ((HeadsUpManagerImpl) headsUpManager).getTopHeadsUpEntry();
                NotificationEntry notificationEntry = topHeadsUpEntry != null ? topHeadsUpEntry.mEntry : null;
                if (notificationEntry != null && notificationEntry.isRowPinned()) {
                    this.mPickedChild = notificationEntry.row;
                    this.mTouchingHeadsUpView = true;
                }
            }
        }
        return false;
    }

    @Override // com.android.systemui.Gefingerpoken
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.mTrackingHeadsUp) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.mTrackingPointer = -1;
        this.mPickedChild = null;
        this.mTouchingHeadsUpView = false;
        setTrackingHeadsUp$1(false);
        return true;
    }

    public final void setTrackingHeadsUp$1(boolean z) {
        this.mTrackingHeadsUp = z;
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, ((HeadsUpManagerImpl) this.mHeadsUpManager).mTrackingHeadsUp, null);
        NotificationPanelViewController.AnonymousClass11 anonymousClass11 = this.mPanel;
        ExpandableNotificationRow expandableNotificationRow = z ? this.mPickedChild : null;
        NotificationPanelViewController notificationPanelViewController = anonymousClass11.this$0;
        if (expandableNotificationRow != null) {
            NotificationPanelViewController notificationPanelViewController2 = notificationPanelViewController.mShadeHeadsUpTracker.this$0;
            notificationPanelViewController2.mTrackedHeadsUpNotification = expandableNotificationRow;
            for (int i = 0; i < notificationPanelViewController2.mTrackingHeadsUpListeners.size(); i++) {
                ((Consumer) notificationPanelViewController2.mTrackingHeadsUpListeners.get(i)).accept(expandableNotificationRow);
            }
            notificationPanelViewController.mExpandingFromHeadsUp = true;
        }
    }
}
