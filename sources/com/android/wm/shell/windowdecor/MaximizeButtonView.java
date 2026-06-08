package com.android.wm.shell.windowdecor;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.window.DesktopModeFlags;
import androidx.core.app.ActivityCompat;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MaximizeButtonView extends FrameLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public boolean hoverDisabled;
    public final AnimatorSet hoverProgressAnimatorSet;
    public final ImageButton maximizeWindow;
    public Function0 onHoverAnimationFinishedListener;
    public final Lazy progressBar$delegate;
    public final ViewStub stubProgressBarContainer;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.MaximizeButtonView$onProgressBarInflated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ViewStub.OnInflateListener {
        public /* synthetic */ Function2 $onInflated;

        @Override // android.view.ViewStub.OnInflateListener
        public final void onInflate(ViewStub viewStub, View view) {
            FrameLayout frameLayout = (FrameLayout) view;
            this.$onInflated.invoke(frameLayout, (ProgressBar) frameLayout.requireViewById(R.id.progress_bar));
        }
    }

    public MaximizeButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.hoverProgressAnimatorSet = new AnimatorSet();
        MaximizeButtonView$$ExternalSyntheticLambda0 maximizeButtonView$$ExternalSyntheticLambda0 = new MaximizeButtonView$$ExternalSyntheticLambda0();
        maximizeButtonView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.progressBar$delegate = LazyKt__LazyJVMKt.lazy(maximizeButtonView$$ExternalSyntheticLambda0);
        LayoutInflater.from(context).inflate(R.layout.maximize_menu_button, (ViewGroup) this, true);
        this.stubProgressBarContainer = (ViewStub) requireViewById(R.id.stub_progress_bar_container);
        this.maximizeWindow = (ImageButton) requireViewById(R.id.maximize_window);
    }

    public final void cancelHoverAnimation() {
        ArrayList<Animator> childAnimations = this.hoverProgressAnimatorSet.getChildAnimations();
        int size = childAnimations.size();
        int i = 0;
        while (i < size) {
            Animator animator = childAnimations.get(i);
            i++;
            animator.removeAllListeners();
        }
        this.hoverProgressAnimatorSet.cancel();
        getProgressBar().setVisibility(4);
    }

    public final ProgressBar getProgressBar() {
        return (ProgressBar) this.progressBar$delegate.getValue();
    }

    public final void onProgressBarInflated(Function2 function2) {
        ViewStub viewStub = this.stubProgressBarContainer;
        if (viewStub == null) {
            viewStub = null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onInflated = function2;
        VarHandle.storeStoreFence();
        viewStub.setOnInflateListener(anonymousClass1);
    }

    public final void setAnimationTints(boolean z, ColorStateList colorStateList, Integer num, Drawable drawable) {
        if (!DesktopModeFlags.ENABLE_THEMED_APP_HEADERS.isTrue()) {
            ColorStateList colorStateListValueOf = z ? ColorStateList.valueOf(getResources().getColor(R.color.desktop_mode_maximize_menu_progress_dark)) : ColorStateList.valueOf(getResources().getColor(R.color.desktop_mode_maximize_menu_progress_light));
            colorStateListValueOf.getClass();
            ColorStateList colorStateList2 = z ? ActivityCompat.getColorStateList(R.color.desktop_mode_caption_button_color_selector_dark, getContext()) : ActivityCompat.getColorStateList(R.color.desktop_mode_caption_button_color_selector_light, getContext());
            MaximizeButtonView$$ExternalSyntheticLambda1 maximizeButtonView$$ExternalSyntheticLambda1 = new MaximizeButtonView$$ExternalSyntheticLambda1(1);
            maximizeButtonView$$ExternalSyntheticLambda1.f$0 = colorStateListValueOf;
            VarHandle.storeStoreFence();
            onProgressBarInflated(maximizeButtonView$$ExternalSyntheticLambda1);
            Drawable background = this.maximizeWindow.getBackground();
            if (background != null) {
                background.setTintList(colorStateList2);
                return;
            }
            return;
        }
        if (colorStateList == null) {
            throw new IllegalArgumentException("Icon foreground color must be non-null");
        }
        if (num == null) {
            throw new IllegalArgumentException("Base foreground color must be non-null");
        }
        if (drawable == null) {
            throw new IllegalArgumentException("Background drawable must be non-null");
        }
        this.maximizeWindow.setImageTintList(colorStateList);
        this.maximizeWindow.setBackground(drawable);
        MaximizeButtonView$$ExternalSyntheticLambda1 maximizeButtonView$$ExternalSyntheticLambda12 = new MaximizeButtonView$$ExternalSyntheticLambda1(0);
        maximizeButtonView$$ExternalSyntheticLambda12.f$0 = num;
        VarHandle.storeStoreFence();
        onProgressBarInflated(maximizeButtonView$$ExternalSyntheticLambda12);
    }
}
