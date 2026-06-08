package com.android.wm.shell.windowdecor;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import androidx.core.view.ViewGroupKt;
import androidx.core.view.ViewGroupKt$iterator$1;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HandleMenuAnimator {
    public List animators;
    public ViewGroup appInfoPill;
    public float appInfoPillHeight;
    public ArgbEvaluator argbEvaluator;
    public float captionHeight;
    public float handleHeight;
    public View handleMenu;
    public float handleMenuWidth;
    public float handleWidth;
    public int headerAppIconHeight;
    public int marginMenuLeftRightPadding;
    public int marginMenuTop;
    public int menuAppIconHeight;
    public int menuItemElevation;
    public int menuWidth;
    public ViewGroup moreActionsPill;
    public ViewGroup openInAppOrBrowserPill;
    public AnimatorSet runningAnimation;
    public float windowDecorHeight;
    public ViewGroup windowingPill;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.HandleMenuAnimator$setupHandleAnimator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ float $handleHeightDelta;
        public /* synthetic */ View $handleView;
        public /* synthetic */ float $handleWidthDelta;
        public /* synthetic */ float $swapScale;
        public /* synthetic */ HandleMenuAnimator this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            boolean z = fFloatValue <= 0.19f;
            this.$handleView.setVisibility(z ? 0 : 8);
            this.this$0.handleMenu.setVisibility(z ? 8 : 0);
            if (z) {
                float f = fFloatValue / 0.19f;
                float f2 = this.$handleHeightDelta * f;
                float f3 = this.$handleWidthDelta * f;
                HandleMenuAnimator handleMenuAnimator = this.this$0;
                float f4 = handleMenuAnimator.handleHeight;
                float f5 = (f2 + f4) / f4;
                float f6 = handleMenuAnimator.handleWidth;
                float f7 = 2;
                this.$handleView.setPivotY(handleMenuAnimator.windowDecorHeight / f7);
                this.$handleView.setPivotX(this.this$0.handleWidth / f7);
                this.$handleView.setScaleX((f3 + f6) / f6);
                this.$handleView.setScaleY(f5);
                this.$handleView.setTranslationY((f2 / f7) * f);
                return;
            }
            float f8 = (fFloatValue - 0.19f) / 0.81f;
            HandleMenuAnimator handleMenuAnimator2 = this.this$0;
            float f9 = 2;
            float f10 = (((this.$handleHeightDelta * fFloatValue) + handleMenuAnimator2.handleHeight) / f9) + (handleMenuAnimator2.captionHeight / f9);
            float f11 = this.$swapScale;
            float f12 = 1;
            float fM = AndroidFlingSpline$$ExternalSyntheticOutline0.m(f12, f11, f8, f11);
            handleMenuAnimator2.handleMenu.setTranslationY((f12 - f8) * (f10 - (((handleMenuAnimator2.appInfoPillHeight * fM) / f9) + handleMenuAnimator2.marginMenuTop)));
            this.this$0.handleMenu.setPivotY(0.0f);
            this.this$0.handleMenu.setPivotX(r1.getWidth() / f9);
            this.this$0.handleMenu.setScaleX(fM);
            this.this$0.handleMenu.setScaleY(fM);
            Iterator it = ViewGroupKt.getChildren(this.this$0.appInfoPill).iterator();
            while (true) {
                ViewGroupKt$iterator$1 viewGroupKt$iterator$1 = (ViewGroupKt$iterator$1) it;
                if (!viewGroupKt$iterator$1.hasNext()) {
                    this.this$0.appInfoPill.setElevation(r1.menuItemElevation * fFloatValue);
                    HandleMenuAnimator.access$animateRestOfTheMenu(this.this$0, f8);
                    return;
                }
                ((View) viewGroupKt$iterator$1.next()).setAlpha(fFloatValue);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.HandleMenuAnimator$setupHeaderAnimator$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C08761 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ View $expandMenuButton;
        public /* synthetic */ int $finalMenuAppNameColor;
        public /* synthetic */ View $headerAppIcon;
        public /* synthetic */ TextView $headerAppName;
        public /* synthetic */ View $menuAppIcon;
        public /* synthetic */ TextView $menuAppName;
        public /* synthetic */ boolean $shouldLateFadeInAppName;
        public /* synthetic */ int $startingMenuAppNameColor;
        public /* synthetic */ float $startingScaleForMenu;
        public /* synthetic */ HandleMenuAnimator this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (fFloatValue < 0.1f) {
                float f = fFloatValue / 0.1f;
                float f2 = 1.0f - f;
                this.$headerAppIcon.setAlpha(f2);
                this.$headerAppName.setAlpha(f2);
                this.$expandMenuButton.setAlpha(f2);
                this.$menuAppIcon.setAlpha(f);
                if (!this.$shouldLateFadeInAppName) {
                    this.$menuAppName.setAlpha(f);
                }
            } else {
                this.$headerAppIcon.setAlpha(0.0f);
                this.$headerAppName.setAlpha(0.0f);
                this.$expandMenuButton.setAlpha(0.0f);
                this.$menuAppIcon.setAlpha(1.0f);
                if (!this.$shouldLateFadeInAppName) {
                    this.$menuAppName.setAlpha(1.0f);
                }
            }
            float f3 = 1;
            float f4 = this.$startingScaleForMenu;
            float fM = AndroidFlingSpline$$ExternalSyntheticOutline0.m(f3, f4, fFloatValue, f4);
            this.this$0.handleMenu.setPivotY(0.0f);
            this.this$0.handleMenu.setPivotX((f3 / this.$startingScaleForMenu) * r5.marginMenuLeftRightPadding);
            this.this$0.handleMenu.setScaleX(fM);
            this.this$0.handleMenu.setScaleY(fM);
            float f5 = f3 - fFloatValue;
            this.this$0.handleMenu.setTranslationY(((-r5.marginMenuTop) / 2) * f5);
            this.this$0.handleMenu.setTranslationX((f3 / this.$startingScaleForMenu) * (r5.marginMenuLeftRightPadding / 3.0f) * f5);
            this.this$0.appInfoPill.getBackground().setAlpha((int) (255.0f * fFloatValue));
            this.this$0.appInfoPill.setElevation(r1.menuItemElevation * fFloatValue);
            float f6 = 1.0f / fM;
            this.$menuAppName.setScaleX(f6);
            this.$menuAppName.setScaleY(f6);
            this.$menuAppName.setTranslationX((1.0f - fFloatValue) * this.this$0.marginMenuLeftRightPadding * 3.0f);
            this.$menuAppName.setTextColor(ColorStateList.valueOf(((Integer) this.this$0.argbEvaluator.evaluate(fFloatValue, Integer.valueOf(this.$startingMenuAppNameColor), Integer.valueOf(this.$finalMenuAppNameColor))).intValue()));
            if (this.$shouldLateFadeInAppName) {
                if (fFloatValue > 0.19999999f) {
                    this.$menuAppName.setAlpha((fFloatValue - 0.19999999f) / 0.8f);
                } else {
                    this.$menuAppName.setAlpha(0.0f);
                }
            }
            this.this$0.appInfoPill.findViewById(R.id.collapse_menu_button).setAlpha((fFloatValue - 0.1f) / 0.9f);
            HandleMenuAnimator.access$animateRestOfTheMenu(this.this$0, fFloatValue);
        }
    }

    public static final void access$animateRestOfTheMenu(HandleMenuAnimator handleMenuAnimator, float f) {
        float f2 = 3;
        float fMax = Math.max(0.0f, (f - (1.0f / f2)) * 2);
        float fMax2 = Math.max(0.0f, (f - (2.0f / f2)) * f2);
        handleMenuAnimator.windowingPill.setAlpha(fMax);
        float f3 = handleMenuAnimator.menuItemElevation * fMax;
        handleMenuAnimator.windowingPill.setElevation(f3);
        Iterator it = ViewGroupKt.getChildren(handleMenuAnimator.windowingPill).iterator();
        while (true) {
            ViewGroupKt$iterator$1 viewGroupKt$iterator$1 = (ViewGroupKt$iterator$1) it;
            if (!viewGroupKt$iterator$1.hasNext()) {
                break;
            } else {
                ((View) viewGroupKt$iterator$1.next()).setAlpha(fMax2);
            }
        }
        handleMenuAnimator.moreActionsPill.setAlpha(fMax);
        handleMenuAnimator.moreActionsPill.setElevation(f3);
        Iterator it2 = ViewGroupKt.getChildren(handleMenuAnimator.moreActionsPill).iterator();
        while (true) {
            ViewGroupKt$iterator$1 viewGroupKt$iterator$12 = (ViewGroupKt$iterator$1) it2;
            if (!viewGroupKt$iterator$12.hasNext()) {
                break;
            } else {
                ((View) viewGroupKt$iterator$12.next()).setAlpha(fMax2);
            }
        }
        handleMenuAnimator.openInAppOrBrowserPill.setAlpha(fMax);
        handleMenuAnimator.openInAppOrBrowserPill.setElevation(f3);
        Iterator it3 = ViewGroupKt.getChildren(handleMenuAnimator.openInAppOrBrowserPill).iterator();
        while (true) {
            ViewGroupKt$iterator$1 viewGroupKt$iterator$13 = (ViewGroupKt$iterator$1) it3;
            if (!viewGroupKt$iterator$13.hasNext()) {
                return;
            } else {
                ((View) viewGroupKt$iterator$13.next()).setAlpha(fMax2);
            }
        }
    }

    public final void animateAppInfoPillFadeOut() {
        Iterator it = ViewGroupKt.getChildren(this.appInfoPill).iterator();
        while (true) {
            ViewGroupKt$iterator$1 viewGroupKt$iterator$1 = (ViewGroupKt$iterator$1) it;
            if (!viewGroupKt$iterator$1.hasNext()) {
                return;
            }
            View view = (View) viewGroupKt$iterator$1.next();
            List list = this.animators;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f);
            objectAnimatorOfFloat.setStartDelay(25L);
            objectAnimatorOfFloat.setDuration(25L);
            list.add(objectAnimatorOfFloat);
        }
    }

    public final void animateAppInfoPillOpen() {
        List list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.appInfoPill, (Property<ViewGroup, Float>) View.TRANSLATION_Z, 1.0f);
        objectAnimatorOfFloat.setStartDelay(33L);
        objectAnimatorOfFloat.setDuration(83L);
        list.add(objectAnimatorOfFloat);
        Iterator it = ViewGroupKt.getChildren(this.appInfoPill).iterator();
        while (true) {
            ViewGroupKt$iterator$1 viewGroupKt$iterator$1 = (ViewGroupKt$iterator$1) it;
            if (!viewGroupKt$iterator$1.hasNext()) {
                return;
            }
            View view = (View) viewGroupKt$iterator$1.next();
            List list2 = this.animators;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f);
            objectAnimatorOfFloat2.setStartDelay(67L);
            objectAnimatorOfFloat2.setDuration(100L);
            list2.add(objectAnimatorOfFloat2);
        }
    }

    public final void animateMoreActionsPillOpen() {
        List list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.moreActionsPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.5f, 1.0f);
        objectAnimatorOfFloat.setStartDelay(50L);
        objectAnimatorOfFloat.setDuration(180L);
        list.add(objectAnimatorOfFloat);
        List list2 = this.animators;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.moreActionsPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.5f, 1.0f);
        objectAnimatorOfFloat2.setStartDelay(50L);
        objectAnimatorOfFloat2.setDuration(180L);
        list2.add(objectAnimatorOfFloat2);
        List list3 = this.animators;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.moreActionsPill, (Property<ViewGroup, Float>) View.ALPHA, 1.0f);
        objectAnimatorOfFloat3.setStartDelay(133L);
        objectAnimatorOfFloat3.setDuration(150L);
        list3.add(objectAnimatorOfFloat3);
        List list4 = this.animators;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.moreActionsPill, (Property<ViewGroup, Float>) View.TRANSLATION_Z, 1.0f);
        objectAnimatorOfFloat4.setStartDelay(33L);
        objectAnimatorOfFloat4.setDuration(83L);
        list4.add(objectAnimatorOfFloat4);
        Iterator it = ViewGroupKt.getChildren(this.moreActionsPill).iterator();
        while (true) {
            ViewGroupKt$iterator$1 viewGroupKt$iterator$1 = (ViewGroupKt$iterator$1) it;
            if (!viewGroupKt$iterator$1.hasNext()) {
                return;
            }
            View view = (View) viewGroupKt$iterator$1.next();
            List list5 = this.animators;
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f);
            objectAnimatorOfFloat5.setStartDelay(133L);
            objectAnimatorOfFloat5.setDuration(167L);
            objectAnimatorOfFloat5.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
            list5.add(objectAnimatorOfFloat5);
        }
    }

    public final void animateOpenInAppOrBrowserPill() {
        List list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.openInAppOrBrowserPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.5f, 1.0f);
        objectAnimatorOfFloat.setStartDelay(50L);
        objectAnimatorOfFloat.setDuration(180L);
        list.add(objectAnimatorOfFloat);
        List list2 = this.animators;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.openInAppOrBrowserPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.5f, 1.0f);
        objectAnimatorOfFloat2.setStartDelay(50L);
        objectAnimatorOfFloat2.setDuration(180L);
        list2.add(objectAnimatorOfFloat2);
        List list3 = this.animators;
        ViewGroup viewGroup = this.openInAppOrBrowserPill;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) property, 1.0f);
        objectAnimatorOfFloat3.setStartDelay(133L);
        objectAnimatorOfFloat3.setDuration(150L);
        list3.add(objectAnimatorOfFloat3);
        List list4 = this.animators;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.openInAppOrBrowserPill, (Property<ViewGroup, Float>) View.TRANSLATION_Z, 1.0f);
        objectAnimatorOfFloat4.setStartDelay(33L);
        objectAnimatorOfFloat4.setDuration(83L);
        list4.add(objectAnimatorOfFloat4);
        View viewRequireViewById = this.openInAppOrBrowserPill.requireViewById(R.id.open_in_app_or_browser_button);
        List list5 = this.animators;
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(viewRequireViewById, (Property<View, Float>) property, 1.0f);
        objectAnimatorOfFloat5.setStartDelay(133L);
        objectAnimatorOfFloat5.setDuration(167L);
        objectAnimatorOfFloat5.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        list5.add(objectAnimatorOfFloat5);
    }

    public final void animateWindowingPillOpen() {
        List list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.windowingPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.5f, 1.0f);
        objectAnimatorOfFloat.setStartDelay(50L);
        objectAnimatorOfFloat.setDuration(180L);
        list.add(objectAnimatorOfFloat);
        List list2 = this.animators;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.windowingPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.5f, 1.0f);
        objectAnimatorOfFloat2.setStartDelay(50L);
        objectAnimatorOfFloat2.setDuration(180L);
        list2.add(objectAnimatorOfFloat2);
        List list3 = this.animators;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.windowingPill, (Property<ViewGroup, Float>) View.ALPHA, 1.0f);
        objectAnimatorOfFloat3.setStartDelay(133L);
        objectAnimatorOfFloat3.setDuration(150L);
        list3.add(objectAnimatorOfFloat3);
        List list4 = this.animators;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.windowingPill, (Property<ViewGroup, Float>) View.TRANSLATION_Z, 1.0f);
        objectAnimatorOfFloat4.setStartDelay(33L);
        objectAnimatorOfFloat4.setDuration(83L);
        list4.add(objectAnimatorOfFloat4);
        Iterator it = ViewGroupKt.getChildren(this.windowingPill).iterator();
        while (true) {
            ViewGroupKt$iterator$1 viewGroupKt$iterator$1 = (ViewGroupKt$iterator$1) it;
            if (!viewGroupKt$iterator$1.hasNext()) {
                return;
            }
            View view = (View) viewGroupKt$iterator$1.next();
            List list5 = this.animators;
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f);
            objectAnimatorOfFloat5.setStartDelay(133L);
            objectAnimatorOfFloat5.setDuration(167L);
            objectAnimatorOfFloat5.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
            list5.add(objectAnimatorOfFloat5);
        }
    }

    public final void moreActionsPillClose() {
        List list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.moreActionsPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.5f);
        objectAnimatorOfFloat.setDuration(50L);
        list.add(objectAnimatorOfFloat);
        List list2 = this.animators;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.moreActionsPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.5f);
        objectAnimatorOfFloat2.setDuration(50L);
        list2.add(objectAnimatorOfFloat2);
        List list3 = this.animators;
        ViewGroup viewGroup = this.moreActionsPill;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) property, 0.0f);
        objectAnimatorOfFloat3.setDuration(50L);
        list3.add(objectAnimatorOfFloat3);
        List list4 = this.animators;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.moreActionsPill, (Property<ViewGroup, Float>) property, 0.0f);
        objectAnimatorOfFloat4.setDuration(50L);
        list4.add(objectAnimatorOfFloat4);
        float f = (-this.captionHeight) / 2;
        List list5 = this.animators;
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.moreActionsPill, (Property<ViewGroup, Float>) View.TRANSLATION_Y, f);
        objectAnimatorOfFloat5.setDuration(50L);
        list5.add(objectAnimatorOfFloat5);
    }

    public final void openInAppOrBrowserPillClose() {
        List list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.openInAppOrBrowserPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.5f);
        objectAnimatorOfFloat.setDuration(50L);
        list.add(objectAnimatorOfFloat);
        List list2 = this.animators;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.openInAppOrBrowserPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.5f);
        objectAnimatorOfFloat2.setDuration(50L);
        list2.add(objectAnimatorOfFloat2);
        List list3 = this.animators;
        ViewGroup viewGroup = this.openInAppOrBrowserPill;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) property, 0.0f);
        objectAnimatorOfFloat3.setDuration(50L);
        list3.add(objectAnimatorOfFloat3);
        List list4 = this.animators;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.openInAppOrBrowserPill, (Property<ViewGroup, Float>) property, 0.0f);
        objectAnimatorOfFloat4.setDuration(50L);
        list4.add(objectAnimatorOfFloat4);
        float f = (-this.captionHeight) / 2;
        List list5 = this.animators;
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.openInAppOrBrowserPill, (Property<ViewGroup, Float>) View.TRANSLATION_Y, f);
        objectAnimatorOfFloat5.setDuration(50L);
        list5.add(objectAnimatorOfFloat5);
    }

    public final void prepareMenuForAnimation() {
        int i = this.menuWidth;
        Iterator it = ViewGroupKt.getChildren(this.appInfoPill).iterator();
        while (true) {
            ViewGroupKt$iterator$1 viewGroupKt$iterator$1 = (ViewGroupKt$iterator$1) it;
            if (!viewGroupKt$iterator$1.hasNext()) {
                this.windowingPill.setAlpha(0.0f);
                this.moreActionsPill.setAlpha(0.0f);
                this.openInAppOrBrowserPill.setAlpha(0.0f);
                float f = i / 2.0f;
                this.handleMenu.setPivotX(f);
                this.handleMenu.setPivotY(0.0f);
                this.windowingPill.setPivotX(f);
                this.windowingPill.setPivotY(this.appInfoPill.getMeasuredHeight());
                this.moreActionsPill.setPivotX(f);
                this.moreActionsPill.setPivotY(this.appInfoPill.getMeasuredHeight());
                this.openInAppOrBrowserPill.setPivotX(f);
                this.openInAppOrBrowserPill.setPivotY(this.appInfoPill.getMeasuredHeight());
                return;
            }
            ((View) viewGroupKt$iterator$1.next()).setAlpha(0.0f);
        }
    }

    public final void runAnimations(Function0 function0) {
        AnimatorSet animatorSet = this.runningAnimation;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(this.animators);
        this.animators.clear();
        HandleMenuAnimator$runAnimations$lambda$56$$inlined$doOnEnd$1 handleMenuAnimator$runAnimations$lambda$56$$inlined$doOnEnd$1 = new HandleMenuAnimator$runAnimations$lambda$56$$inlined$doOnEnd$1();
        handleMenuAnimator$runAnimations$lambda$56$$inlined$doOnEnd$1.$after$inlined = function0;
        handleMenuAnimator$runAnimations$lambda$56$$inlined$doOnEnd$1.this$0 = this;
        VarHandle.storeStoreFence();
        animatorSet2.addListener(handleMenuAnimator$runAnimations$lambda$56$$inlined$doOnEnd$1);
        animatorSet2.start();
        this.runningAnimation = animatorSet2;
    }

    public final void setupHandleAnimator(View view, boolean z) {
        ValueAnimator valueAnimatorOfFloat = z ? ValueAnimator.ofFloat(0.0f, 1.0f) : ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(600L);
        valueAnimatorOfFloat.setInterpolator(com.android.app.animation.Interpolators.EMPHASIZED);
        float f = this.handleMenuWidth;
        float f2 = this.handleWidth;
        float f3 = (((int) (f - f2)) * 0.19f) + f2;
        float f4 = f3 / f;
        float f5 = f3 - f2;
        float f6 = (this.appInfoPillHeight * f4) - this.handleHeight;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$handleView = view;
        anonymousClass1.this$0 = this;
        anonymousClass1.$handleHeightDelta = f6;
        anonymousClass1.$handleWidthDelta = f5;
        anonymousClass1.$swapScale = f4;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        this.animators.add(valueAnimatorOfFloat);
    }

    public final void setupHeaderAnimator(View view, boolean z) {
        ValueAnimator valueAnimatorOfFloat = z ? ValueAnimator.ofFloat(0.0f, 1.0f) : ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(600L);
        valueAnimatorOfFloat.setInterpolator(com.android.app.animation.Interpolators.EMPHASIZED);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.open_menu_button);
        View viewFindViewById = linearLayout.findViewById(R.id.application_icon);
        TextView textView = (TextView) linearLayout.findViewById(R.id.application_name);
        View viewFindViewById2 = linearLayout.findViewById(R.id.expand_menu_button);
        View viewFindViewById3 = this.appInfoPill.findViewById(R.id.application_icon);
        TextView textView2 = (TextView) this.appInfoPill.findViewById(R.id.application_name);
        int defaultColor = textView.getTextColors().getDefaultColor();
        int defaultColor2 = textView2.getTextColors().getDefaultColor();
        boolean z2 = textView.getVisibility() == 8 || textView.getText() == null || textView.getText().length() == 0;
        C08761 c08761 = new C08761();
        c08761.$headerAppIcon = viewFindViewById;
        c08761.$headerAppName = textView;
        c08761.$expandMenuButton = viewFindViewById2;
        c08761.$menuAppIcon = viewFindViewById3;
        c08761.$shouldLateFadeInAppName = z2;
        c08761.$menuAppName = textView2;
        c08761.$startingScaleForMenu = this.headerAppIconHeight / this.menuAppIconHeight;
        c08761.this$0 = this;
        c08761.$startingMenuAppNameColor = defaultColor;
        c08761.$finalMenuAppNameColor = defaultColor2;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(c08761);
        this.animators.add(valueAnimatorOfFloat);
    }

    public final void windowingPillClose() {
        List list = this.animators;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.windowingPill, (Property<ViewGroup, Float>) View.SCALE_X, 0.5f);
        objectAnimatorOfFloat.setDuration(50L);
        list.add(objectAnimatorOfFloat);
        List list2 = this.animators;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.windowingPill, (Property<ViewGroup, Float>) View.SCALE_Y, 0.5f);
        objectAnimatorOfFloat2.setDuration(50L);
        list2.add(objectAnimatorOfFloat2);
        List list3 = this.animators;
        ViewGroup viewGroup = this.windowingPill;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup, (Property<ViewGroup, Float>) property, 0.0f);
        objectAnimatorOfFloat3.setDuration(50L);
        list3.add(objectAnimatorOfFloat3);
        List list4 = this.animators;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.windowingPill, (Property<ViewGroup, Float>) property, 0.0f);
        objectAnimatorOfFloat4.setDuration(50L);
        list4.add(objectAnimatorOfFloat4);
    }
}
