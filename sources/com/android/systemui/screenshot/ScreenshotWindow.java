package com.android.systemui.screenshot;

import android.R;
import android.content.Context;
import android.os.IBinder;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.android.internal.policy.PhoneWindow;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ScreenshotWindow {
    public boolean attachRequested;
    public boolean detachRequested;
    public final WindowManager.LayoutParams params;
    public final boolean shouldConsumeInsets;
    public final PhoneWindow window;
    public final WindowManager windowManager;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ScreenshotWindow$removeWindow$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ScreenshotWindow this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.removeWindow();
        }
    }

    public ScreenshotWindow(Context context, boolean z, Display display) {
        this.shouldConsumeInsets = z;
        Context contextCreateWindowContext = context.createDisplayContext(display).createWindowContext(2036, null);
        WindowManager windowManager = (WindowManager) contextCreateWindowContext.getSystemService(WindowManager.class);
        this.windowManager = windowManager;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 0, 0, 2036, 918816, -3);
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.privateFlags |= 536870912;
        layoutParams.setTitle("ScreenshotUI");
        this.params = layoutParams;
        PhoneWindow phoneWindow = new PhoneWindow(contextCreateWindowContext);
        this.window = phoneWindow;
        phoneWindow.requestFeature(1);
        phoneWindow.requestFeature(13);
        phoneWindow.setBackgroundDrawableResource(R.color.transparent);
        phoneWindow.setWindowManager(windowManager, (IBinder) null, (String) null);
    }

    public final void attachWindow() {
        View decorView = this.window.getDecorView();
        if (decorView.isAttachedToWindow() || this.attachRequested) {
            return;
        }
        this.attachRequested = true;
        this.windowManager.addView(decorView, this.params);
        decorView.requestApplyInsets();
        ViewGroup viewGroup = (ViewGroup) decorView.requireViewById(R.id.content);
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        if (this.shouldConsumeInsets) {
            viewGroup.setOnApplyWindowInsetsListener(ScreenshotWindow$attachWindow$1$1.INSTANCE);
        }
        onAttach();
    }

    public final void removeWindow() {
        View viewPeekDecorView = this.window.peekDecorView();
        if (viewPeekDecorView != null && viewPeekDecorView.isAttachedToWindow()) {
            onDetach();
            this.windowManager.removeViewImmediate(viewPeekDecorView);
            this.detachRequested = false;
        }
        if (!this.attachRequested || this.detachRequested) {
            return;
        }
        this.detachRequested = true;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        whenWindowAttached(anonymousClass1);
    }

    public final void setFocusable(boolean z) {
        View viewPeekDecorView;
        WindowManager.LayoutParams layoutParams = this.params;
        int i = layoutParams.flags;
        if (z) {
            layoutParams.flags = i & (-9);
        } else {
            layoutParams.flags = i | 8;
        }
        if (layoutParams.flags == i || (viewPeekDecorView = this.window.peekDecorView()) == null || !viewPeekDecorView.isAttachedToWindow()) {
            return;
        }
        this.windowManager.updateViewLayout(viewPeekDecorView, this.params);
    }

    public final void whenWindowAttached(Runnable runnable) {
        View decorView = this.window.getDecorView();
        if (decorView.isAttachedToWindow()) {
            runnable.run();
            return;
        }
        ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
        ViewTreeObserverOnWindowAttachListenerC07521 viewTreeObserverOnWindowAttachListenerC07521 = new ViewTreeObserverOnWindowAttachListenerC07521();
        viewTreeObserverOnWindowAttachListenerC07521.this$0 = this;
        viewTreeObserverOnWindowAttachListenerC07521.$decorView = decorView;
        viewTreeObserverOnWindowAttachListenerC07521.$action = runnable;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnWindowAttachListener(viewTreeObserverOnWindowAttachListenerC07521);
    }

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ScreenshotWindow$whenWindowAttached$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ViewTreeObserverOnWindowAttachListenerC07521 implements ViewTreeObserver.OnWindowAttachListener {
        public /* synthetic */ Runnable $action;
        public /* synthetic */ View $decorView;
        public /* synthetic */ ScreenshotWindow this$0;

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public final void onWindowAttached() {
            this.this$0.attachRequested = false;
            this.$decorView.getViewTreeObserver().removeOnWindowAttachListener(this);
            this.$action.run();
        }

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public final void onWindowDetached() {
        }
    }

    public void onAttach() {
    }

    public void onDetach() {
    }
}
