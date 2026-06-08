package com.android.systemui.biometrics;

import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.android.systemui.biometrics.ui.view.UdfpsTouchOverlay;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UdfpsControllerOverlay$show$2$1 implements AccessibilityManager.TouchExplorationStateChangeListener {
    public /* synthetic */ UdfpsTouchOverlay $this_apply;
    public /* synthetic */ UdfpsControllerOverlay this$0;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.UdfpsControllerOverlay$show$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnHoverListener {
        public /* synthetic */ UdfpsControllerOverlay this$0;

        @Override // android.view.View.OnHoverListener
        public final boolean onHover(View view, MotionEvent motionEvent) {
            UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda6 udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda6 = this.this$0.onTouch;
            view.getClass();
            motionEvent.getClass();
            return ((Boolean) udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda6.invoke(view, motionEvent)).booleanValue();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.UdfpsControllerOverlay$show$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements View.OnTouchListener {
        public /* synthetic */ UdfpsControllerOverlay this$0;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda6 udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda6 = this.this$0.onTouch;
            view.getClass();
            motionEvent.getClass();
            return ((Boolean) udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda6.invoke(view, motionEvent)).booleanValue();
        }
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        if (this.this$0.accessibilityManager.isTouchExplorationEnabled()) {
            UdfpsTouchOverlay udfpsTouchOverlay = this.$this_apply;
            UdfpsControllerOverlay udfpsControllerOverlay = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = udfpsControllerOverlay;
            VarHandle.storeStoreFence();
            udfpsTouchOverlay.setOnHoverListener(anonymousClass1);
            this.$this_apply.setOnTouchListener(null);
            this.this$0.getClass();
            return;
        }
        this.$this_apply.setOnHoverListener(null);
        UdfpsTouchOverlay udfpsTouchOverlay2 = this.$this_apply;
        UdfpsControllerOverlay udfpsControllerOverlay2 = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = udfpsControllerOverlay2;
        VarHandle.storeStoreFence();
        udfpsTouchOverlay2.setOnTouchListener(anonymousClass2);
        this.this$0.getClass();
    }
}
