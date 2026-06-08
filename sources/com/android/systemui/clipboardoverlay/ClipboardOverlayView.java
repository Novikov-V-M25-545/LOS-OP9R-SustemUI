package com.android.systemui.clipboardoverlay;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Icon;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.systemui.screenshot.DraggableConstraintLayout$2;
import com.android.systemui.screenshot.DraggableConstraintLayout$SwipeDismissCallbacks;
import com.android.systemui.screenshot.DraggableConstraintLayout$SwipeDismissHandler;
import com.android.systemui.screenshot.DraggableConstraintLayout$SwipeDismissHandler.SwipeDismissGestureListener;
import com.android.systemui.screenshot.FloatingWindowUtil;
import com.android.systemui.screenshot.ui.binder.ActionButtonViewBinder;
import com.android.systemui.screenshot.ui.viewmodel.ActionButtonAppearance;
import com.android.systemui.screenshot.ui.viewmodel.ActionButtonViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class ClipboardOverlayView extends ConstraintLayout implements ViewTreeObserver.OnComputeInternalInsetsListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ActionButtonViewBinder mActionButtonViewBinder;
    public final ArrayList mActionChips;
    public LinearLayout mActionContainer;
    public View mActionContainerBackground;
    public View mActionsContainer;
    public DraggableConstraintLayout$SwipeDismissCallbacks mCallbacks;
    public ClipboardOverlayController mClipboardCallbacks;
    public View mClipboardPreview;
    public final DisplayMetrics mDisplayMetrics;
    public final DisplayMetrics mDisplayMetrics$1;
    public TextView mHiddenPreview;
    public ImageView mImagePreview;
    public View mIndicationContainer;
    public LinearLayout mMinimizedPreview;
    public View mPreviewBorder;
    public View mRemoteCopyChip;
    public View mShareChip;
    public final GestureDetector mSwipeDetector;
    public final DraggableConstraintLayout$SwipeDismissHandler mSwipeDismissHandler;
    public TextView mTextPreview;

    /* JADX INFO: renamed from: com.android.systemui.clipboardoverlay.ClipboardOverlayView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function0 {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ClipboardOverlayView this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            switch (this.$r8$classId) {
                case 0:
                    ClipboardOverlayController clipboardOverlayController = this.this$0.mClipboardCallbacks;
                    if (clipboardOverlayController != null) {
                        clipboardOverlayController.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_REMOTE_COPY_TAPPED, clipboardOverlayController.mIntentCreator.getRemoteCopyIntent(clipboardOverlayController.mClipboardModel.clipData, clipboardOverlayController.mContext));
                    }
                    break;
                default:
                    ClipboardOverlayController clipboardOverlayController2 = this.this$0.mClipboardCallbacks;
                    if (clipboardOverlayController2 != null) {
                        Intent shareIntent = clipboardOverlayController2.mIntentCreator.getShareIntent(clipboardOverlayController2.mClipboardModel.clipData, clipboardOverlayController2.mContext);
                        int iOrdinal = clipboardOverlayController2.mClipboardModel.type.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                clipboardOverlayController2.finishWithSharedTransition(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_SHARE_TAPPED, shareIntent);
                                break;
                            } else if (iOrdinal != 2) {
                            }
                        }
                        clipboardOverlayController2.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_SHARE_TAPPED, shareIntent);
                    }
                    break;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.clipboardoverlay.ClipboardOverlayView$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ ClipboardOverlayView this$0;

        public /* synthetic */ AnonymousClass3(ClipboardOverlayView clipboardOverlayView, int i) {
            this.$r8$classId = i;
            this.this$0 = clipboardOverlayView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    super.onAnimationEnd(animator);
                    this.this$0.mMinimizedPreview.setVisibility(8);
                    this.this$0.mMinimizedPreview.setAlpha(1.0f);
                    break;
                default:
                    super.onAnimationEnd(animator);
                    this.this$0.setAlpha(1.0f);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.clipboardoverlay.ClipboardOverlayView$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements Function0 {
        public /* synthetic */ RemoteAction val$action;
        public /* synthetic */ ClipboardOverlayController$$ExternalSyntheticLambda1 val$onFinish;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            try {
                this.val$action.getActionIntent().send();
                this.val$onFinish.run();
                return null;
            } catch (PendingIntent.CanceledException unused) {
                Log.e("ClipboardView", "Failed to send intent");
                return null;
            }
        }
    }

    public ClipboardOverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.mDisplayMetrics$1 = displayMetrics;
        ((ViewGroup) this).mContext.getDisplay().getRealMetrics(displayMetrics);
        Context context2 = ((ViewGroup) this).mContext;
        DraggableConstraintLayout$SwipeDismissHandler draggableConstraintLayout$SwipeDismissHandler = new DraggableConstraintLayout$SwipeDismissHandler();
        draggableConstraintLayout$SwipeDismissHandler.this$0 = this;
        draggableConstraintLayout$SwipeDismissHandler.mView = this;
        draggableConstraintLayout$SwipeDismissHandler.mGestureDetector = new GestureDetector(context2, draggableConstraintLayout$SwipeDismissHandler.new SwipeDismissGestureListener());
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        draggableConstraintLayout$SwipeDismissHandler.mDisplayMetrics = displayMetrics2;
        context2.getDisplay().getRealMetrics(displayMetrics2);
        VarHandle.storeStoreFence();
        this.mSwipeDismissHandler = draggableConstraintLayout$SwipeDismissHandler;
        setOnTouchListener(draggableConstraintLayout$SwipeDismissHandler);
        GestureDetector gestureDetector = new GestureDetector(((ViewGroup) this).mContext, new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.screenshot.DraggableConstraintLayout$1
            public final Rect mActionsRect = new Rect();

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                this.this$0.mActionsContainer.getBoundsOnScreen(this.mActionsRect);
                return (this.mActionsRect.contains((int) motionEvent2.getRawX(), (int) motionEvent2.getRawY()) && this.this$0.mActionsContainer.canScrollHorizontally((int) f)) ? false : true;
            }
        });
        this.mSwipeDetector = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        this.mCallbacks = new DraggableConstraintLayout$2();
        this.mActionChips = new ArrayList();
        this.mActionButtonViewBinder = new ActionButtonViewBinder();
        DisplayMetrics displayMetrics3 = new DisplayMetrics();
        this.mDisplayMetrics = displayMetrics3;
        ((ViewGroup) this).mContext.getDisplay().getRealMetrics(displayMetrics3);
    }

    public static boolean fitsInView(CharSequence charSequence, TextView textView, Paint paint, float f) {
        paint.setTextSize(f);
        return paint.measureText(charSequence.toString()) < ((float) ((textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight()));
    }

    public static void updateTextSize(TextView textView, CharSequence charSequence) {
        Paint paint = new Paint(textView.getPaint());
        Resources resources = textView.getResources();
        float dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.clipboard_overlay_min_font);
        float dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.clipboard_overlay_max_font);
        if (charSequence.toString().split("\\s+", 2).length != 1 || !fitsInView(charSequence, textView, paint, dimensionPixelSize)) {
            textView.setAutoSizeTextTypeUniformWithConfiguration((int) dimensionPixelSize, (int) dimensionPixelSize2, 4, 0);
            textView.setGravity(8388627);
            return;
        }
        while (true) {
            float f = 4.0f + dimensionPixelSize;
            if (f >= dimensionPixelSize2 || !fitsInView(charSequence, textView, paint, f)) {
                break;
            } else {
                dimensionPixelSize = f;
            }
        }
        textView.setAutoSizeTextTypeWithDefaults(0);
        textView.setGravity(17);
        textView.setTextSize(0, (int) dimensionPixelSize);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnComputeInternalInsetsListener(this);
    }

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        Region region = new Region();
        Rect rect = new Rect();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0) {
                childAt.getGlobalVisibleRect(rect);
                rect.inset((int) FloatingWindowUtil.dpToPx(this.mDisplayMetrics$1, -12.0f), (int) FloatingWindowUtil.dpToPx(this.mDisplayMetrics$1, -12.0f));
                region.op(rect, Region.Op.UNION);
            }
        }
        internalInsetsInfo.setTouchableInsets(3);
        internalInsetsInfo.touchableRegion.set(region);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        this.mActionContainerBackground = requireViewById(R.id.actions_container_background);
        this.mActionContainer = (LinearLayout) requireViewById(R.id.actions);
        this.mClipboardPreview = requireViewById(R.id.clipboard_preview);
        this.mPreviewBorder = requireViewById(R.id.preview_border);
        this.mImagePreview = (ImageView) requireViewById(R.id.image_preview);
        this.mTextPreview = (TextView) requireViewById(R.id.text_preview);
        this.mHiddenPreview = (TextView) requireViewById(R.id.hidden_preview);
        this.mMinimizedPreview = (LinearLayout) requireViewById(R.id.minimized_preview);
        this.mShareChip = requireViewById(R.id.share_chip);
        this.mRemoteCopyChip = requireViewById(R.id.remote_copy_chip);
        View viewRequireViewById = requireViewById(R.id.indication_container);
        this.mIndicationContainer = viewRequireViewById;
        ActionButtonViewBinder actionButtonViewBinder = this.mActionButtonViewBinder;
        View view = this.mRemoteCopyChip;
        ActionButtonAppearance actionButtonAppearance = new ActionButtonAppearance(Icon.createWithResource(((ViewGroup) this).mContext, R.drawable.ic_baseline_devices_24).loadDrawable(((ViewGroup) this).mContext), null, ((ViewGroup) this).mContext.getString(R.string.clipboard_send_nearby_description), true);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        int i = ActionButtonViewModel.nextId;
        ActionButtonViewModel.nextId = i + 1;
        ActionButtonViewModel actionButtonViewModel = new ActionButtonViewModel();
        actionButtonViewModel.appearance = actionButtonAppearance;
        actionButtonViewModel.id = i;
        actionButtonViewModel.onClicked = anonymousClass1;
        VarHandle.storeStoreFence();
        actionButtonViewBinder.getClass();
        ActionButtonViewBinder.bind(view, actionButtonViewModel);
        ActionButtonViewBinder actionButtonViewBinder2 = this.mActionButtonViewBinder;
        View view2 = this.mShareChip;
        ActionButtonAppearance actionButtonAppearance2 = new ActionButtonAppearance(Icon.createWithResource(((ViewGroup) this).mContext, R.drawable.ic_screenshot_share).loadDrawable(((ViewGroup) this).mContext), null, ((ViewGroup) this).mContext.getString(android.R.string.sms_control_yes), true);
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        int i2 = ActionButtonViewModel.nextId;
        ActionButtonViewModel.nextId = i2 + 1;
        ActionButtonViewModel actionButtonViewModel2 = new ActionButtonViewModel();
        actionButtonViewModel2.appearance = actionButtonAppearance2;
        actionButtonViewModel2.id = i2;
        actionButtonViewModel2.onClicked = anonymousClass12;
        VarHandle.storeStoreFence();
        actionButtonViewBinder2.getClass();
        ActionButtonViewBinder.bind(view2, actionButtonViewModel2);
        ViewTreeObserver viewTreeObserver = this.mTextPreview.getViewTreeObserver();
        ClipboardOverlayView$$ExternalSyntheticLambda0 clipboardOverlayView$$ExternalSyntheticLambda0 = new ClipboardOverlayView$$ExternalSyntheticLambda0();
        clipboardOverlayView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnPreDrawListener(clipboardOverlayView$$ExternalSyntheticLambda0);
        onFinishInflate$com$android$systemui$screenshot$DraggableConstraintLayout();
    }

    public final void onFinishInflate$com$android$systemui$screenshot$DraggableConstraintLayout() {
        this.mActionsContainer = findViewById(R.id.actions_container);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        this.mCallbacks.onInteraction();
        return super.onInterceptHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.mSwipeDismissHandler.onTouch(this, motionEvent);
        }
        return this.mSwipeDetector.onTouchEvent(motionEvent);
    }

    public final void setActionChip(RemoteAction remoteAction, ClipboardOverlayController$$ExternalSyntheticLambda1 clipboardOverlayController$$ExternalSyntheticLambda1) {
        this.mActionContainerBackground.setVisibility(0);
        View viewInflate = LayoutInflater.from(((ViewGroup) this).mContext).inflate(R.layout.shelf_action_chip, (ViewGroup) this.mActionContainer, false);
        ActionButtonViewBinder actionButtonViewBinder = this.mActionButtonViewBinder;
        ActionButtonAppearance actionButtonAppearance = new ActionButtonAppearance(remoteAction.getIcon().loadDrawable(((ViewGroup) this).mContext), remoteAction.getTitle(), remoteAction.getTitle(), false);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.val$action = remoteAction;
        anonymousClass5.val$onFinish = clipboardOverlayController$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        int i = ActionButtonViewModel.nextId;
        ActionButtonViewModel.nextId = i + 1;
        ActionButtonViewModel actionButtonViewModel = new ActionButtonViewModel();
        actionButtonViewModel.appearance = actionButtonAppearance;
        actionButtonViewModel.id = i;
        actionButtonViewModel.onClicked = anonymousClass5;
        VarHandle.storeStoreFence();
        actionButtonViewBinder.getClass();
        ActionButtonViewBinder.bind(viewInflate, actionButtonViewModel);
        this.mActionContainer.addView(viewInflate);
        this.mActionChips.add(viewInflate);
    }

    public final void setEditAccessibilityAction(boolean z) {
        if (z) {
            ViewCompat.replaceAccessibilityAction(this.mClipboardPreview, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, ((ViewGroup) this).mContext.getString(R.string.clipboard_edit), null);
        } else {
            ViewCompat.replaceAccessibilityAction(this.mClipboardPreview, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, null, null);
        }
    }

    public final void setInsets(WindowInsets windowInsets, int i) {
        Rect rect;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        DisplayCutout displayCutout = windowInsets.getDisplayCutout();
        Insets insets = windowInsets.getInsets(WindowInsets.Type.navigationBars());
        Insets insets2 = windowInsets.getInsets(WindowInsets.Type.ime());
        if (displayCutout == null) {
            rect = new Rect(0, 0, 0, Math.max(insets2.bottom, insets.bottom));
        } else {
            Insets waterfallInsets = displayCutout.getWaterfallInsets();
            rect = i == 1 ? new Rect(waterfallInsets.left, Math.max(displayCutout.getSafeInsetTop(), waterfallInsets.top), waterfallInsets.right, Math.max(insets2.bottom, Math.max(displayCutout.getSafeInsetBottom(), Math.max(insets.bottom, waterfallInsets.bottom)))) : new Rect(waterfallInsets.left, waterfallInsets.top, waterfallInsets.right, Math.max(insets2.bottom, Math.max(insets.bottom, waterfallInsets.bottom)));
        }
        layoutParams.setMargins(rect.left, rect.top, rect.right, rect.bottom);
        setLayoutParams(layoutParams);
        requestLayout();
    }

    public final void setMinimized(boolean z) {
        if (!z) {
            this.mMinimizedPreview.setVisibility(8);
            this.mClipboardPreview.setVisibility(0);
            this.mPreviewBorder.setVisibility(0);
            this.mActionContainer.setVisibility(0);
            return;
        }
        this.mMinimizedPreview.setVisibility(0);
        this.mClipboardPreview.setVisibility(8);
        this.mPreviewBorder.setVisibility(8);
        this.mActionContainer.setVisibility(8);
        this.mActionContainerBackground.setVisibility(8);
    }

    public final void showDefaultTextPreview() {
        showTextPreview(((ViewGroup) this).mContext.getString(R.string.clipboard_overlay_text_copied), false);
    }

    public final void showImagePreview(Bitmap bitmap) {
        if (bitmap == null) {
            this.mHiddenPreview.setText(((ViewGroup) this).mContext.getString(R.string.clipboard_text_hidden));
            showSinglePreview(this.mHiddenPreview);
        } else {
            this.mImagePreview.setImageBitmap(bitmap);
            showSinglePreview(this.mImagePreview);
        }
    }

    public final void showSinglePreview(View view) {
        this.mTextPreview.setVisibility(8);
        this.mImagePreview.setVisibility(8);
        this.mHiddenPreview.setVisibility(8);
        this.mMinimizedPreview.setVisibility(8);
        view.setVisibility(0);
    }

    public final void showTextPreview(CharSequence charSequence, boolean z) {
        TextView textView = z ? this.mHiddenPreview : this.mTextPreview;
        showSinglePreview(textView);
        String str = (String) charSequence;
        textView.setText(str.subSequence(0, Math.min(500, str.length())));
        updateTextSize(textView, str);
        ClipboardOverlayView$$ExternalSyntheticLambda10 clipboardOverlayView$$ExternalSyntheticLambda10 = new ClipboardOverlayView$$ExternalSyntheticLambda10();
        clipboardOverlayView$$ExternalSyntheticLambda10.f$0 = str;
        clipboardOverlayView$$ExternalSyntheticLambda10.f$1 = textView;
        VarHandle.storeStoreFence();
        textView.addOnLayoutChangeListener(clipboardOverlayView$$ExternalSyntheticLambda10);
    }

    public ClipboardOverlayView(Context context) {
        this(context, null);
    }

    public ClipboardOverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
