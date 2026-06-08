package com.android.wm.shell.bubbles.bar;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.FloatProperty;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda1;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.systemui.application.impl.SystemUIApplicationImpl;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleExpandedViewManager;
import com.android.wm.shell.bubbles.BubbleExpandedViewManager$Companion$fromBubbleController$1;
import com.android.wm.shell.bubbles.BubbleLogger;
import com.android.wm.shell.bubbles.BubbleOverflowContainerView;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.bubbles.BubbleTaskView;
import com.android.wm.shell.bubbles.BubbleTaskViewListener;
import com.android.wm.shell.bubbles.bar.BubbleBarLayerView;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import com.android.wm.shell.taskview.TaskView;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class BubbleBarExpandedView extends FrameLayout implements BubbleTaskViewListener.Callback {
    public static final AnonymousClass1 CORNER_RADIUS = null;
    public static final AnonymousClass1 TASK_VIEW_ALPHA = null;
    public BubbleLogger bubbleLogger;
    public FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda1 mAnimateExpansion;
    public FontRequestEmojiCompatConfig$FontRequestMetadataLoader$$ExternalSyntheticLambda1 mAnimateExpansionEndRunnable;
    public final int mBottomClip;
    public Bubble mBubble;
    public BubbleTaskView mBubbleTaskView;
    public BubbleTaskViewListener mBubbleTaskViewListener;
    public int mCaptionHeight;
    public BubbleBarCaptionView mCaptionView;
    public float mCurrentCornerRadius;
    public final boolean mIsClipping;
    public final boolean mIsContentVisible;
    public final BubbleBarLayerView$$ExternalSyntheticLambda0 mLayerBoundsSupplier;
    public final BubbleBarLayerView.AnonymousClass5 mListener;
    public BubbleExpandedViewManager mManager;
    public BubbleBarMenuViewController mMenuViewController;
    public BubbleOverflowContainerView mOverflowView;
    public BubblePositioner mPositioner;
    public float mRestingCornerRadius;
    public TaskView mTaskView;
    public final Rect mTempBounds;

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.bar.BubbleBarExpandedView$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 {
        public /* synthetic */ BubbleBarExpandedView this$0;

        public final void onMenuVisibilityChanged(boolean z) {
            BubbleBarExpandedView bubbleBarExpandedView = this.this$0;
            if (bubbleBarExpandedView.mTaskView != null) {
                BubbleBarLayerView$$ExternalSyntheticLambda0 bubbleBarLayerView$$ExternalSyntheticLambda0 = bubbleBarExpandedView.mLayerBoundsSupplier;
            }
            if (z) {
                bubbleBarExpandedView.mCaptionView.mHandleView.setFocusable(false);
                bubbleBarExpandedView.mCaptionView.mHandleView.setImportantForAccessibility(2);
            } else {
                bubbleBarExpandedView.mCaptionView.mHandleView.setFocusable(true);
                bubbleBarExpandedView.mCaptionView.mHandleView.setImportantForAccessibility(0);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HandleViewAccessibilityDelegate extends View.AccessibilityDelegate {
        public HandleViewAccessibilityDelegate() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, BubbleBarExpandedView.this.getResources().getString(R.string.bubble_accessibility_action_expand_menu)));
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_COLLAPSE);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_DISMISS);
            BubblePositioner bubblePositioner = BubbleBarExpandedView.this.mPositioner;
            if (bubblePositioner.mBubbleBarLocation.isOnLeft(bubblePositioner.mDeviceConfig.isRtl)) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_bubble_bar_right, BubbleBarExpandedView.this.getResources().getString(R.string.bubble_accessibility_action_move_bar_right)));
            } else {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.action_move_bubble_bar_left, BubbleBarExpandedView.this.getResources().getString(R.string.bubble_accessibility_action_move_bar_left)));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (i == 524288) {
                ((BubbleExpandedViewManager$Companion$fromBubbleController$1) BubbleBarExpandedView.this.mManager).$controller.collapseStack();
                return true;
            }
            if (i == 1048576) {
                BubbleBarExpandedView bubbleBarExpandedView = BubbleBarExpandedView.this;
                BubbleExpandedViewManager bubbleExpandedViewManager = bubbleBarExpandedView.mManager;
                Bubble bubble = bubbleBarExpandedView.mBubble;
                BubbleController bubbleController = ((BubbleExpandedViewManager$Companion$fromBubbleController$1) bubbleExpandedViewManager).$controller;
                bubbleController.mBubbleData.dismissBubbleWithKey(1, bubble.mKey);
                return true;
            }
            if (i == R.id.action_move_bubble_bar_left) {
                BubbleExpandedViewManager bubbleExpandedViewManager2 = BubbleBarExpandedView.this.mManager;
                BubbleBarLocation.Companion companion = BubbleBarLocation.Companion;
                ((BubbleExpandedViewManager$Companion$fromBubbleController$1) bubbleExpandedViewManager2).getClass();
                return true;
            }
            if (i != R.id.action_move_bubble_bar_right) {
                return false;
            }
            BubbleExpandedViewManager bubbleExpandedViewManager3 = BubbleBarExpandedView.this.mManager;
            BubbleBarLocation.Companion companion2 = BubbleBarLocation.Companion;
            ((BubbleExpandedViewManager$Companion$fromBubbleController$1) bubbleExpandedViewManager3).getClass();
            return true;
        }
    }

    static {
        final int i = 0;
        new FloatProperty("cornerRadius") { // from class: com.android.wm.shell.bubbles.bar.BubbleBarExpandedView.1
            @Override // android.util.Property
            public final Float get(Object obj) {
                switch (i) {
                    case 0:
                        return Float.valueOf(((BubbleBarExpandedView) obj).mCurrentCornerRadius);
                    default:
                        BubbleBarExpandedView bubbleBarExpandedView = (BubbleBarExpandedView) obj;
                        TaskView taskView = bubbleBarExpandedView.mTaskView;
                        return Float.valueOf(taskView != null ? taskView.getAlpha() : bubbleBarExpandedView.getAlpha());
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                switch (i) {
                    case 0:
                        BubbleBarExpandedView bubbleBarExpandedView = (BubbleBarExpandedView) obj;
                        if (bubbleBarExpandedView.mCurrentCornerRadius != f) {
                            bubbleBarExpandedView.mCurrentCornerRadius = f;
                            TaskView taskView = bubbleBarExpandedView.mTaskView;
                            if (taskView != null) {
                                taskView.setCornerRadius(f);
                            }
                            bubbleBarExpandedView.invalidateOutline();
                        }
                        break;
                    default:
                        BubbleBarExpandedView bubbleBarExpandedView2 = (BubbleBarExpandedView) obj;
                        TaskView taskView2 = bubbleBarExpandedView2.mTaskView;
                        if (taskView2 != null) {
                            taskView2.setAlpha(f);
                        }
                        bubbleBarExpandedView2.setAlpha(f);
                        break;
                }
            }
        };
        final int i2 = 1;
        new FloatProperty("taskViewAlpha") { // from class: com.android.wm.shell.bubbles.bar.BubbleBarExpandedView.1
            @Override // android.util.Property
            public final Float get(Object obj) {
                switch (i2) {
                    case 0:
                        return Float.valueOf(((BubbleBarExpandedView) obj).mCurrentCornerRadius);
                    default:
                        BubbleBarExpandedView bubbleBarExpandedView = (BubbleBarExpandedView) obj;
                        TaskView taskView = bubbleBarExpandedView.mTaskView;
                        return Float.valueOf(taskView != null ? taskView.getAlpha() : bubbleBarExpandedView.getAlpha());
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                switch (i2) {
                    case 0:
                        BubbleBarExpandedView bubbleBarExpandedView = (BubbleBarExpandedView) obj;
                        if (bubbleBarExpandedView.mCurrentCornerRadius != f) {
                            bubbleBarExpandedView.mCurrentCornerRadius = f;
                            TaskView taskView = bubbleBarExpandedView.mTaskView;
                            if (taskView != null) {
                                taskView.setCornerRadius(f);
                            }
                            bubbleBarExpandedView.invalidateOutline();
                        }
                        break;
                    default:
                        BubbleBarExpandedView bubbleBarExpandedView2 = (BubbleBarExpandedView) obj;
                        TaskView taskView2 = bubbleBarExpandedView2.mTaskView;
                        if (taskView2 != null) {
                            taskView2.setAlpha(f);
                        }
                        bubbleBarExpandedView2.setAlpha(f);
                        break;
                }
            }
        };
    }

    public BubbleBarExpandedView(Context context) {
        this(context, null);
    }

    public final void applyThemeAttrs() {
        this.mCaptionHeight = getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_caption_height);
        this.mRestingCornerRadius = getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_corner_radius);
        getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_corner_radius_dragged);
        float f = this.mRestingCornerRadius;
        this.mCurrentCornerRadius = f;
        TaskView taskView = this.mTaskView;
        if (taskView != null) {
            taskView.setCornerRadius(f);
            TaskView taskView2 = this.mTaskView;
            Insets insetsOf = Insets.of(0, this.mCaptionHeight, 0, 0);
            taskView2.mCaptionInsets = insetsOf;
            if (insetsOf == null) {
                taskView2.mTaskViewTaskController.setCaptionInsets(null);
            }
        }
    }

    public BubbleTaskView getBubbleTaskView() {
        return this.mBubbleTaskView;
    }

    public final void initialize(BubbleExpandedViewManager bubbleExpandedViewManager, BubblePositioner bubblePositioner, boolean z, Bubble bubble, BubbleTaskView bubbleTaskView) {
        BubbleBarExpandedView bubbleBarExpandedView;
        this.mBubble = bubble;
        this.mManager = bubbleExpandedViewManager;
        this.mPositioner = bubblePositioner;
        if (z) {
            BubbleOverflowContainerView bubbleOverflowContainerView = (BubbleOverflowContainerView) LayoutInflater.from(getContext()).inflate(R.layout.bubble_overflow_container, (ViewGroup) null);
            this.mOverflowView = bubbleOverflowContainerView;
            bubbleOverflowContainerView.mExpandedViewManager = bubbleExpandedViewManager;
            bubbleOverflowContainerView.mPositioner = bubblePositioner;
            addView(bubbleOverflowContainerView);
            this.mCaptionView.setVisibility(8);
            this.mCaptionView.mHandleView.setVisibility(8);
            bubbleBarExpandedView = this;
        } else {
            this.mBubbleTaskView = bubbleTaskView;
            this.mTaskView = bubbleTaskView.taskView;
            bubbleBarExpandedView = this;
            bubbleBarExpandedView.mBubbleTaskViewListener = new BubbleTaskViewListener(((FrameLayout) this).mContext, bubbleTaskView, bubbleBarExpandedView, bubbleExpandedViewManager, this);
            if (bubbleBarExpandedView.mTaskView.getParent() != null) {
                ((ViewGroup) bubbleBarExpandedView.mTaskView.getParent()).removeView(bubbleBarExpandedView.mTaskView);
            }
            if (bubbleBarExpandedView.mBubble.isConvertingToBar()) {
                TaskView taskView = bubbleBarExpandedView.mTaskView;
                taskView.getViewTreeObserver().addOnComputeInternalInsetsListener(taskView);
                taskView.mHandler = taskView.getHandler();
            }
            bubbleBarExpandedView.addView(bubbleBarExpandedView.mTaskView, new FrameLayout.LayoutParams(-1, -1));
            bubbleBarExpandedView.mTaskView.setEnableSurfaceClipping(true);
            bubbleBarExpandedView.mTaskView.setCornerRadius(bubbleBarExpandedView.mCurrentCornerRadius);
            bubbleBarExpandedView.mTaskView.setVisibility(0);
            TaskView taskView2 = bubbleBarExpandedView.mTaskView;
            Insets insetsOf = Insets.of(0, bubbleBarExpandedView.mCaptionHeight, 0, 0);
            taskView2.mCaptionInsets = insetsOf;
            if (insetsOf == null) {
                taskView2.mTaskViewTaskController.setCaptionInsets(null);
            }
            bubbleBarExpandedView.mCaptionView.mHandleView.setAccessibilityDelegate(bubbleBarExpandedView.new HandleViewAccessibilityDelegate());
        }
        Context context = ((FrameLayout) bubbleBarExpandedView).mContext;
        BubbleBarHandleView bubbleBarHandleView = bubbleBarExpandedView.mCaptionView.mHandleView;
        BubbleBarMenuViewController bubbleBarMenuViewController = new BubbleBarMenuViewController();
        bubbleBarMenuViewController.mContext = context;
        bubbleBarMenuViewController.mRootView = bubbleBarExpandedView;
        bubbleBarMenuViewController.mHandleView = bubbleBarHandleView;
        VarHandle.storeStoreFence();
        bubbleBarExpandedView.mMenuViewController = bubbleBarMenuViewController;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = bubbleBarExpandedView;
        VarHandle.storeStoreFence();
        bubbleBarMenuViewController.mListener = anonymousClass4;
        BubbleBarExpandedView$$ExternalSyntheticLambda1 bubbleBarExpandedView$$ExternalSyntheticLambda1 = new BubbleBarExpandedView$$ExternalSyntheticLambda1();
        bubbleBarExpandedView$$ExternalSyntheticLambda1.f$0 = bubbleBarExpandedView;
        VarHandle.storeStoreFence();
        bubbleBarHandleView.setOnClickListener(bubbleBarExpandedView$$ExternalSyntheticLambda1);
    }

    public boolean isSurfaceZOrderedOnTop() {
        TaskView taskView = this.mTaskView;
        return taskView != null && taskView.isZOrderedOnTop();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.android.wm.shell.bubbles.BubbleTaskViewListener.Callback
    public final void onContentVisibilityChanged(boolean z) {
        if (z) {
            onTaskViewVisible();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mMenuViewController.hideMenu(false);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Context context = getContext();
        if (context instanceof SystemUIApplicationImpl) {
            ((SystemUIApplicationImpl) context).mInitializer.getWMComponent().inject(this);
        }
        setElevation(getResources().getDimensionPixelSize(R.dimen.bubble_elevation));
        this.mCaptionHeight = context.getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_caption_height);
        this.mCaptionView = (BubbleBarCaptionView) findViewById(R.id.bubble_bar_caption_view);
        applyThemeAttrs();
        setClipToOutline(true);
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.android.wm.shell.bubbles.bar.BubbleBarExpandedView.3
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                int width = view.getWidth();
                int height = view.getHeight();
                BubbleBarExpandedView bubbleBarExpandedView = BubbleBarExpandedView.this;
                outline.setRoundRect(0, 0, width, height - bubbleBarExpandedView.mBottomClip, bubbleBarExpandedView.mCurrentCornerRadius);
            }
        });
        setOnTouchListener(new BubbleBarExpandedView$$ExternalSyntheticLambda0());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        TaskView taskView = this.mTaskView;
        if (taskView != null) {
            taskView.layout(i, i2, i3, taskView.getMeasuredHeight() + i2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mTaskView != null) {
            measureChild(this.mTaskView, i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), View.MeasureSpec.getMode(i2)));
        }
    }

    @Override // com.android.wm.shell.bubbles.BubbleTaskViewListener.Callback
    public final void onTaskCreated() {
        if (this.mTaskView != null && !this.mBubble.isConvertingToBar()) {
            this.mTaskView.setAlpha(0.0f);
        }
        onTaskViewVisible();
    }

    public final void onTaskViewVisible() {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -1130105430285602355L, 0, null);
        }
    }

    public BubbleBarExpandedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BubbleBarExpandedView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public BubbleBarExpandedView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mTempBounds = new Rect();
        this.mRestingCornerRadius = 0.0f;
        this.mCurrentCornerRadius = 0.0f;
        this.mAnimateExpansion = null;
        this.mAnimateExpansionEndRunnable = null;
        this.mIsContentVisible = false;
        this.mIsClipping = false;
        this.mBottomClip = 0;
    }

    @Override // com.android.wm.shell.bubbles.BubbleTaskViewListener.Callback
    public final void onBackPressed() {
    }
}
