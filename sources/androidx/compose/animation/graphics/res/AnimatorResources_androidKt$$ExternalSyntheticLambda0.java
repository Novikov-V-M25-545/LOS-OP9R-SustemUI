package androidx.compose.animation.graphics.res;

import android.animation.TimeInterpolator;
import androidx.compose.animation.core.Easing;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AnimatorResources_androidKt$$ExternalSyntheticLambda0 implements Easing {
    public /* synthetic */ TimeInterpolator f$0;

    @Override // androidx.compose.animation.core.Easing
    public final float transform(float f) {
        return this.f$0.getInterpolation(f);
    }
}
