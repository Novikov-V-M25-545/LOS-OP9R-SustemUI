package com.android.systemui.controls;

import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.TextView;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TooltipManager {
    public ViewGroup layout;
    public TooltipManager$$ExternalSyntheticLambda0 preferenceStorer;
    public int shown;
    public TextView textView;

    /* JADX INFO: renamed from: com.android.systemui.controls.TooltipManager$hide$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $animate;
        public /* synthetic */ TooltipManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$animate) {
                this.this$0.layout.animate().alpha(0.0f).withLayer().setStartDelay(0L).setDuration(100L).setInterpolator(new AccelerateInterpolator()).start();
            } else {
                this.this$0.layout.animate().cancel();
                this.this$0.layout.setAlpha(0.0f);
            }
        }
    }

    public final void hide(boolean z) {
        if (this.layout.getAlpha() == 0.0f) {
            return;
        }
        ViewGroup viewGroup = this.layout;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$animate = z;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.post(anonymousClass1);
    }
}
