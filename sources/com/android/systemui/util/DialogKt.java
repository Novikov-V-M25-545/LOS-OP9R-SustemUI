package com.android.systemui.util;

import android.R;
import android.app.Dialog;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.window.BackEvent;
import android.window.OnBackInvokedDispatcher;
import com.android.app.animation.Interpolators;
import com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda4;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.animation.back.BackAnimationSpecKt$createFloatingSurfaceAnimationSpec$1;
import com.android.systemui.animation.back.FlingOnBackAnimationCallback;
import com.android.systemui.animation.back.OnBackAnimationCallbackExtensionKt$$ExternalSyntheticLambda0;
import com.android.systemui.animation.back.OnBackAnimationCallbackExtensionKt$registerOnBackInvokedCallbackOnViewAttached$1;
import com.android.systemui.animation.view.LaunchableFrameLayout;
import com.android.systemui.util.DialogKt$$ExternalSyntheticLambda0;
import com.android.systemui.util.DialogKt$$ExternalSyntheticLambda1;
import java.lang.invoke.VarHandle;
import kotlin.Triple;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DialogKt {

    /* JADX INFO: renamed from: com.android.systemui.util.DialogKt$maybeForceFullscreen$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ Dialog $this_maybeForceFullscreen;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$this_maybeForceFullscreen.dismiss();
        }
    }

    public static final Triple maybeForceFullscreen(Dialog dialog) {
        dialog.create();
        Window window = dialog.getWindow();
        window.getClass();
        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
        if (window.getAttributes().width == -1 && window.getAttributes().height == -1) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(dialog.getContext());
        viewGroup.addView(frameLayout, 0, new FrameLayout.LayoutParams(-1, -1));
        LaunchableFrameLayout launchableFrameLayout = new LaunchableFrameLayout(dialog.getContext());
        LaunchableFrameLayout launchableFrameLayout2 = new LaunchableFrameLayout(dialog.getContext());
        launchableFrameLayout.setBackground(viewGroup.getBackground());
        window.setBackgroundDrawableResource(R.color.transparent);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$this_maybeForceFullscreen = dialog;
        VarHandle.storeStoreFence();
        frameLayout.setOnClickListener(anonymousClass1);
        launchableFrameLayout.setClickable(true);
        launchableFrameLayout2.setClickable(true);
        frameLayout.setImportantForAccessibility(2);
        launchableFrameLayout.setImportantForAccessibility(2);
        launchableFrameLayout2.setImportantForAccessibility(2);
        frameLayout.addView(launchableFrameLayout2, new ViewGroup.MarginLayoutParams(window.getAttributes().width, window.getAttributes().width));
        frameLayout.addView(launchableFrameLayout, new FrameLayout.LayoutParams(window.getAttributes().width, window.getAttributes().height, window.getAttributes().gravity));
        int childCount = viewGroup.getChildCount();
        for (int i = 1; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(1);
            viewGroup.removeViewAt(1);
            launchableFrameLayout.addView(childAt);
        }
        window.setLayout(-1, -1);
        DialogKt$maybeForceFullscreen$decorViewLayoutListener$1 dialogKt$maybeForceFullscreen$decorViewLayoutListener$1 = new DialogKt$maybeForceFullscreen$decorViewLayoutListener$1();
        dialogKt$maybeForceFullscreen$decorViewLayoutListener$1.$window = window;
        dialogKt$maybeForceFullscreen$decorViewLayoutListener$1.$dialogContentWithBackground = launchableFrameLayout;
        VarHandle.storeStoreFence();
        viewGroup.addOnLayoutChangeListener(dialogKt$maybeForceFullscreen$decorViewLayoutListener$1);
        return new Triple(launchableFrameLayout, launchableFrameLayout2, dialogKt$maybeForceFullscreen$decorViewLayoutListener$1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.window.OnBackInvokedCallback, com.android.systemui.animation.back.OnBackAnimationCallbackExtensionKt$onBackAnimationCallbackFrom$4] */
    public static final void registerAnimationOnBackInvoked(Dialog dialog, View view, final BackAnimationSpec backAnimationSpec) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = dialog.getOnBackInvokedDispatcher();
        final DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        final DialogKt$$ExternalSyntheticLambda0 dialogKt$$ExternalSyntheticLambda0 = new DialogKt$$ExternalSyntheticLambda0();
        dialogKt$$ExternalSyntheticLambda0.f$0 = view;
        VarHandle.storeStoreFence();
        final DialogKt$$ExternalSyntheticLambda1 dialogKt$$ExternalSyntheticLambda1 = new DialogKt$$ExternalSyntheticLambda1(0);
        dialogKt$$ExternalSyntheticLambda1.f$0 = dialog;
        VarHandle.storeStoreFence();
        final OnBackAnimationCallbackExtensionKt$$ExternalSyntheticLambda0 onBackAnimationCallbackExtensionKt$$ExternalSyntheticLambda0 = new OnBackAnimationCallbackExtensionKt$$ExternalSyntheticLambda0();
        final AnimatedDialog$$ExternalSyntheticLambda4 animatedDialog$$ExternalSyntheticLambda4 = new AnimatedDialog$$ExternalSyntheticLambda4();
        final Interpolator interpolator = Interpolators.LINEAR;
        ?? r2 = new FlingOnBackAnimationCallback(displayMetrics, backAnimationSpec, dialogKt$$ExternalSyntheticLambda0, dialogKt$$ExternalSyntheticLambda1, animatedDialog$$ExternalSyntheticLambda4, interpolator) { // from class: com.android.systemui.animation.back.OnBackAnimationCallbackExtensionKt$onBackAnimationCallbackFrom$4
            public final /* synthetic */ BackAnimationSpec $backAnimationSpec;
            public final /* synthetic */ DisplayMetrics $displayMetrics;
            public final /* synthetic */ AnimatedDialog$$ExternalSyntheticLambda4 $onBackCancelled;
            public final /* synthetic */ DialogKt$$ExternalSyntheticLambda1 $onBackInvoked;
            public final /* synthetic */ DialogKt$$ExternalSyntheticLambda0 $onBackProgressed;
            public float initialY;
            public final BackTransformation lastTransformation;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interpolator);
                interpolator.getClass();
                BackTransformation backTransformation = new BackTransformation();
                backTransformation.translateX = Float.NaN;
                backTransformation.translateY = Float.NaN;
                backTransformation.scale = Float.NaN;
                backTransformation.scalePivotPosition = null;
                this.lastTransformation = backTransformation;
            }

            @Override // com.android.systemui.animation.back.FlingOnBackAnimationCallback
            public final void onBackInvokedCompat() {
                this.$onBackInvoked.invoke();
            }

            @Override // com.android.systemui.animation.back.FlingOnBackAnimationCallback
            public final void onBackProgressedCompat(BackEvent backEvent) {
                this.$backAnimationSpec.getBackTransformation(backEvent, (backEvent.getTouchY() - this.initialY) / this.$displayMetrics.heightPixels, this.lastTransformation);
                this.$onBackProgressed.invoke(this.lastTransformation);
            }

            @Override // com.android.systemui.animation.back.FlingOnBackAnimationCallback
            public final void onBackStartedCompat(BackEvent backEvent) {
                this.initialY = backEvent.getTouchY();
            }

            @Override // com.android.systemui.animation.back.FlingOnBackAnimationCallback
            public final void onBackCancelledCompat() {
            }
        };
        OnBackAnimationCallbackExtensionKt$registerOnBackInvokedCallbackOnViewAttached$1 onBackAnimationCallbackExtensionKt$registerOnBackInvokedCallbackOnViewAttached$1 = new OnBackAnimationCallbackExtensionKt$registerOnBackInvokedCallbackOnViewAttached$1();
        onBackAnimationCallbackExtensionKt$registerOnBackInvokedCallbackOnViewAttached$1.$onBackInvokedDispatcher = onBackInvokedDispatcher;
        onBackAnimationCallbackExtensionKt$registerOnBackInvokedCallbackOnViewAttached$1.$onBackAnimationCallback = r2;
        onBackAnimationCallbackExtensionKt$registerOnBackInvokedCallbackOnViewAttached$1.$this_registerOnBackInvokedCallbackOnViewAttached = view;
        VarHandle.storeStoreFence();
        view.addOnAttachStateChangeListener(onBackAnimationCallbackExtensionKt$registerOnBackInvokedCallbackOnViewAttached$1);
        if (view.isAttachedToWindow()) {
            onBackInvokedDispatcher.registerOnBackInvokedCallback(0, r2);
        }
    }

    public static void registerAnimationOnBackInvoked$default(Dialog dialog, View view) {
        DialogKt$$ExternalSyntheticLambda1 dialogKt$$ExternalSyntheticLambda1 = new DialogKt$$ExternalSyntheticLambda1(1);
        dialogKt$$ExternalSyntheticLambda1.f$0 = view;
        VarHandle.storeStoreFence();
        Interpolator interpolator = Interpolators.BACK_GESTURE;
        Interpolator interpolator2 = Interpolators.LINEAR;
        BackAnimationSpecKt$createFloatingSurfaceAnimationSpec$1 backAnimationSpecKt$createFloatingSurfaceAnimationSpec$1 = new BackAnimationSpecKt$createFloatingSurfaceAnimationSpec$1();
        backAnimationSpecKt$createFloatingSurfaceAnimationSpec$1.$displayMetricsProvider = dialogKt$$ExternalSyntheticLambda1;
        backAnimationSpecKt$createFloatingSurfaceAnimationSpec$1.$translateXEasing = interpolator;
        backAnimationSpecKt$createFloatingSurfaceAnimationSpec$1.$translateYEasing = interpolator2;
        backAnimationSpecKt$createFloatingSurfaceAnimationSpec$1.$scaleEasing = interpolator;
        VarHandle.storeStoreFence();
        registerAnimationOnBackInvoked(dialog, view, backAnimationSpecKt$createFloatingSurfaceAnimationSpec$1);
    }
}
