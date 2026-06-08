package com.android.systemui.media.controls.ui.animation;

import android.animation.ArgbEvaluator;
import android.content.Context;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.surfaceeffects.loadingeffect.LoadingEffect;
import com.android.systemui.surfaceeffects.ripple.MultiRippleController;
import com.android.systemui.surfaceeffects.turbulencenoise.TurbulenceNoiseController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ColorSchemeTransition {
    public final Lazy backgroundColor$delegate;
    public final int backgroundDefault;
    public final int buttonStrokeWidth;
    public final Context context;
    public LoadingEffect loadingEffect;
    public final MediaViewHolder mediaViewHolder;
    public final MultiRippleController multiRippleController;
    public final Lazy onPrimaryColor$delegate;
    public final int onPrimaryDefault;
    public final Lazy outlineColor$delegate;
    public final int outlineDefault;
    public final Lazy primaryColor$delegate;
    public final int primaryDefault;
    public final TurbulenceNoiseController turbulenceNoiseController;

    /* JADX INFO: renamed from: com.android.systemui.media.controls.ui.animation.ColorSchemeTransition$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(3, AnimatingColorTransition.class, "<init>", "<init>(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            int iIntValue = ((Number) obj).intValue();
            Function1 function1 = (Function1) obj3;
            AnimatingColorTransition animatingColorTransition = new AnimatingColorTransition();
            animatingColorTransition.defaultColor = iIntValue;
            animatingColorTransition.extractColor = (Function1) obj2;
            animatingColorTransition.applyColor = function1;
            animatingColorTransition.argbEvaluator = new ArgbEvaluator();
            animatingColorTransition.valueAnimator = animatingColorTransition.buildAnimator();
            animatingColorTransition.sourceColor = iIntValue;
            animatingColorTransition.currentColor = iIntValue;
            animatingColorTransition.targetColor = iIntValue;
            function1.invoke(Integer.valueOf(iIntValue));
            VarHandle.storeStoreFence();
            return animatingColorTransition;
        }
    }

    public ColorSchemeTransition(Context context, MediaViewHolder mediaViewHolder, MultiRippleController multiRippleController, TurbulenceNoiseController turbulenceNoiseController) {
        AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
        this.context = context;
        this.mediaViewHolder = mediaViewHolder;
        this.multiRippleController = multiRippleController;
        this.turbulenceNoiseController = turbulenceNoiseController;
        this.buttonStrokeWidth = context.getResources().getDimensionPixelSize(R.dimen.qs_media_button_stroke_width);
        this.backgroundDefault = context.getColor(android.R.color.system_on_surface_light);
        this.primaryDefault = context.getColor(android.R.color.system_primary_dark);
        this.onPrimaryDefault = context.getColor(android.R.color.system_on_primary_dark);
        this.outlineDefault = context.getColor(android.R.color.system_outline_dark);
        ColorSchemeTransition$$ExternalSyntheticLambda0 colorSchemeTransition$$ExternalSyntheticLambda0 = new ColorSchemeTransition$$ExternalSyntheticLambda0(0);
        colorSchemeTransition$$ExternalSyntheticLambda0.f$0 = anonymousClass1;
        colorSchemeTransition$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.backgroundColor$delegate = LazyKt__LazyJVMKt.lazy(colorSchemeTransition$$ExternalSyntheticLambda0);
        ColorSchemeTransition$$ExternalSyntheticLambda0 colorSchemeTransition$$ExternalSyntheticLambda02 = new ColorSchemeTransition$$ExternalSyntheticLambda0(1);
        colorSchemeTransition$$ExternalSyntheticLambda02.f$0 = anonymousClass1;
        colorSchemeTransition$$ExternalSyntheticLambda02.f$1 = this;
        VarHandle.storeStoreFence();
        this.primaryColor$delegate = LazyKt__LazyJVMKt.lazy(colorSchemeTransition$$ExternalSyntheticLambda02);
        ColorSchemeTransition$$ExternalSyntheticLambda0 colorSchemeTransition$$ExternalSyntheticLambda03 = new ColorSchemeTransition$$ExternalSyntheticLambda0(2);
        colorSchemeTransition$$ExternalSyntheticLambda03.f$0 = anonymousClass1;
        colorSchemeTransition$$ExternalSyntheticLambda03.f$1 = this;
        VarHandle.storeStoreFence();
        this.onPrimaryColor$delegate = LazyKt__LazyJVMKt.lazy(colorSchemeTransition$$ExternalSyntheticLambda03);
        ColorSchemeTransition$$ExternalSyntheticLambda0 colorSchemeTransition$$ExternalSyntheticLambda04 = new ColorSchemeTransition$$ExternalSyntheticLambda0(3);
        colorSchemeTransition$$ExternalSyntheticLambda04.f$0 = anonymousClass1;
        colorSchemeTransition$$ExternalSyntheticLambda04.f$1 = this;
        VarHandle.storeStoreFence();
        this.outlineColor$delegate = LazyKt__LazyJVMKt.lazy(colorSchemeTransition$$ExternalSyntheticLambda04);
    }

    public final AnimatingColorTransition getPrimaryColor() {
        return (AnimatingColorTransition) this.primaryColor$delegate.getValue();
    }
}
