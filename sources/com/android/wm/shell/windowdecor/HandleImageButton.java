package com.android.wm.shell.windowdecor;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HandleImageButton extends ImageButton {
    public final int HANDLE_DEFAULT_PADDING;
    public final int HANDLE_HOVER_ENTER_PADDING;
    public final int HANDLE_PRESS_DOWN_PADDING;
    public final ValueAnimator handleAnimator;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.HandleImageButton$animateHandle$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ HandleImageButton this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            HandleImageButton handleImageButton = this.this$0;
            handleImageButton.setPadding(iIntValue, handleImageButton.getPaddingTop(), iIntValue, this.this$0.getPaddingBottom());
        }
    }

    public HandleImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.handleAnimator = new ValueAnimator();
        this.HANDLE_HOVER_ENTER_PADDING = getContext().getResources().getDimensionPixelSize(R.dimen.desktop_mode_fullscreen_decor_caption_horizontal_padding_hovered);
        this.HANDLE_PRESS_DOWN_PADDING = getContext().getResources().getDimensionPixelSize(R.dimen.desktop_mode_fullscreen_decor_caption_horizontal_padding_touched);
        this.HANDLE_DEFAULT_PADDING = getContext().getResources().getDimensionPixelSize(R.dimen.desktop_mode_fullscreen_decor_caption_horizontal_padding_default);
    }

    public final void animateHandle(int i, long j) {
        if (this.handleAnimator.isRunning()) {
            this.handleAnimator.cancel();
            this.handleAnimator.removeAllListeners();
        }
        this.handleAnimator.setDuration(j);
        this.handleAnimator.setIntValues(getPaddingLeft(), i);
        ValueAnimator valueAnimator = this.handleAnimator;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(anonymousClass1);
        this.handleAnimator.start();
    }

    @Override // android.view.View
    public final void onHoverChanged(boolean z) {
        super.onHoverChanged(z);
        if (z) {
            animateHandle(this.HANDLE_HOVER_ENTER_PADDING, 300L);
        } else {
            if (isPressed()) {
                return;
            }
            animateHandle(this.HANDLE_DEFAULT_PADDING, 300L);
        }
    }

    @Override // android.view.View
    public final void setPressed(boolean z) {
        if (isPressed() != z) {
            super.setPressed(z);
            if (z) {
                animateHandle(this.HANDLE_PRESS_DOWN_PADDING, 200L);
            } else {
                animateHandle(this.HANDLE_DEFAULT_PADDING, 200L);
            }
        }
    }
}
