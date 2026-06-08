package com.android.wm.shell.common.split;

import android.view.DragEvent;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OffscreenTouchZone {
    public final AnonymousClass2 mDragListener;
    public GestureDetector mGestureDetector;
    public TouchInterceptLayer mInterceptLayer;
    public final boolean mIsTopLeft;
    public final Runnable mOnClickRunnable;
    public final AnonymousClass1 mTapDetector = new GestureDetector.SimpleOnGestureListener() { // from class: com.android.wm.shell.common.split.OffscreenTouchZone.1
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            OffscreenTouchZone.this.mOnClickRunnable.run();
            return true;
        }
    };
    public final AnonymousClass3 mTouchListener;

    /* JADX INFO: renamed from: com.android.wm.shell.common.split.OffscreenTouchZone$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements View.OnDragListener {
        public /* synthetic */ OffscreenTouchZone this$0;

        @Override // android.view.View.OnDragListener
        public final boolean onDrag(View view, DragEvent dragEvent) {
            if (dragEvent.getAction() != 5) {
                return false;
            }
            this.this$0.mOnClickRunnable.run();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.common.split.OffscreenTouchZone$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements View.OnTouchListener {
        public /* synthetic */ OffscreenTouchZone this$0;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return this.this$0.mGestureDetector.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.wm.shell.common.split.OffscreenTouchZone$1] */
    public OffscreenTouchZone(Runnable runnable, boolean z) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDragListener = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTouchListener = anonymousClass3;
        this.mIsTopLeft = z;
        this.mOnClickRunnable = runnable;
    }
}
