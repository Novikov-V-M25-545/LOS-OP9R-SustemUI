package androidx.recyclerview.widget;

import android.animation.ValueAnimator;
import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ItemTouchHelper$RecoverAnimation$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ItemTouchHelper.AnonymousClass3 this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.mFraction = valueAnimator.getAnimatedFraction();
    }
}
