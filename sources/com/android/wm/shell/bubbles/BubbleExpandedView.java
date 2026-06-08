package com.android.wm.shell.bubbles;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.CornerPathEffect;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.util.FloatProperty;
import android.util.IntProperty;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.window.ScreenCaptureInternal;
import androidx.appcompat.widget.MenuPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.wm.shell.bubbles.BubbleTaskViewListener;
import com.android.wm.shell.common.AlphaOptimizedButton;
import com.android.wm.shell.shared.TriangleShape;
import com.android.wm.shell.shared.TypefaceUtils$Companion;
import com.android.wm.shell.shared.TypefaceUtils$FontFamily;
import com.android.wm.shell.taskview.TaskView;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class BubbleExpandedView extends LinearLayout {
    public static final AnonymousClass2 BACKGROUND_ALPHA;
    public static final AnonymousClass1 BOTTOM_CLIP_PROPERTY = new AnonymousClass1("bottomClip");
    public static final AnonymousClass2 CONTENT_ALPHA;
    public static final AnonymousClass2 MANAGE_BUTTON_ALPHA;
    public int mBackgroundColorFloating;
    public int mBottomClip;
    public Bubble mBubble;
    public float mCornerRadius;
    public ShapeDrawable mCurrentPointer;
    public final FrameLayout mExpandedViewContainer;
    public int[] mExpandedViewContainerLocation;
    public boolean mImeVisible;
    public boolean mIsAnimating;
    public boolean mIsClipping;
    public boolean mIsContentVisible;
    public boolean mIsOverflow;
    public ShapeDrawable mLeftPointer;
    public AlphaOptimizedButton mManageButton;
    public boolean mNeedsNewHeight;
    public BubbleOverflowContainerView mOverflowView;
    public CornerPathEffect mPointerEffect;
    public int mPointerHeight;
    public float mPointerOverlap;
    public final PointF mPointerPos;
    public float mPointerRadius;
    public View mPointerView;
    public int mPointerWidth;
    public BubblePositioner mPositioner;
    public ShapeDrawable mRightPointer;
    public BubbleStackView mStackView;
    public int mTaskId;
    public TaskView mTaskView;
    public BubbleTaskViewListener mTaskViewListener;
    public int mTopClip;
    public ShapeDrawable mTopPointer;
    public boolean mUsingMaxHeight;

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleExpandedView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends IntProperty {
        @Override // android.util.Property
        public final Integer get(Object obj) {
            return Integer.valueOf(((BubbleExpandedView) obj).mBottomClip);
        }

        @Override // android.util.IntProperty
        public final void setValue(Object obj, int i) {
            BubbleExpandedView bubbleExpandedView = (BubbleExpandedView) obj;
            bubbleExpandedView.mBottomClip = i;
            bubbleExpandedView.onContainerClipUpdate();
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleExpandedView$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements BubbleTaskViewListener.Callback {
        public /* synthetic */ BubbleExpandedView this$0;
        public /* synthetic */ BubbleTaskView val$bubbleTaskView;

        @Override // com.android.wm.shell.bubbles.BubbleTaskViewListener.Callback
        public final void onBackPressed() {
            BubbleStackView bubbleStackView = this.this$0.mStackView;
            if (bubbleStackView.mIsExpanded) {
                if (bubbleStackView.mShowingManage) {
                    bubbleStackView.showManageMenu(false);
                } else if (bubbleStackView.isManageEduVisible()) {
                    bubbleStackView.mManageEduView.hide();
                } else {
                    bubbleStackView.mBubbleData.setExpanded(false);
                }
            }
        }

        @Override // com.android.wm.shell.bubbles.BubbleTaskViewListener.Callback
        public final void onContentVisibilityChanged(boolean z) {
            this.this$0.setContentVisibility(z);
        }

        @Override // com.android.wm.shell.bubbles.BubbleTaskViewListener.Callback
        public final void onTaskCreated() {
            BubbleExpandedView bubbleExpandedView = this.this$0;
            BubbleTaskViewListener bubbleTaskViewListener = bubbleExpandedView.mTaskViewListener;
            if (bubbleTaskViewListener == null) {
                bubbleTaskViewListener = null;
            }
            bubbleExpandedView.mTaskId = bubbleTaskViewListener != null ? bubbleTaskViewListener.mTaskId : this.val$bubbleTaskView.taskId;
            bubbleExpandedView.setContentVisibility(true);
        }
    }

    public static /* synthetic */ void $r8$lambda$6ReYT94_VJPGlvOxZU2PLyj4qOQ(BubbleExpandedView bubbleExpandedView, boolean z, boolean z2, float f, boolean z3, boolean z4) {
        bubbleExpandedView.mCurrentPointer = z ? z2 ? bubbleExpandedView.mLeftPointer : bubbleExpandedView.mRightPointer : bubbleExpandedView.mTopPointer;
        bubbleExpandedView.updatePointerViewIfExists();
        if (z) {
            PointF pointF = bubbleExpandedView.mPointerPos;
            pointF.y = f - (bubbleExpandedView.mPointerWidth / 2.0f);
            if (z3) {
                pointF.x = z2 ? -((bubbleExpandedView.getWidth() - ((LinearLayout) bubbleExpandedView).mPaddingLeft) - bubbleExpandedView.mPointerOverlap) : bubbleExpandedView.mPointerHeight - bubbleExpandedView.mPointerOverlap;
            } else {
                pointF.x = z2 ? (-bubbleExpandedView.mPointerHeight) + bubbleExpandedView.mPointerOverlap : (bubbleExpandedView.getWidth() - ((LinearLayout) bubbleExpandedView).mPaddingRight) - bubbleExpandedView.mPointerOverlap;
            }
        } else {
            PointF pointF2 = bubbleExpandedView.mPointerPos;
            pointF2.y = bubbleExpandedView.mPointerOverlap;
            if (z3) {
                pointF2.x = (bubbleExpandedView.mPointerWidth / 2.0f) + (-((bubbleExpandedView.getWidth() - ((LinearLayout) bubbleExpandedView).mPaddingLeft) - f));
            } else {
                pointF2.x = f - (bubbleExpandedView.mPointerWidth / 2.0f);
            }
        }
        if (z4) {
            bubbleExpandedView.mPointerView.animate().translationX(bubbleExpandedView.mPointerPos.x).translationY(bubbleExpandedView.mPointerPos.y).start();
            return;
        }
        bubbleExpandedView.mPointerView.setTranslationY(bubbleExpandedView.mPointerPos.y);
        bubbleExpandedView.mPointerView.setTranslationX(bubbleExpandedView.mPointerPos.x);
        bubbleExpandedView.mPointerView.setVisibility(0);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.wm.shell.bubbles.BubbleExpandedView$2] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.android.wm.shell.bubbles.BubbleExpandedView$2] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.android.wm.shell.bubbles.BubbleExpandedView$2] */
    static {
        final int i = 0;
        CONTENT_ALPHA = new FloatProperty("contentAlpha") { // from class: com.android.wm.shell.bubbles.BubbleExpandedView.2
            @Override // android.util.Property
            public final Float get(Object obj) {
                float alpha;
                switch (i) {
                    case 0:
                        BubbleExpandedView bubbleExpandedView = (BubbleExpandedView) obj;
                        if (bubbleExpandedView.mIsOverflow) {
                            alpha = bubbleExpandedView.mOverflowView.getAlpha();
                        } else {
                            TaskView taskView = bubbleExpandedView.mTaskView;
                            alpha = taskView != null ? taskView.getAlpha() : 1.0f;
                        }
                        return Float.valueOf(alpha);
                    case 1:
                        return Float.valueOf(((BubbleExpandedView) obj).getAlpha());
                    default:
                        return Float.valueOf(((BubbleExpandedView) obj).mManageButton.getAlpha());
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                switch (i) {
                    case 0:
                        ((BubbleExpandedView) obj).setContentAlpha(f);
                        break;
                    case 1:
                        ((BubbleExpandedView) obj).setBackgroundAlpha(f);
                        break;
                    default:
                        ((BubbleExpandedView) obj).mManageButton.setAlpha(f);
                        break;
                }
            }
        };
        final int i2 = 1;
        BACKGROUND_ALPHA = new FloatProperty("backgroundAlpha") { // from class: com.android.wm.shell.bubbles.BubbleExpandedView.2
            @Override // android.util.Property
            public final Float get(Object obj) {
                float alpha;
                switch (i2) {
                    case 0:
                        BubbleExpandedView bubbleExpandedView = (BubbleExpandedView) obj;
                        if (bubbleExpandedView.mIsOverflow) {
                            alpha = bubbleExpandedView.mOverflowView.getAlpha();
                        } else {
                            TaskView taskView = bubbleExpandedView.mTaskView;
                            alpha = taskView != null ? taskView.getAlpha() : 1.0f;
                        }
                        return Float.valueOf(alpha);
                    case 1:
                        return Float.valueOf(((BubbleExpandedView) obj).getAlpha());
                    default:
                        return Float.valueOf(((BubbleExpandedView) obj).mManageButton.getAlpha());
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                switch (i2) {
                    case 0:
                        ((BubbleExpandedView) obj).setContentAlpha(f);
                        break;
                    case 1:
                        ((BubbleExpandedView) obj).setBackgroundAlpha(f);
                        break;
                    default:
                        ((BubbleExpandedView) obj).mManageButton.setAlpha(f);
                        break;
                }
            }
        };
        final int i3 = 2;
        MANAGE_BUTTON_ALPHA = new FloatProperty("manageButtonAlpha") { // from class: com.android.wm.shell.bubbles.BubbleExpandedView.2
            @Override // android.util.Property
            public final Float get(Object obj) {
                float alpha;
                switch (i3) {
                    case 0:
                        BubbleExpandedView bubbleExpandedView = (BubbleExpandedView) obj;
                        if (bubbleExpandedView.mIsOverflow) {
                            alpha = bubbleExpandedView.mOverflowView.getAlpha();
                        } else {
                            TaskView taskView = bubbleExpandedView.mTaskView;
                            alpha = taskView != null ? taskView.getAlpha() : 1.0f;
                        }
                        return Float.valueOf(alpha);
                    case 1:
                        return Float.valueOf(((BubbleExpandedView) obj).getAlpha());
                    default:
                        return Float.valueOf(((BubbleExpandedView) obj).mManageButton.getAlpha());
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                switch (i3) {
                    case 0:
                        ((BubbleExpandedView) obj).setContentAlpha(f);
                        break;
                    case 1:
                        ((BubbleExpandedView) obj).setBackgroundAlpha(f);
                        break;
                    default:
                        ((BubbleExpandedView) obj).mManageButton.setAlpha(f);
                        break;
                }
            }
        };
    }

    public BubbleExpandedView(Context context) {
        this(context, null);
    }

    public final void applyThemeAttrs() {
        TypedArray typedArrayObtainStyledAttributes = ((LinearLayout) this).mContext.obtainStyledAttributes(new int[]{R.attr.dialogCornerRadius});
        this.mCornerRadius = ScreenDecorationsUtils.supportsRoundedCornersOnWindows(((LinearLayout) this).mContext.getResources()) ? typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0) : 0.0f;
        int color = ((LinearLayout) this).mContext.getColor(R.color.materialColorSurfaceVariant);
        this.mBackgroundColorFloating = color;
        this.mExpandedViewContainer.setBackgroundColor(color);
        int color2 = ((LinearLayout) this).mContext.getColor(R.color.materialColorTertiaryContainer);
        typedArrayObtainStyledAttributes.recycle();
        AlphaOptimizedButton alphaOptimizedButton = this.mManageButton;
        if (alphaOptimizedButton != null) {
            alphaOptimizedButton.getBackground().setColorFilter(color2, PorterDuff.Mode.SRC_IN);
        }
        TaskView taskView = this.mTaskView;
        if (taskView != null) {
            taskView.setCornerRadius(this.mCornerRadius);
        }
        updatePointerViewIfExists();
        updateManageButtonIfExists();
    }

    public String getBubbleKey() {
        Bubble bubble = this.mBubble;
        if (bubble != null) {
            return bubble.mKey;
        }
        if (this.mIsOverflow) {
            return "Overflow";
        }
        return null;
    }

    public final int getContentHeight() {
        int height;
        int i;
        if (this.mIsOverflow) {
            height = this.mOverflowView.getHeight() - this.mTopClip;
            i = this.mBottomClip;
        } else {
            TaskView taskView = this.mTaskView;
            if (taskView == null) {
                return 0;
            }
            height = taskView.getHeight() - this.mTopClip;
            i = this.mBottomClip;
        }
        return height - i;
    }

    public BubbleOverflowContainerView getOverflow() {
        return this.mOverflowView;
    }

    public void initialize(BubbleExpandedViewManager bubbleExpandedViewManager, BubbleStackView bubbleStackView, BubblePositioner bubblePositioner, boolean z, BubbleTaskView bubbleTaskView) {
        this.mStackView = bubbleStackView;
        this.mIsOverflow = z;
        this.mPositioner = bubblePositioner;
        if (z) {
            BubbleOverflowContainerView bubbleOverflowContainerView = (BubbleOverflowContainerView) LayoutInflater.from(getContext()).inflate(com.android.wm.shell.R.layout.bubble_overflow_container, (ViewGroup) null);
            this.mOverflowView = bubbleOverflowContainerView;
            bubbleOverflowContainerView.mExpandedViewManager = bubbleExpandedViewManager;
            bubbleOverflowContainerView.mPositioner = bubblePositioner;
            this.mExpandedViewContainer.addView(this.mOverflowView, new FrameLayout.LayoutParams(-1, -1));
            this.mExpandedViewContainer.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            bringChildToFront(this.mOverflowView);
            this.mManageButton.setVisibility(8);
            return;
        }
        TaskView taskView = bubbleTaskView.taskView;
        this.mTaskView = taskView;
        taskView.mCaptionInsets = null;
        taskView.mTaskViewTaskController.setCaptionInsets(null);
        Context context = ((LinearLayout) this).mContext;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        anonymousClass6.val$bubbleTaskView = bubbleTaskView;
        VarHandle.storeStoreFence();
        this.mTaskViewListener = new BubbleTaskViewListener(context, bubbleTaskView, this, bubbleExpandedViewManager, anonymousClass6);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.mPositioner.getTaskViewContentWidth(this.mPositioner.isStackOnLeft(this.mStackView.mStackAnimationController.mStackPosition)), -1);
        if (this.mTaskView.getParent() != null) {
            ((ViewGroup) this.mTaskView.getParent()).removeView(this.mTaskView);
        }
        this.mExpandedViewContainer.addView(this.mTaskView, layoutParams);
        bringChildToFront(this.mTaskView);
    }

    public final void movePointerBy(float f) {
        this.mPointerView.setTranslationX(this.mPointerPos.x + f);
        this.mPointerView.setTranslationY(this.mPointerPos.y + 0.0f);
    }

    public final void onContainerClipUpdate() {
        if (this.mTopClip == 0 && this.mBottomClip == 0) {
            if (this.mIsClipping) {
                this.mIsClipping = false;
                TaskView taskView = this.mTaskView;
                if (taskView != null) {
                    taskView.setClipBounds(null);
                    this.mTaskView.setEnableSurfaceClipping(false);
                }
                this.mExpandedViewContainer.invalidateOutline();
                return;
            }
            return;
        }
        if (!this.mIsClipping) {
            this.mIsClipping = true;
            TaskView taskView2 = this.mTaskView;
            if (taskView2 != null) {
                taskView2.setEnableSurfaceClipping(true);
            }
        }
        this.mExpandedViewContainer.invalidateOutline();
        if (this.mTaskView != null) {
            this.mTaskView.setClipBounds(new Rect(0, this.mTopClip, this.mTaskView.getWidth(), this.mTaskView.getHeight() - this.mBottomClip));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mImeVisible = false;
        this.mNeedsNewHeight = false;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mManageButton = (AlphaOptimizedButton) LayoutInflater.from(getContext()).inflate(com.android.wm.shell.R.layout.bubble_manage_button, (ViewGroup) this, false);
        updateDimensions();
        View viewFindViewById = findViewById(com.android.wm.shell.R.id.pointer_view);
        this.mPointerView = viewFindViewById;
        this.mCurrentPointer = this.mTopPointer;
        viewFindViewById.setVisibility(4);
        setContentVisibility(false);
        this.mExpandedViewContainer.setOutlineProvider(new ViewOutlineProvider() { // from class: com.android.wm.shell.bubbles.BubbleExpandedView.5
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                BubbleExpandedView bubbleExpandedView = BubbleExpandedView.this;
                AnonymousClass1 anonymousClass1 = BubbleExpandedView.BOTTOM_CLIP_PROPERTY;
                bubbleExpandedView.getClass();
                int i = BubbleExpandedView.this.mTopClip;
                int width = view.getWidth();
                BubbleExpandedView.this.getClass();
                outline.setRoundRect(new Rect(0, i, width, view.getHeight() - BubbleExpandedView.this.mBottomClip), BubbleExpandedView.this.mCornerRadius);
            }
        });
        this.mExpandedViewContainer.setClipToOutline(true);
        this.mExpandedViewContainer.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        addView(this.mExpandedViewContainer);
        bringChildToFront(this.mManageButton);
        AlphaOptimizedButton alphaOptimizedButton = this.mManageButton;
        BubbleExpandedView$$ExternalSyntheticLambda2 bubbleExpandedView$$ExternalSyntheticLambda2 = new BubbleExpandedView$$ExternalSyntheticLambda2();
        bubbleExpandedView$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        alphaOptimizedButton.setOnClickListener(bubbleExpandedView$$ExternalSyntheticLambda2);
        applyThemeAttrs();
        setClipToPadding(false);
        BubbleExpandedView$$ExternalSyntheticLambda0 bubbleExpandedView$$ExternalSyntheticLambda0 = new BubbleExpandedView$$ExternalSyntheticLambda0();
        bubbleExpandedView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        setOnTouchListener(bubbleExpandedView$$ExternalSyntheticLambda0);
        setLayoutDirection(3);
    }

    public final void setAnimating(boolean z) {
        this.mIsAnimating = z;
        if (z) {
            return;
        }
        setContentVisibility(this.mIsContentVisible);
    }

    public final void setBackgroundAlpha(float f) {
        this.mPointerView.setAlpha(f);
        setAlpha(f);
    }

    public final void setContentAlpha(float f) {
        if (this.mIsOverflow) {
            this.mOverflowView.setAlpha(f);
            return;
        }
        TaskView taskView = this.mTaskView;
        if (taskView != null) {
            taskView.setAlpha(f);
        }
    }

    public final void setContentVisibility(boolean z) {
        this.mIsContentVisible = z;
        TaskView taskView = this.mTaskView;
        if (taskView == null || this.mIsAnimating) {
            return;
        }
        taskView.setAlpha(z ? 1.0f : 0.0f);
        this.mPointerView.setAlpha(z ? 1.0f : 0.0f);
    }

    public final void setPointerPosition(float f, boolean z, boolean z2) {
        boolean z3 = MenuPopupWindow$$ExternalSyntheticOutline0.m(((LinearLayout) this).mContext) == 1;
        boolean zShowBubblesVertically = this.mPositioner.showBubblesVertically();
        setPadding((int) ((zShowBubblesVertically && z) ? this.mPointerHeight - this.mPointerOverlap : 0.0f), (int) (zShowBubblesVertically ? 0.0f : this.mPointerHeight - this.mPointerOverlap), (int) ((!zShowBubblesVertically || z) ? 0.0f : this.mPointerHeight - this.mPointerOverlap), 0);
        float pointerPosition = this.mPositioner.getPointerPosition(f);
        if (this.mPositioner.showBubblesVertically()) {
            pointerPosition -= this.mPositioner.getExpandedViewY(this.mBubble, f);
        }
        BubbleExpandedView$$ExternalSyntheticLambda3 bubbleExpandedView$$ExternalSyntheticLambda3 = new BubbleExpandedView$$ExternalSyntheticLambda3();
        bubbleExpandedView$$ExternalSyntheticLambda3.f$0 = this;
        bubbleExpandedView$$ExternalSyntheticLambda3.f$1 = zShowBubblesVertically;
        bubbleExpandedView$$ExternalSyntheticLambda3.f$2 = z;
        bubbleExpandedView$$ExternalSyntheticLambda3.f$3 = pointerPosition;
        bubbleExpandedView$$ExternalSyntheticLambda3.f$4 = z3;
        bubbleExpandedView$$ExternalSyntheticLambda3.f$5 = z2;
        VarHandle.storeStoreFence();
        post(bubbleExpandedView$$ExternalSyntheticLambda3);
    }

    public final void setSurfaceZOrderedOnTop(boolean z) {
        TaskView taskView = this.mTaskView;
        if (taskView == null) {
            return;
        }
        taskView.setZOrderedOnTop(z, true);
    }

    public final ScreenCaptureInternal.ScreenshotHardwareBuffer snapshotActivitySurface() {
        if (!this.mIsOverflow) {
            TaskView taskView = this.mTaskView;
            if (taskView == null || taskView.getSurfaceControl() == null) {
                return null;
            }
            return ScreenCaptureInternal.captureLayers(this.mTaskView.getSurfaceControl(), new Rect(0, 0, this.mTaskView.getWidth(), this.mTaskView.getHeight()), 1.0f);
        }
        Picture picture = new Picture();
        BubbleOverflowContainerView bubbleOverflowContainerView = this.mOverflowView;
        bubbleOverflowContainerView.draw(picture.beginRecording(bubbleOverflowContainerView.getWidth(), this.mOverflowView.getHeight()));
        picture.endRecording();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(picture);
        return new ScreenCaptureInternal.ScreenshotHardwareBuffer(bitmapCreateBitmap.getHardwareBuffer(), bitmapCreateBitmap.getColorSpace(), false, false);
    }

    public final void updateDimensions() {
        Resources resources = getResources();
        updateFontSize();
        this.mPointerWidth = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_pointer_width);
        this.mPointerHeight = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_pointer_height);
        this.mPointerRadius = getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_pointer_radius);
        this.mPointerEffect = new CornerPathEffect(this.mPointerRadius);
        this.mPointerOverlap = getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.bubble_pointer_overlap);
        float f = this.mPointerWidth;
        float f2 = this.mPointerHeight;
        int i = TriangleShape.$r8$clinit;
        Path path = new Path();
        path.moveTo(0.0f, f2);
        path.lineTo(f, f2);
        path.lineTo(f / 2.0f, 0.0f);
        path.close();
        this.mTopPointer = new ShapeDrawable(new TriangleShape(path, f, f2));
        this.mLeftPointer = new ShapeDrawable(TriangleShape.createHorizontal(this.mPointerWidth, this.mPointerHeight, true));
        this.mRightPointer = new ShapeDrawable(TriangleShape.createHorizontal(this.mPointerWidth, this.mPointerHeight, false));
        updatePointerViewIfExists();
        updateManageButtonIfExists();
    }

    public final void updateFontSize() {
        float dimensionPixelSize = ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.timepicker_radial_picker_horizontal_margin);
        AlphaOptimizedButton alphaOptimizedButton = this.mManageButton;
        if (alphaOptimizedButton != null) {
            alphaOptimizedButton.setTextSize(0, dimensionPixelSize);
        }
        BubbleOverflowContainerView bubbleOverflowContainerView = this.mOverflowView;
        if (bubbleOverflowContainerView != null) {
            bubbleOverflowContainerView.updateFontSize();
        }
    }

    public final void updateHeight() {
        if (this.mExpandedViewContainerLocation == null) {
            return;
        }
        Bubble bubble = this.mBubble;
        if ((bubble == null || this.mTaskView == null) && !this.mIsOverflow) {
            return;
        }
        float expandedViewHeight = this.mPositioner.getExpandedViewHeight(bubble);
        int maxExpandedViewHeight = this.mPositioner.getMaxExpandedViewHeight(this.mIsOverflow);
        float fMin = expandedViewHeight == -1.0f ? maxExpandedViewHeight : Math.min(expandedViewHeight, maxExpandedViewHeight);
        this.mUsingMaxHeight = fMin == ((float) maxExpandedViewHeight);
        FrameLayout.LayoutParams layoutParams = this.mIsOverflow ? (FrameLayout.LayoutParams) this.mOverflowView.getLayoutParams() : (FrameLayout.LayoutParams) this.mTaskView.getLayoutParams();
        this.mNeedsNewHeight = ((float) layoutParams.height) != fMin;
        if (this.mImeVisible) {
            return;
        }
        layoutParams.height = (int) fMin;
        if (this.mIsOverflow) {
            this.mOverflowView.setLayoutParams(layoutParams);
        } else {
            this.mTaskView.setLayoutParams(layoutParams);
        }
        this.mNeedsNewHeight = false;
    }

    public final void updateLocale() {
        AlphaOptimizedButton alphaOptimizedButton = this.mManageButton;
        if (alphaOptimizedButton != null) {
            alphaOptimizedButton.setText(((LinearLayout) this).mContext.getString(com.android.wm.shell.R.string.manage_bubbles_text));
        }
        BubbleOverflowContainerView bubbleOverflowContainerView = this.mOverflowView;
        if (bubbleOverflowContainerView != null) {
            bubbleOverflowContainerView.updateLocale();
        }
    }

    public final void updateManageButtonIfExists() {
        AlphaOptimizedButton alphaOptimizedButton = this.mManageButton;
        if (alphaOptimizedButton == null) {
            return;
        }
        int visibility = alphaOptimizedButton.getVisibility();
        removeView(this.mManageButton);
        AlphaOptimizedButton alphaOptimizedButton2 = (AlphaOptimizedButton) LayoutInflater.from(new ContextThemeWrapper(getContext(), R.style.Theme.DeviceDefault.DayNight)).inflate(com.android.wm.shell.R.layout.bubble_manage_button, (ViewGroup) this, false);
        this.mManageButton = alphaOptimizedButton2;
        addView(alphaOptimizedButton2);
        TypefaceUtils$Companion.setTypeface$default(this.mManageButton, TypefaceUtils$FontFamily.GSF_LABEL_LARGE);
        this.mManageButton.setVisibility(visibility);
        AlphaOptimizedButton alphaOptimizedButton3 = this.mManageButton;
        BubbleExpandedView$$ExternalSyntheticLambda2 bubbleExpandedView$$ExternalSyntheticLambda2 = new BubbleExpandedView$$ExternalSyntheticLambda2();
        bubbleExpandedView$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        alphaOptimizedButton3.setOnClickListener(bubbleExpandedView$$ExternalSyntheticLambda2);
        BubbleExpandedView$$ExternalSyntheticLambda1 bubbleExpandedView$$ExternalSyntheticLambda1 = new BubbleExpandedView$$ExternalSyntheticLambda1(0);
        bubbleExpandedView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        post(bubbleExpandedView$$ExternalSyntheticLambda1);
    }

    public final void updatePointerViewIfExists() {
        View view = this.mPointerView;
        if (view == null) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        ShapeDrawable shapeDrawable = this.mCurrentPointer;
        if (shapeDrawable == this.mLeftPointer || shapeDrawable == this.mRightPointer) {
            layoutParams.width = this.mPointerHeight;
            layoutParams.height = this.mPointerWidth;
        } else {
            layoutParams.width = this.mPointerWidth;
            layoutParams.height = this.mPointerHeight;
        }
        shapeDrawable.setTint(this.mBackgroundColorFloating);
        Paint paint = this.mCurrentPointer.getPaint();
        paint.setColor(this.mBackgroundColorFloating);
        paint.setPathEffect(this.mPointerEffect);
        this.mPointerView.setLayoutParams(layoutParams);
        this.mPointerView.setBackground(this.mCurrentPointer);
    }

    public BubbleExpandedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BubbleExpandedView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public BubbleExpandedView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mTaskId = -1;
        this.mIsContentVisible = false;
        this.mIsAnimating = false;
        this.mPointerPos = new PointF();
        this.mCornerRadius = 0.0f;
        this.mTopClip = 0;
        this.mBottomClip = 0;
        this.mExpandedViewContainer = new FrameLayout(getContext());
    }
}
