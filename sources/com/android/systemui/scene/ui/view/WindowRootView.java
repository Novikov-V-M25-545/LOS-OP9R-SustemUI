package com.android.systemui.scene.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.DisplayCutout;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.bouncer.ui.BouncerViewImpl;
import com.android.systemui.compose.ComposeInitializer;
import com.android.systemui.keyevent.domain.interactor.SysUIKeyEventHandler;
import com.android.systemui.keyguard.domain.interactor.KeyguardKeyEventInteractor;
import com.android.systemui.lifecycle.ViewLifecycleOwner;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.res.R$styleable;
import com.android.systemui.statusbar.NotificationInsetsImpl;
import com.android.wm.shell.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WindowRootView extends FrameLayout {
    public NotificationInsetsImpl layoutInsetsController;
    public int leftInset;
    public WindowInsets previousInsets;
    public int rightInset;
    public WindowRootViewKeyEventHandler windowRootViewKeyEventHandler;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LayoutParams extends FrameLayout.LayoutParams {
        public boolean ignoreRightInset;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r5) {
        /*
            r4 = this;
            com.android.systemui.scene.ui.view.WindowRootViewKeyEventHandler r0 = r4.windowRootViewKeyEventHandler
            r1 = 0
            if (r0 != 0) goto L6
            r0 = r1
        L6:
            com.android.systemui.classifier.FalsingCollector r0 = r0.falsingCollector
            r0.onKeyEvent(r5)
            com.android.systemui.scene.ui.view.WindowRootViewKeyEventHandler r0 = r4.windowRootViewKeyEventHandler
            if (r0 != 0) goto L10
            r0 = r1
        L10:
            dagger.Lazy r0 = r0.sysUIKeyEventHandlerLazy
            java.lang.Object r0 = r0.get()
            com.android.systemui.keyevent.domain.interactor.SysUIKeyEventHandler r0 = (com.android.systemui.keyevent.domain.interactor.SysUIKeyEventHandler) r0
            com.android.systemui.keyguard.domain.interactor.KeyguardKeyEventInteractor r0 = r0.keyguardKeyEventInteractor
            com.android.systemui.plugins.statusbar.StatusBarStateController r2 = r0.statusBarStateController
            int r2 = r2.getState()
            r3 = 1
            if (r2 != r3) goto L3a
            com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager r0 = r0.statusBarKeyguardViewManager
            com.android.systemui.bouncer.ui.BouncerViewImpl r0 = r0.mPrimaryBouncerView
            com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$delegate$1 r2 = r0.getDelegate()
            if (r2 == 0) goto L3a
            com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$delegate$1 r0 = r0.getDelegate()
            com.android.keyguard.KeyguardSecurityContainerController r0 = r0.$securityContainerController
            boolean r0 = r0.interceptMediaKey(r5)
            if (r0 == 0) goto L3a
            goto L40
        L3a:
            boolean r0 = super.dispatchKeyEvent(r5)
            if (r0 == 0) goto L41
        L40:
            return r3
        L41:
            com.android.systemui.scene.ui.view.WindowRootViewKeyEventHandler r4 = r4.windowRootViewKeyEventHandler
            if (r4 != 0) goto L46
            goto L47
        L46:
            r1 = r4
        L47:
            dagger.Lazy r4 = r1.sysUIKeyEventHandlerLazy
            java.lang.Object r4 = r4.get()
            com.android.systemui.keyevent.domain.interactor.SysUIKeyEventHandler r4 = (com.android.systemui.keyevent.domain.interactor.SysUIKeyEventHandler) r4
            boolean r4 = r4.dispatchKeyEvent(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.ui.view.WindowRootView.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        InputDevice device;
        WindowRootViewKeyEventHandler windowRootViewKeyEventHandler = this.windowRootViewKeyEventHandler;
        if (windowRootViewKeyEventHandler == null) {
            windowRootViewKeyEventHandler = null;
        }
        KeyguardKeyEventInteractor keyguardKeyEventInteractor = ((SysUIKeyEventHandler) windowRootViewKeyEventHandler.sysUIKeyEventHandlerLazy.get()).keyguardKeyEventInteractor;
        keyguardKeyEventInteractor.getClass();
        if (keyEvent.getAction() == 0 && (device = keyEvent.getDevice()) != null && device.isFullKeyboard() && device.isExternal()) {
            PowerInteractor.onUserTouch$default(keyguardKeyEventInteractor.powerInteractor);
        }
        if (keyEvent.getKeyCode() != 4 || keyguardKeyEventInteractor.statusBarStateController.getState() != 1) {
            return false;
        }
        BouncerViewImpl bouncerViewImpl = keyguardKeyEventInteractor.statusBarKeyguardViewManager.mPrimaryBouncerView;
        if (bouncerViewImpl.getDelegate() == null || bouncerViewImpl.getDelegate().$securityContainerController.mCurrentSecurityMode != KeyguardSecurityModel.SecurityMode.Password) {
            return false;
        }
        return keyguardKeyEventInteractor.backActionInteractor.onBackRequested();
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        int safeInsetRight;
        int safeInsetLeft;
        if (Intrinsics.areEqual(windowInsets, this.previousInsets)) {
            return windowInsets;
        }
        Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars());
        if (getFitsSystemWindows()) {
            if (insetsIgnoringVisibility.top != getPaddingTop() || insetsIgnoringVisibility.bottom != getPaddingBottom()) {
                setPadding(0, 0, 0, 0);
            }
        } else if (getPaddingLeft() != 0 || getPaddingRight() != 0 || getPaddingTop() != 0 || getPaddingBottom() != 0) {
            setPadding(0, 0, 0, 0);
        }
        this.leftInset = 0;
        this.rightInset = 0;
        DisplayCutout displayCutout = getRootWindowInsets().getDisplayCutout();
        NotificationInsetsImpl notificationInsetsImpl = this.layoutInsetsController;
        if (notificationInsetsImpl == null) {
            notificationInsetsImpl = null;
        }
        notificationInsetsImpl.getClass();
        Insets insetsIgnoringVisibility2 = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars());
        if (displayCutout != null) {
            safeInsetLeft = displayCutout.getSafeInsetLeft();
            safeInsetRight = displayCutout.getSafeInsetRight();
        } else {
            safeInsetRight = 0;
            safeInsetLeft = 0;
        }
        Pair pair = new Pair(Integer.valueOf(Math.max(insetsIgnoringVisibility2.left, safeInsetLeft)), Integer.valueOf(Math.max(insetsIgnoringVisibility2.right, safeInsetRight)));
        this.leftInset = ((Number) pair.first).intValue();
        this.rightInset = ((Number) pair.second).intValue();
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getLayoutParams() instanceof LayoutParams) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (!layoutParams.ignoreRightInset) {
                    int i2 = ((FrameLayout.LayoutParams) layoutParams).rightMargin;
                    int i3 = this.rightInset;
                    if (i2 != i3 || ((FrameLayout.LayoutParams) layoutParams).leftMargin != this.leftInset) {
                        layoutParams.setMargins(this.leftInset, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, i3, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                        z = true;
                    }
                }
            }
        }
        if (z) {
            requestLayout();
        }
        this.previousInsets = new WindowInsets(windowInsets);
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object parent = getParent();
        if (!(parent instanceof View) || ((View) parent).getId() == 16908290) {
            ComposeInitializer.onAttachedToWindow$default(ComposeInitializer.INSTANCE, this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Object parent = getParent();
        if (!(parent instanceof View) || ((View) parent).getId() == 16908290) {
            ((ViewLifecycleOwner) ViewTreeLifecycleOwner.get(this)).onDestroy();
            setTag(R.id.view_tree_lifecycle_owner, null);
            setTag(R.id.view_tree_saved_state_registry_owner, null);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        LayoutParams layoutParams = new LayoutParams(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.StatusBarWindowView_Layout);
        layoutParams.ignoreRightInset = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return layoutParams;
    }
}
