package com.android.wm.shell.windowdecor;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.VelocityTracker;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MoveToDesktopAnimator {
    public boolean allowSurfaceChangesOnMove;
    public float cornerRadius;
    public ValueAnimator dragToDesktopAnimator;
    public PointF mostRecentInput;
    public PointF position;
    public Rect startBounds;
    public SurfaceControl taskSurface;
    public Function0 transactionFactory;
    public VelocityTracker velocityTracker;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.MoveToDesktopAnimator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0, SurfaceControl.Transaction.class, "<init>", "<init>()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new SurfaceControl.Transaction();
        }
    }

    public final void cancelAnimator() {
        this.velocityTracker.clear();
        this.dragToDesktopAnimator.cancel();
    }

    public final float getScale() {
        return ((Float) this.dragToDesktopAnimator.getAnimatedValue()).floatValue();
    }

    public final void setTaskPosition(float f, float f2) {
        this.position.x = f - ((((Float) this.dragToDesktopAnimator.getAnimatedValue()).floatValue() * this.startBounds.width()) / 2);
        this.position.y = f2;
    }
}
