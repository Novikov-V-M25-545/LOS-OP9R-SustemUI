package com.android.systemui.screenshot.ui.binder;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.screenshot.ui.TransitioningIconDrawable;
import com.android.systemui.screenshot.ui.TransitioningIconDrawable$transitionAnimator$lambda$1$$inlined$doOnEnd$1;
import com.android.systemui.screenshot.ui.viewmodel.ActionButtonAppearance;
import com.android.systemui.screenshot.ui.viewmodel.ActionButtonViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActionButtonViewBinder {

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ui.binder.ActionButtonViewBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ ActionButtonViewModel $viewModel;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$viewModel.onClicked.invoke();
        }
    }

    public static void bind(View view, ActionButtonViewModel actionButtonViewModel) {
        ImageView imageView = (ImageView) view.requireViewById(R.id.overlay_action_chip_icon);
        TextView textView = (TextView) view.requireViewById(R.id.overlay_action_chip_text);
        if (imageView.getDrawable() == null) {
            TransitioningIconDrawable transitioningIconDrawable = new TransitioningIconDrawable();
            transitioningIconDrawable.alpha = 255;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.getClass();
            TransitioningIconDrawable$transitionAnimator$lambda$1$$inlined$doOnEnd$1 transitioningIconDrawable$transitionAnimator$lambda$1$$inlined$doOnEnd$1 = new TransitioningIconDrawable$transitionAnimator$lambda$1$$inlined$doOnEnd$1();
            transitioningIconDrawable$transitionAnimator$lambda$1$$inlined$doOnEnd$1.this$0 = transitioningIconDrawable;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addListener(transitioningIconDrawable$transitionAnimator$lambda$1$$inlined$doOnEnd$1);
            transitioningIconDrawable.transitionAnimator = valueAnimatorOfFloat;
            imageView.setImageDrawable(transitioningIconDrawable);
        }
        Drawable drawable = imageView.getDrawable();
        TransitioningIconDrawable transitioningIconDrawable2 = drawable instanceof TransitioningIconDrawable ? (TransitioningIconDrawable) drawable : null;
        if (transitioningIconDrawable2 != null) {
            Drawable drawable2 = actionButtonViewModel.appearance.icon;
            if (!Objects.equals(transitioningIconDrawable2.drawable, drawable2) || transitioningIconDrawable2.transitionAnimator.isRunning()) {
                if (drawable2 != null) {
                    drawable2.setColorFilter(transitioningIconDrawable2.colorFilter);
                }
                if (drawable2 != null) {
                    drawable2.setTintList(transitioningIconDrawable2.tint);
                }
                if (transitioningIconDrawable2.drawable == null) {
                    transitioningIconDrawable2.drawable = drawable2;
                    transitioningIconDrawable2.invalidateSelf();
                } else if (transitioningIconDrawable2.enteringDrawable != null) {
                    transitioningIconDrawable2.enteringDrawable = drawable2;
                } else {
                    transitioningIconDrawable2.enteringDrawable = drawable2;
                    transitioningIconDrawable2.transitionAnimator.setCurrentFraction(0.0f);
                    transitioningIconDrawable2.transitionAnimator.start();
                    transitioningIconDrawable2.invalidateSelf();
                }
            }
        }
        ActionButtonAppearance actionButtonAppearance = actionButtonViewModel.appearance;
        imageView.setImageDrawable(actionButtonAppearance.icon);
        if (!actionButtonAppearance.tint) {
            imageView.setImageTintList(null);
        }
        textView.setText(actionButtonAppearance.label);
        CharSequence charSequence = actionButtonAppearance.label;
        boolean z = charSequence != null && charSequence.length() > 0;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView.getLayoutParams();
        if (z) {
            layoutParams.setMarginStart(imageView.getResources().getDimensionPixelSize(R.dimen.overlay_action_chip_padding_start));
            layoutParams.setMarginEnd(imageView.getResources().getDimensionPixelSize(R.dimen.overlay_action_chip_spacing));
            layoutParams2.setMarginStart(0);
            layoutParams2.setMarginEnd(textView.getResources().getDimensionPixelSize(R.dimen.overlay_action_chip_padding_end));
        } else {
            int dimensionPixelSize = imageView.getResources().getDimensionPixelSize(R.dimen.overlay_action_chip_icon_only_padding_horizontal);
            layoutParams.setMarginStart(dimensionPixelSize);
            layoutParams.setMarginEnd(dimensionPixelSize);
        }
        imageView.setLayoutParams(layoutParams);
        textView.setLayoutParams(layoutParams2);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$viewModel = actionButtonViewModel;
        VarHandle.storeStoreFence();
        view.setOnClickListener(anonymousClass2);
        view.setTag(Integer.valueOf(actionButtonViewModel.id));
        view.setContentDescription(actionButtonAppearance.description);
        view.setVisibility(0);
        view.setAlpha(1.0f);
    }
}
