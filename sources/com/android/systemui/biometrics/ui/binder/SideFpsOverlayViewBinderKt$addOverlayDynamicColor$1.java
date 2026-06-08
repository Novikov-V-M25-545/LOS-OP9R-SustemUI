package com.android.systemui.biometrics.ui.binder;

import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieOnCompositionLoadedListener;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import com.android.systemui.biometrics.shared.model.LottieCallback;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SideFpsOverlayViewBinderKt$addOverlayDynamicColor$1 implements LottieOnCompositionLoadedListener {
    public /* synthetic */ List $colorCallbacks;
    public /* synthetic */ LottieAnimationView $this_addOverlayDynamicColor;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinderKt$addOverlayDynamicColor$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements SimpleLottieValueCallback {
        public /* synthetic */ LottieCallback $callback;

        @Override // com.airbnb.lottie.value.SimpleLottieValueCallback
        public final Object getValue() {
            return new PorterDuffColorFilter(this.$callback.color, PorterDuff.Mode.SRC_ATOP);
        }
    }

    @Override // com.airbnb.lottie.LottieOnCompositionLoadedListener
    public final void onCompositionLoaded(LottieComposition lottieComposition) {
        LottieAnimationView lottieAnimationView = this.$this_addOverlayDynamicColor;
        for (LottieCallback lottieCallback : this.$colorCallbacks) {
            KeyPath keyPath = lottieCallback.keypath;
            ColorFilter colorFilter = LottieProperty.COLOR_FILTER;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$callback = lottieCallback;
            VarHandle.storeStoreFence();
            lottieAnimationView.addValueCallback(keyPath, colorFilter, anonymousClass1);
        }
        lottieAnimationView.resumeAnimation();
    }
}
