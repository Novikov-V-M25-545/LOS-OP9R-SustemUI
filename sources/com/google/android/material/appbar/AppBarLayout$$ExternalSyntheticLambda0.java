package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppBarLayout$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ AppBarLayout f$0;
    public /* synthetic */ ColorStateList f$1;
    public /* synthetic */ MaterialShapeDrawable f$2;
    public /* synthetic */ Integer f$3;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Integer num;
        AppBarLayout appBarLayout = this.f$0;
        ColorStateList colorStateList = this.f$1;
        MaterialShapeDrawable materialShapeDrawable = this.f$2;
        Integer num2 = this.f$3;
        int i = AppBarLayout.$r8$clinit;
        int iLayer = MaterialColors.layer(appBarLayout.backgroundOriginalColor, ((Float) valueAnimator.getAnimatedValue()).floatValue(), colorStateList.getDefaultColor());
        materialShapeDrawable.setFillColor(ColorStateList.valueOf(iLayer));
        if (appBarLayout.statusBarForeground != null && (num = appBarLayout.statusBarForegroundOriginalColor) != null && num.equals(num2)) {
            appBarLayout.statusBarForeground.setTint(iLayer);
        }
        if (!appBarLayout.liftOnScrollListeners.isEmpty()) {
            Iterator it = appBarLayout.liftOnScrollListeners.iterator();
            while (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                if (materialShapeDrawable.drawableState.fillColor != null) {
                    throw null;
                }
            }
        }
        if (appBarLayout.liftProgressListeners.isEmpty()) {
            return;
        }
        Iterator it2 = appBarLayout.liftProgressListeners.iterator();
        if (it2.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it2);
        }
    }
}
