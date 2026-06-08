package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppBarLayout$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ AppBarLayout f$0;
    public /* synthetic */ MaterialShapeDrawable f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        AppBarLayout appBarLayout = this.f$0;
        MaterialShapeDrawable materialShapeDrawable = this.f$1;
        int i = AppBarLayout.$r8$clinit;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        materialShapeDrawable.setElevation(fFloatValue);
        Drawable drawable = appBarLayout.statusBarForeground;
        if (drawable instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) drawable).setElevation(fFloatValue);
        }
        Iterator it = appBarLayout.liftOnScrollListeners.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        Iterator it2 = appBarLayout.liftProgressListeners.iterator();
        if (it2.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it2);
        }
    }
}
