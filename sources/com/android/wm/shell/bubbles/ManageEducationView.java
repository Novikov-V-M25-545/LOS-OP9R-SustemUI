package com.android.wm.shell.bubbles;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.TypefaceUtils$Companion;
import com.android.wm.shell.shared.TypefaceUtils$FontFamily;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.bubbles.DeviceConfig;
import com.android.wm.shell.taskview.TaskView;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ManageEducationView extends LinearLayout {
    public BubbleExpandedView bubbleExpandedView;
    public final Lazy gotItButton$delegate;
    public boolean isHiding;
    public final Lazy manageButton$delegate;
    public final Lazy manageView$delegate;
    public final BubblePositioner positioner;
    public final Rect realManageButtonRect;

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.ManageEducationView$hide$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ManageEducationView this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.isHiding = true;
                    break;
                default:
                    ManageEducationView manageEducationView = this.this$0;
                    manageEducationView.isHiding = false;
                    manageEducationView.setVisibility(8);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.ManageEducationView$show$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC08501 implements Runnable {
        public /* synthetic */ BubbleExpandedView $expandedView;
        public /* synthetic */ ManageEducationView this$0;

        /* JADX INFO: renamed from: com.android.wm.shell.bubbles.ManageEducationView$show$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class ViewOnClickListenerC05071 implements View.OnClickListener {
            public /* synthetic */ BubbleExpandedView $expandedView;
            public /* synthetic */ ManageEducationView this$0;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.this$0.hide();
                this.$expandedView.requireViewById(R.id.manage_button).performClick();
            }
        }

        /* JADX INFO: renamed from: com.android.wm.shell.bubbles.ManageEducationView$show$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass2 implements View.OnClickListener {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ ManageEducationView this$0;

            public /* synthetic */ AnonymousClass2(int i) {
                this.$r8$classId = i;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (this.$r8$classId) {
                    case 0:
                        this.this$0.hide();
                        break;
                    default:
                        this.this$0.hide();
                        break;
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            Button manageButton = this.this$0.getManageButton();
            ManageEducationView manageEducationView = this.this$0;
            BubbleExpandedView bubbleExpandedView = this.$expandedView;
            ViewOnClickListenerC05071 viewOnClickListenerC05071 = new ViewOnClickListenerC05071();
            viewOnClickListenerC05071.this$0 = manageEducationView;
            viewOnClickListenerC05071.$expandedView = bubbleExpandedView;
            VarHandle.storeStoreFence();
            manageButton.setOnClickListener(viewOnClickListenerC05071);
            Button button = (Button) this.this$0.gotItButton$delegate.getValue();
            ManageEducationView manageEducationView2 = this.this$0;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
            anonymousClass2.this$0 = manageEducationView2;
            VarHandle.storeStoreFence();
            button.setOnClickListener(anonymousClass2);
            ManageEducationView manageEducationView3 = this.this$0;
            AnonymousClass2 anonymousClass22 = new AnonymousClass2(1);
            anonymousClass22.this$0 = manageEducationView3;
            VarHandle.storeStoreFence();
            manageEducationView3.setOnClickListener(anonymousClass22);
            Rect rect = new Rect();
            this.this$0.getManageButton().getDrawingRect(rect);
            ((ViewGroup) this.this$0.manageView$delegate.getValue()).offsetDescendantRectToMyCoords(this.this$0.getManageButton(), rect);
            this.this$0.setTranslationY(r1.realManageButtonRect.top - rect.top);
            this.this$0.bringToFront();
            this.this$0.animate().setDuration(200L).setInterpolator(Interpolators.FAST_OUT_SLOW_IN).alpha(1.0f);
        }
    }

    public ManageEducationView(Context context, BubblePositioner bubblePositioner) {
        super(context);
        this.positioner = bubblePositioner;
        ManageEducationView$$ExternalSyntheticLambda0 manageEducationView$$ExternalSyntheticLambda0 = new ManageEducationView$$ExternalSyntheticLambda0(0);
        manageEducationView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.manageView$delegate = LazyKt__LazyJVMKt.lazy(manageEducationView$$ExternalSyntheticLambda0);
        ManageEducationView$$ExternalSyntheticLambda0 manageEducationView$$ExternalSyntheticLambda02 = new ManageEducationView$$ExternalSyntheticLambda0(1);
        manageEducationView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.manageButton$delegate = LazyKt__LazyJVMKt.lazy(manageEducationView$$ExternalSyntheticLambda02);
        ManageEducationView$$ExternalSyntheticLambda0 manageEducationView$$ExternalSyntheticLambda03 = new ManageEducationView$$ExternalSyntheticLambda0(2);
        manageEducationView$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(manageEducationView$$ExternalSyntheticLambda03);
        this.gotItButton$delegate = lazy;
        this.realManageButtonRect = new Rect();
        LayoutInflater.from(context).inflate(R.layout.bubbles_manage_button_education, this);
        TypefaceUtils$Companion.setTypeface$default((TextView) findViewById(R.id.user_education_title), TypefaceUtils$FontFamily.GSF_HEADLINE_SMALL_EMPHASIZED);
        TypefaceUtils$Companion.setTypeface$default((TextView) findViewById(R.id.user_education_description), TypefaceUtils$FontFamily.GSF_BODY_MEDIUM);
        Button manageButton = getManageButton();
        TypefaceUtils$FontFamily typefaceUtils$FontFamily = TypefaceUtils$FontFamily.GSF_LABEL_LARGE_EMPHASIZED;
        TypefaceUtils$Companion.setTypeface$default(manageButton, typefaceUtils$FontFamily);
        TypefaceUtils$Companion.setTypeface$default((Button) lazy.getValue(), typefaceUtils$FontFamily);
        setVisibility(8);
        setElevation(getResources().getDimensionPixelSize(R.dimen.bubble_elevation));
        setLayoutDirection(3);
    }

    public final Button getManageButton() {
        return (Button) this.manageButton$delegate.getValue();
    }

    public final void hide() {
        TaskView taskView;
        BubbleExpandedView bubbleExpandedView = this.bubbleExpandedView;
        if (bubbleExpandedView != null && (taskView = bubbleExpandedView.mTaskView) != null) {
            taskView.setObscuredTouchRect(null);
        }
        if (getVisibility() != 0 || this.isHiding) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        ViewPropertyAnimator duration = viewPropertyAnimatorAnimate.withStartAction(anonymousClass1).alpha(0.0f).setDuration(200L);
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        duration.withEndAction(anonymousClass12);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setLayoutDirection(getResources().getConfiguration().getLayoutDirection());
    }

    @Override // android.view.View
    public final void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        ((ViewGroup) this.manageView$delegate.getValue()).setBackgroundResource(i == 0 ? R.drawable.bubble_stack_user_education_bg : R.drawable.bubble_stack_user_education_bg_rtl);
    }

    public final void show(BubbleExpandedView bubbleExpandedView, boolean z) {
        int dimensionPixelSize;
        TypedArray typedArrayObtainStyledAttributes = ((LinearLayout) this).mContext.obtainStyledAttributes(new int[]{android.R.^attr-private.colorAccentPrimary});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        getManageButton().setTextColor(((LinearLayout) this).mContext.getColor(android.R.color.system_neutral1_900));
        getManageButton().setBackgroundDrawable(new ColorDrawable(color));
        ((Button) this.gotItButton$delegate.getValue()).setBackgroundDrawable(new ColorDrawable(color));
        if (getVisibility() == 0) {
            return;
        }
        this.bubbleExpandedView = bubbleExpandedView;
        TaskView taskView = bubbleExpandedView.mTaskView;
        if (taskView != null) {
            taskView.setObscuredTouchRect(new Rect(this.positioner.mScreenRect));
        }
        setAlpha(0.0f);
        setVisibility(0);
        bubbleExpandedView.mManageButton.getBoundsOnScreen(this.realManageButtonRect);
        Rect rect = this.realManageButtonRect;
        int marginStart = ((LinearLayout.LayoutParams) bubbleExpandedView.mManageButton.getLayoutParams()).getMarginStart();
        boolean z2 = getResources().getConfiguration().getLayoutDirection() == 0;
        if (!this.positioner.mDeviceConfig.isLargeScreen) {
            z = z2;
        }
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.bubble_user_education_padding_horizontal);
        ((ViewGroup) this.manageView$delegate.getValue()).setBackgroundResource(z ? R.drawable.bubble_stack_user_education_bg : R.drawable.bubble_stack_user_education_bg_rtl);
        setGravity(z ? 3 : 5);
        ViewGroup.LayoutParams layoutParams = ((ViewGroup) this.manageView$delegate.getValue()).getLayoutParams();
        if (z2 && !z) {
            dimensionPixelSize = this.positioner.mScreenRect.right - ((rect.left - marginStart) - dimensionPixelSize2);
        } else if (z2 || !z) {
            DeviceConfig deviceConfig = this.positioner.mDeviceConfig;
            dimensionPixelSize = deviceConfig.isLargeScreen ? -2 : deviceConfig.isLandscape ? getResources().getDimensionPixelSize(R.dimen.bubbles_user_education_width) : -1;
        } else {
            dimensionPixelSize = rect.right + marginStart + dimensionPixelSize2;
        }
        layoutParams.width = dimensionPixelSize;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((ViewGroup) this.manageView$delegate.getValue()).getLayoutParams();
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.bubble_user_education_margin_horizontal);
        marginLayoutParams.leftMargin = z ? 0 : dimensionPixelSize3;
        if (!z) {
            dimensionPixelSize3 = 0;
        }
        marginLayoutParams.rightMargin = dimensionPixelSize3;
        ViewGroup viewGroup = (ViewGroup) this.manageView$delegate.getValue();
        int i = (z2 && z) ? rect.left - marginStart : dimensionPixelSize2;
        if (!z2 && !z) {
            dimensionPixelSize2 = (this.positioner.mScreenRect.right - rect.right) - marginStart;
        }
        viewGroup.setPadding(i, viewGroup.getPaddingTop(), dimensionPixelSize2, viewGroup.getPaddingBottom());
        RunnableC08501 runnableC08501 = new RunnableC08501();
        runnableC08501.this$0 = this;
        runnableC08501.$expandedView = bubbleExpandedView;
        VarHandle.storeStoreFence();
        post(runnableC08501);
        getContext().getSharedPreferences(getContext().getPackageName(), 0).edit().putBoolean("HasSeenBubblesManageOnboarding", true).apply();
    }
}
