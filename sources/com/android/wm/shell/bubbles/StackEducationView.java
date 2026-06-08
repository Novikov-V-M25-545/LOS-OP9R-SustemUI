package com.android.wm.shell.bubbles;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.internal.util.ContrastColorUtil;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.TypefaceUtils$Companion;
import com.android.wm.shell.shared.TypefaceUtils$FontFamily;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StackEducationView extends LinearLayout {
    public final Lazy descTextView$delegate;
    public boolean isHiding;
    public final BubbleStackView$$ExternalSyntheticLambda29 manager;
    public final BubblePositioner positioner;
    public final Lazy titleTextView$delegate;
    public final Lazy view$delegate;

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.StackEducationView$hide$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ StackEducationView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.StackEducationView$onAttachedToWindow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ViewOnKeyListenerC08511 implements View.OnKeyListener {
        public /* synthetic */ StackEducationView this$0;

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 1 && i == 4) {
                StackEducationView stackEducationView = this.this$0;
                if (!stackEducationView.isHiding) {
                    stackEducationView.hide(false);
                    return true;
                }
            }
            return false;
        }
    }

    public StackEducationView(Context context, BubblePositioner bubblePositioner, BubbleStackView$$ExternalSyntheticLambda29 bubbleStackView$$ExternalSyntheticLambda29) {
        super(context);
        this.positioner = bubblePositioner;
        this.manager = bubbleStackView$$ExternalSyntheticLambda29;
        StackEducationView$$ExternalSyntheticLambda0 stackEducationView$$ExternalSyntheticLambda0 = new StackEducationView$$ExternalSyntheticLambda0(0);
        stackEducationView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.view$delegate = LazyKt__LazyJVMKt.lazy(stackEducationView$$ExternalSyntheticLambda0);
        StackEducationView$$ExternalSyntheticLambda0 stackEducationView$$ExternalSyntheticLambda02 = new StackEducationView$$ExternalSyntheticLambda0(1);
        stackEducationView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(stackEducationView$$ExternalSyntheticLambda02);
        this.titleTextView$delegate = lazy;
        StackEducationView$$ExternalSyntheticLambda0 stackEducationView$$ExternalSyntheticLambda03 = new StackEducationView$$ExternalSyntheticLambda0(2);
        stackEducationView$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(stackEducationView$$ExternalSyntheticLambda03);
        this.descTextView$delegate = lazy2;
        LayoutInflater.from(context).inflate(R.layout.bubble_stack_user_education, this);
        TypefaceUtils$Companion.setTypeface$default((TextView) lazy.getValue(), TypefaceUtils$FontFamily.GSF_HEADLINE_SMALL_EMPHASIZED);
        TypefaceUtils$Companion.setTypeface$default((TextView) lazy2.getValue(), TypefaceUtils$FontFamily.GSF_BODY_MEDIUM);
        setVisibility(8);
        setElevation(getResources().getDimensionPixelSize(R.dimen.bubble_elevation));
        setLayoutDirection(3);
    }

    public final void hide(boolean z) {
        if (getVisibility() != 0 || this.isHiding) {
            return;
        }
        this.isHiding = true;
        this.manager.updateWindowFlagsForBackpress(false);
        ViewPropertyAnimator duration = animate().alpha(0.0f).setDuration(z ? 40L : 200L);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        duration.withEndAction(anonymousClass1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setFocusableInTouchMode(true);
        ViewOnKeyListenerC08511 viewOnKeyListenerC08511 = new ViewOnKeyListenerC08511();
        viewOnKeyListenerC08511.this$0 = this;
        VarHandle.storeStoreFence();
        setOnKeyListener(viewOnKeyListenerC08511);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setOnKeyListener(null);
        this.manager.updateWindowFlagsForBackpress(false);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setLayoutDirection(getResources().getConfiguration().getLayoutDirection());
        TypedArray typedArrayObtainStyledAttributes = ((LinearLayout) this).mContext.obtainStyledAttributes(new int[]{android.R.attr.colorAccent, android.R.attr.textColorPrimaryInverse});
        int color = typedArrayObtainStyledAttributes.getColor(0, DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT);
        int color2 = typedArrayObtainStyledAttributes.getColor(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        int iEnsureTextContrast = ContrastColorUtil.ensureTextContrast(color2, color, true);
        ((TextView) this.titleTextView$delegate.getValue()).setTextColor(iEnsureTextContrast);
        ((TextView) this.descTextView$delegate.getValue()).setTextColor(iEnsureTextContrast);
    }

    @Override // android.view.View
    public final void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        ((View) this.view$delegate.getValue()).setBackgroundResource(i == 0 ? R.drawable.bubble_stack_user_education_bg : R.drawable.bubble_stack_user_education_bg_rtl);
    }
}
