package com.android.systemui.clipboardoverlay;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewRootImpl;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.android.internal.policy.PhoneWindow;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClipboardOverlayWindow extends PhoneWindow implements ViewRootImpl.ActivityConfigCallback {
    public Context mContext;
    public boolean mKeyboardVisible;
    public ClipboardOverlayController$$ExternalSyntheticLambda0 mOnKeyboardChangeListener;
    public ClipboardOverlayController$$ExternalSyntheticLambda1 mOnOrientationChangeListener;
    public int mOrientation;
    public WindowManager.LayoutParams mWindowLayoutParams;
    public WindowManager mWindowManager;

    public final void onConfigurationChanged(Configuration configuration, int i) {
        if (this.mContext.getResources().getConfiguration().orientation != this.mOrientation) {
            this.mOnOrientationChangeListener.run();
        }
    }

    public final void withWindowAttached(Runnable runnable) {
        View decorView = getDecorView();
        if (decorView.isAttachedToWindow()) {
            runnable.run();
            return;
        }
        ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.val$decorView = decorView;
        anonymousClass1.val$action = runnable;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnWindowAttachListener(anonymousClass1);
    }

    /* JADX INFO: renamed from: com.android.systemui.clipboardoverlay.ClipboardOverlayWindow$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ViewTreeObserver.OnWindowAttachListener {
        public /* synthetic */ Runnable val$action;
        public /* synthetic */ View val$decorView;

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public final void onWindowAttached() {
            this.val$decorView.getViewTreeObserver().removeOnWindowAttachListener(this);
            this.val$action.run();
        }

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public final void onWindowDetached() {
        }
    }
}
