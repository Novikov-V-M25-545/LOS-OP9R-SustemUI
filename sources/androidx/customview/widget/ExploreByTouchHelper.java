package androidx.customview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ExploreByTouchHelper extends AccessibilityDelegateCompat {
    public static final Rect INVALID_BOUNDS = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, ConstraintSet.Layout.UNSET_GONE_MARGIN, ConstraintSet.Layout.UNSET_GONE_MARGIN);
    public static final AnonymousClass1 NODE_ADAPTER = new AnonymousClass1();
    public static final AnonymousClass1 SPARSE_VALUES_ADAPTER = new AnonymousClass1();
    public final View mHost;
    public final AccessibilityManager mManager;
    public MyNodeProvider mNodeProvider;
    public final Rect mTempScreenRect = new Rect();
    public final Rect mTempParentRect = new Rect();
    public final Rect mTempVisibleRect = new Rect();
    public final int[] mTempGlobalRect = new int[2];
    public int mAccessibilityFocusedVirtualViewId = ConstraintSet.Layout.UNSET_GONE_MARGIN;
    public int mKeyboardFocusedVirtualViewId = ConstraintSet.Layout.UNSET_GONE_MARGIN;
    public int mHoveredVirtualViewId = ConstraintSet.Layout.UNSET_GONE_MARGIN;

    /* JADX INFO: renamed from: androidx.customview.widget.ExploreByTouchHelper$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MyNodeProvider extends AccessibilityNodeProviderCompat {
        public MyNodeProvider() {
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        public final AccessibilityNodeInfoCompat createAccessibilityNodeInfo(int i) {
            return AccessibilityNodeInfoCompat.wrap(AccessibilityNodeInfo.obtain(ExploreByTouchHelper.this.obtainAccessibilityNodeInfo(i).mInfo));
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        public final AccessibilityNodeInfoCompat findFocus(int i) {
            ExploreByTouchHelper exploreByTouchHelper = ExploreByTouchHelper.this;
            int i2 = i == 2 ? exploreByTouchHelper.mAccessibilityFocusedVirtualViewId : exploreByTouchHelper.mKeyboardFocusedVirtualViewId;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return createAccessibilityNodeInfo(i2);
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        public final boolean performAction(int i, int i2, Bundle bundle) {
            int i3;
            ExploreByTouchHelper exploreByTouchHelper = ExploreByTouchHelper.this;
            if (i == -1) {
                return exploreByTouchHelper.mHost.performAccessibilityAction(i2, bundle);
            }
            if (i2 == 1) {
                return exploreByTouchHelper.requestKeyboardFocusForVirtualView(i);
            }
            if (i2 == 2) {
                return exploreByTouchHelper.clearKeyboardFocusForVirtualView(i);
            }
            if (i2 != 64) {
                if (i2 != 128) {
                    return exploreByTouchHelper.onPerformActionForVirtualView(i, i2, bundle);
                }
                if (exploreByTouchHelper.mAccessibilityFocusedVirtualViewId != i) {
                    return false;
                }
                exploreByTouchHelper.mAccessibilityFocusedVirtualViewId = ConstraintSet.Layout.UNSET_GONE_MARGIN;
                exploreByTouchHelper.mHost.invalidate();
                exploreByTouchHelper.sendEventForVirtualView(i, 65536);
                return true;
            }
            if (!exploreByTouchHelper.mManager.isEnabled() || !exploreByTouchHelper.mManager.isTouchExplorationEnabled() || (i3 = exploreByTouchHelper.mAccessibilityFocusedVirtualViewId) == i) {
                return false;
            }
            if (i3 != Integer.MIN_VALUE) {
                exploreByTouchHelper.mAccessibilityFocusedVirtualViewId = ConstraintSet.Layout.UNSET_GONE_MARGIN;
                exploreByTouchHelper.mHost.invalidate();
                exploreByTouchHelper.sendEventForVirtualView(i3, 65536);
            }
            exploreByTouchHelper.mAccessibilityFocusedVirtualViewId = i;
            exploreByTouchHelper.mHost.invalidate();
            exploreByTouchHelper.sendEventForVirtualView(i, 32768);
            return true;
        }
    }

    public ExploreByTouchHelper(View view) {
        this.mHost = view;
        this.mManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public final boolean clearKeyboardFocusForVirtualView(int i) {
        if (this.mKeyboardFocusedVirtualViewId != i) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        sendEventForVirtualView(i, 8);
        return true;
    }

    public final AccessibilityEvent createEvent$1(int i, int i2) {
        if (i == -1) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
            this.mHost.onInitializeAccessibilityEvent(accessibilityEventObtain);
            return accessibilityEventObtain;
        }
        AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain(i2);
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatObtainAccessibilityNodeInfo = obtainAccessibilityNodeInfo(i);
        accessibilityEventObtain2.getText().add(accessibilityNodeInfoCompatObtainAccessibilityNodeInfo.getText());
        accessibilityEventObtain2.setContentDescription(accessibilityNodeInfoCompatObtainAccessibilityNodeInfo.mInfo.getContentDescription());
        accessibilityEventObtain2.setScrollable(accessibilityNodeInfoCompatObtainAccessibilityNodeInfo.mInfo.isScrollable());
        accessibilityEventObtain2.setPassword(accessibilityNodeInfoCompatObtainAccessibilityNodeInfo.mInfo.isPassword());
        accessibilityEventObtain2.setEnabled(accessibilityNodeInfoCompatObtainAccessibilityNodeInfo.mInfo.isEnabled());
        accessibilityEventObtain2.setChecked(accessibilityNodeInfoCompatObtainAccessibilityNodeInfo.mInfo.isChecked());
        onPopulateEventForVirtualView(i, accessibilityEventObtain2);
        if (accessibilityEventObtain2.getText().isEmpty() && accessibilityEventObtain2.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain2.setClassName(accessibilityNodeInfoCompatObtainAccessibilityNodeInfo.mInfo.getClassName());
        accessibilityEventObtain2.setSource(this.mHost, i);
        accessibilityEventObtain2.setPackageName(this.mHost.getContext().getPackageName());
        return accessibilityEventObtain2;
    }

    public final AccessibilityNodeInfoCompat createNodeForChild(int i) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatWrap = AccessibilityNodeInfoCompat.wrap(AccessibilityNodeInfo.obtain());
        accessibilityNodeInfoCompatWrap.mInfo.setEnabled(true);
        accessibilityNodeInfoCompatWrap.mInfo.setFocusable(true);
        accessibilityNodeInfoCompatWrap.setClassName("android.view.View");
        Rect rect = INVALID_BOUNDS;
        accessibilityNodeInfoCompatWrap.mInfo.setBoundsInParent(rect);
        accessibilityNodeInfoCompatWrap.setBoundsInScreen(rect);
        View view = this.mHost;
        accessibilityNodeInfoCompatWrap.mParentVirtualDescendantId = -1;
        accessibilityNodeInfoCompatWrap.mInfo.setParent(view);
        onPopulateNodeForVirtualView(i, accessibilityNodeInfoCompatWrap);
        if (accessibilityNodeInfoCompatWrap.getText() == null && accessibilityNodeInfoCompatWrap.mInfo.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoCompatWrap.mInfo.getBoundsInParent(this.mTempParentRect);
        accessibilityNodeInfoCompatWrap.mInfo.getBoundsInScreen(this.mTempScreenRect);
        if (this.mTempParentRect.equals(rect) && this.mTempScreenRect.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds or screen bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfoCompatWrap.mInfo.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoCompatWrap.mInfo.setPackageName(this.mHost.getContext().getPackageName());
        View view2 = this.mHost;
        accessibilityNodeInfoCompatWrap.mVirtualDescendantId = i;
        accessibilityNodeInfoCompatWrap.mInfo.setSource(view2, i);
        if (this.mAccessibilityFocusedVirtualViewId == i) {
            accessibilityNodeInfoCompatWrap.mInfo.setAccessibilityFocused(true);
            accessibilityNodeInfoCompatWrap.addAction(128);
        } else {
            accessibilityNodeInfoCompatWrap.mInfo.setAccessibilityFocused(false);
            accessibilityNodeInfoCompatWrap.addAction(64);
        }
        boolean z = this.mKeyboardFocusedVirtualViewId == i;
        if (z) {
            accessibilityNodeInfoCompatWrap.addAction(2);
        } else if (accessibilityNodeInfoCompatWrap.mInfo.isFocusable()) {
            accessibilityNodeInfoCompatWrap.addAction(1);
        }
        accessibilityNodeInfoCompatWrap.mInfo.setFocused(z);
        View view3 = this.mHost;
        int[] iArr = this.mTempGlobalRect;
        view3.getLocationOnScreen(iArr);
        if (this.mTempScreenRect.equals(rect)) {
            Rect rect2 = this.mTempParentRect;
            accessibilityNodeInfoCompatWrap.mInfo.setBoundsInParent(rect2);
            Rect rect3 = new Rect();
            rect3.set(rect2);
            if (accessibilityNodeInfoCompatWrap.mParentVirtualDescendantId != -1) {
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatWrap2 = AccessibilityNodeInfoCompat.wrap(AccessibilityNodeInfo.obtain());
                Rect rect4 = new Rect();
                for (int i2 = accessibilityNodeInfoCompatWrap.mParentVirtualDescendantId; i2 != -1; i2 = accessibilityNodeInfoCompatWrap2.mParentVirtualDescendantId) {
                    View view4 = this.mHost;
                    accessibilityNodeInfoCompatWrap2.mParentVirtualDescendantId = -1;
                    accessibilityNodeInfoCompatWrap2.mInfo.setParent(view4, -1);
                    accessibilityNodeInfoCompatWrap2.mInfo.setBoundsInParent(INVALID_BOUNDS);
                    onPopulateNodeForVirtualView(i2, accessibilityNodeInfoCompatWrap2);
                    accessibilityNodeInfoCompatWrap2.mInfo.getBoundsInParent(rect4);
                    rect3.offset(rect4.left, rect4.top);
                }
            }
            this.mHost.getLocationOnScreen(iArr);
            rect3.offset(iArr[0] - this.mHost.getScrollX(), iArr[1] - this.mHost.getScrollY());
            accessibilityNodeInfoCompatWrap.setBoundsInScreen(rect3);
            accessibilityNodeInfoCompatWrap.mInfo.getBoundsInScreen(this.mTempScreenRect);
        }
        if (this.mHost.getLocalVisibleRect(this.mTempVisibleRect)) {
            this.mTempVisibleRect.offset(iArr[0] - this.mHost.getScrollX(), iArr[1] - this.mHost.getScrollY());
            if (this.mTempScreenRect.intersect(this.mTempVisibleRect)) {
                accessibilityNodeInfoCompatWrap.setBoundsInScreen(this.mTempScreenRect);
                Rect rect5 = this.mTempScreenRect;
                if (rect5 != null && !rect5.isEmpty() && this.mHost.getWindowVisibility() == 0) {
                    Object parent = this.mHost.getParent();
                    while (true) {
                        if (parent instanceof View) {
                            View view5 = (View) parent;
                            if (view5.getAlpha() <= 0.0f || view5.getVisibility() != 0) {
                                break;
                            }
                            parent = view5.getParent();
                        } else if (parent != null) {
                            accessibilityNodeInfoCompatWrap.mInfo.setVisibleToUser(true);
                        }
                    }
                }
            }
        }
        return accessibilityNodeInfoCompatWrap;
    }

    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i;
        if (!this.mManager.isEnabled() || !this.mManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int virtualViewAt = getVirtualViewAt(motionEvent.getX(), motionEvent.getY());
            int i2 = this.mHoveredVirtualViewId;
            if (i2 != virtualViewAt) {
                this.mHoveredVirtualViewId = virtualViewAt;
                sendEventForVirtualView(virtualViewAt, 128);
                sendEventForVirtualView(i2, LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT);
            }
            if (virtualViewAt == Integer.MIN_VALUE) {
                return false;
            }
        } else {
            if (action != 10 || (i = this.mHoveredVirtualViewId) == Integer.MIN_VALUE) {
                return false;
            }
            if (i != Integer.MIN_VALUE) {
                this.mHoveredVirtualViewId = ConstraintSet.Layout.UNSET_GONE_MARGIN;
                sendEventForVirtualView(i, LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT);
                return true;
            }
        }
        return true;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final AccessibilityNodeProviderCompat getAccessibilityNodeProvider(View view) {
        if (this.mNodeProvider == null) {
            this.mNodeProvider = new MyNodeProvider();
        }
        return this.mNodeProvider;
    }

    public abstract int getVirtualViewAt(float f, float f2);

    public abstract void getVisibleVirtualViews(List list);

    public final void invalidateVirtualView(int i) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventCreateEvent$1 = createEvent$1(i, LineageHardwareManager.FEATURE_TOUCH_HOVERING);
        accessibilityEventCreateEvent$1.setContentChangeTypes(0);
        parent.requestSendAccessibilityEvent(this.mHost, accessibilityEventCreateEvent$1);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean moveFocus(int r19, android.graphics.Rect r20) {
        /*
            Method dump skipped, instruction units count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.ExploreByTouchHelper.moveFocus(int, android.graphics.Rect):boolean");
    }

    public final AccessibilityNodeInfoCompat obtainAccessibilityNodeInfo(int i) {
        if (i != -1) {
            return createNodeForChild(i);
        }
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatWrap = AccessibilityNodeInfoCompat.wrap(AccessibilityNodeInfo.obtain(this.mHost));
        View view = this.mHost;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoCompatWrap.mInfo);
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        if (accessibilityNodeInfoCompatWrap.mInfo.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            accessibilityNodeInfoCompatWrap.mInfo.addChild(this.mHost, ((Integer) arrayList.get(i2)).intValue());
        }
        return accessibilityNodeInfoCompatWrap;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.mInfo);
    }

    public abstract boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle);

    public abstract void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat);

    public final boolean requestKeyboardFocusForVirtualView(int i) {
        int i2;
        if ((!this.mHost.isFocused() && !this.mHost.requestFocus()) || (i2 = this.mKeyboardFocusedVirtualViewId) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = i;
        sendEventForVirtualView(i, 8);
        return true;
    }

    public final void sendEventForVirtualView(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return;
        }
        parent.requestSendAccessibilityEvent(this.mHost, createEvent$1(i, i2));
    }

    public void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
    }
}
