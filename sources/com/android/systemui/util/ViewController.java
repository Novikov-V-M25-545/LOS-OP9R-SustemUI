package com.android.systemui.util;

import android.view.View;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewController {
    public boolean mInited;
    public final AnonymousClass1 mOnAttachStateListener;
    public final View mView;

    /* JADX INFO: renamed from: com.android.systemui.util.ViewController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ ViewController this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.this$0.onViewAttached();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            this.this$0.onViewDetached();
        }
    }

    public ViewController(View view) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnAttachStateListener = anonymousClass1;
        this.mView = view;
    }

    public final void init() {
        if (this.mInited) {
            return;
        }
        onInit();
        this.mInited = true;
        View view = this.mView;
        AnonymousClass1 anonymousClass1 = this.mOnAttachStateListener;
        if (view != null && view.isAttachedToWindow()) {
            anonymousClass1.onViewAttachedToWindow(this.mView);
        }
        View view2 = this.mView;
        if (view2 != null) {
            view2.addOnAttachStateChangeListener(anonymousClass1);
        }
    }

    public abstract void onViewAttached();

    public abstract void onViewDetached();

    public void start() {
        init();
    }

    public void onInit() {
    }
}
