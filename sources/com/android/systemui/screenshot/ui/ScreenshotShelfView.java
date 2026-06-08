package com.android.systemui.screenshot.ui;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.DisplayCutout;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.systemui.screenshot.FloatingWindowUtil;
import com.android.systemui.screenshot.ScreenshotShelfViewProxy$$ExternalSyntheticLambda1;
import com.android.systemui.screenshot.ui.binder.ScreenshotShelfViewBinder$$ExternalSyntheticLambda0;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotShelfView extends FrameLayout {
    public View actionsContainer;
    public View actionsContainerBackground;
    public final DisplayMetrics displayMetrics;
    public final GestureDetector gestureDetector;
    public ScreenshotShelfViewBinder$$ExternalSyntheticLambda0 onTouchInterceptListener;
    public ImageView screenshotPreview;
    public ViewGroup screenshotStatic;
    public final Rect tmpRect;
    public ScreenshotShelfViewProxy$$ExternalSyntheticLambda1 userInteractionCallback;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ui.ScreenshotShelfView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnTouchListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ScreenshotShelfView this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            switch (this.$r8$classId) {
                case 0:
                    ScreenshotShelfViewProxy$$ExternalSyntheticLambda1 screenshotShelfViewProxy$$ExternalSyntheticLambda1 = this.this$0.userInteractionCallback;
                    if (screenshotShelfViewProxy$$ExternalSyntheticLambda1 != null) {
                        screenshotShelfViewProxy$$ExternalSyntheticLambda1.invoke();
                    }
                    ScreenshotShelfViewBinder$$ExternalSyntheticLambda0 screenshotShelfViewBinder$$ExternalSyntheticLambda0 = this.this$0.onTouchInterceptListener;
                    if (screenshotShelfViewBinder$$ExternalSyntheticLambda0 != null) {
                        return ((Boolean) screenshotShelfViewBinder$$ExternalSyntheticLambda0.invoke(motionEvent)).booleanValue();
                    }
                    return false;
                default:
                    ScreenshotShelfViewProxy$$ExternalSyntheticLambda1 screenshotShelfViewProxy$$ExternalSyntheticLambda12 = this.this$0.userInteractionCallback;
                    if (screenshotShelfViewProxy$$ExternalSyntheticLambda12 == null) {
                        return false;
                    }
                    screenshotShelfViewProxy$$ExternalSyntheticLambda12.invoke();
                    return false;
            }
        }
    }

    public /* synthetic */ ScreenshotShelfView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public static int max(int i, int i2, int... iArr) {
        if (i <= i2) {
            i = i2;
        }
        for (int i3 : iArr) {
            if (i3 > i) {
                i = i3;
            }
        }
        return i;
    }

    public final void addInsetView(Region region, View view, int i) {
        view.getBoundsOnScreen(this.tmpRect);
        this.tmpRect.inset(i, i);
        region.op(this.tmpRect, Region.Op.UNION);
    }

    public final Region getTouchRegion(WindowInsets windowInsets) {
        Region region = new Region();
        int iDpToPx = (int) FloatingWindowUtil.dpToPx(this.displayMetrics, -12.0f);
        ImageView imageView = this.screenshotPreview;
        if (imageView == null) {
            imageView = null;
        }
        addInsetView(region, imageView, iDpToPx);
        View view = this.actionsContainerBackground;
        addInsetView(region, view != null ? view : null, iDpToPx);
        View viewFindViewById = findViewById(R.id.screenshot_message_container);
        if (viewFindViewById != null) {
            addInsetView(region, viewFindViewById, iDpToPx);
        }
        if (getResources().getInteger(android.R.integer.config_notificationsBatteryMediumARGB) == 2) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemGestures());
            Rect rect = new Rect(0, 0, insets.left, this.displayMetrics.heightPixels);
            Region.Op op = Region.Op.UNION;
            region.op(rect, op);
            DisplayMetrics displayMetrics = this.displayMetrics;
            int i = displayMetrics.widthPixels;
            rect.set(i - insets.right, 0, i, displayMetrics.heightPixels);
            region.op(rect, op);
        }
        return region;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i = 1;
        setFocusableInTouchMode(true);
        this.screenshotPreview = (ImageView) requireViewById(R.id.screenshot_preview);
        this.screenshotStatic = (ViewGroup) requireViewById(R.id.screenshot_static);
        this.actionsContainerBackground = requireViewById(R.id.actions_container_background);
        View viewRequireViewById = requireViewById(R.id.actions_container);
        this.actionsContainer = viewRequireViewById;
        if (viewRequireViewById == null) {
            viewRequireViewById = null;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        viewRequireViewById.setOnTouchListener(anonymousClass1);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        ScreenshotShelfViewProxy$$ExternalSyntheticLambda1 screenshotShelfViewProxy$$ExternalSyntheticLambda1 = this.userInteractionCallback;
        if (screenshotShelfViewProxy$$ExternalSyntheticLambda1 != null) {
            screenshotShelfViewProxy$$ExternalSyntheticLambda1.invoke();
        }
        return super.onInterceptHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ScreenshotShelfViewBinder$$ExternalSyntheticLambda0 screenshotShelfViewBinder$$ExternalSyntheticLambda0;
        ScreenshotShelfViewProxy$$ExternalSyntheticLambda1 screenshotShelfViewProxy$$ExternalSyntheticLambda1 = this.userInteractionCallback;
        if (screenshotShelfViewProxy$$ExternalSyntheticLambda1 != null) {
            screenshotShelfViewProxy$$ExternalSyntheticLambda1.invoke();
        }
        if (motionEvent.getActionMasked() == 0 && (screenshotShelfViewBinder$$ExternalSyntheticLambda0 = this.onTouchInterceptListener) != null) {
            screenshotShelfViewBinder$$ExternalSyntheticLambda0.invoke(motionEvent);
        }
        return this.gestureDetector.onTouchEvent(motionEvent);
    }

    public final void updateInsets(WindowInsets windowInsets) {
        boolean z = ((FrameLayout) this).mContext.getResources().getConfiguration().orientation == 1;
        DisplayCutout displayCutout = windowInsets.getDisplayCutout();
        Insets insets = windowInsets.getInsets(WindowInsets.Type.navigationBars());
        int dimensionPixelOffset = ((FrameLayout) this).mContext.getResources().getDimensionPixelOffset(R.dimen.screenshot_shelf_vertical_margin);
        int dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(R.dimen.overlay_action_container_minimum_edge_spacing);
        if (displayCutout == null) {
            ViewGroup viewGroup = this.screenshotStatic;
            (viewGroup != null ? viewGroup : null).setPadding(insets.left, insets.top, insets.right, insets.bottom);
            return;
        }
        Insets waterfallInsets = displayCutout.getWaterfallInsets();
        if (z) {
            ViewGroup viewGroup2 = this.screenshotStatic;
            (viewGroup2 != null ? viewGroup2 : null).setPadding(waterfallInsets.left, max(displayCutout.getSafeInsetTop(), waterfallInsets.top, new int[0]), waterfallInsets.right, max(insets.bottom + dimensionPixelOffset, displayCutout.getSafeInsetBottom() + dimensionPixelOffset, waterfallInsets.bottom + dimensionPixelOffset, dimensionPixelOffset2));
        } else {
            ViewGroup viewGroup3 = this.screenshotStatic;
            (viewGroup3 != null ? viewGroup3 : null).setPadding(max(displayCutout.getSafeInsetLeft(), waterfallInsets.left, insets.left), waterfallInsets.top, max(displayCutout.getSafeInsetRight(), waterfallInsets.right, insets.right), max(insets.bottom + dimensionPixelOffset, waterfallInsets.bottom + dimensionPixelOffset, dimensionPixelOffset2));
        }
    }

    public ScreenshotShelfView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.displayMetrics = context.getResources().getDisplayMetrics();
        this.tmpRect = new Rect();
        GestureDetector gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.screenshot.ui.ScreenshotShelfView$gestureDetector$1
            /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final boolean onScroll(android.view.MotionEvent r2, android.view.MotionEvent r3, float r4, float r5) {
                /*
                    r1 = this;
                    com.android.systemui.screenshot.ui.ScreenshotShelfView r2 = r1.this$0
                    android.view.View r5 = r2.actionsContainer
                    r0 = 0
                    if (r5 != 0) goto L8
                    r5 = r0
                L8:
                    android.graphics.Rect r2 = r2.tmpRect
                    r5.getBoundsOnScreen(r2)
                    com.android.systemui.screenshot.ui.ScreenshotShelfView r2 = r1.this$0
                    android.graphics.Rect r2 = r2.tmpRect
                    float r5 = r3.getRawX()
                    int r5 = (int) r5
                    float r3 = r3.getRawY()
                    int r3 = (int) r3
                    boolean r2 = r2.contains(r5, r3)
                    r3 = 1
                    if (r2 == 0) goto L33
                    com.android.systemui.screenshot.ui.ScreenshotShelfView r1 = r1.this$0
                    android.view.View r1 = r1.actionsContainer
                    if (r1 != 0) goto L29
                    goto L2a
                L29:
                    r0 = r1
                L2a:
                    int r1 = (int) r4
                    boolean r1 = r0.canScrollHorizontally(r1)
                    if (r1 == 0) goto L33
                    r1 = r3
                    goto L34
                L33:
                    r1 = 0
                L34:
                    r1 = r1 ^ r3
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ui.ScreenshotShelfView$gestureDetector$1.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
            }
        });
        this.gestureDetector = gestureDetector;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        setOnTouchListener(anonymousClass1);
        gestureDetector.setIsLongpressEnabled(false);
        setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.systemui.screenshot.ui.ScreenshotShelfView.2
            @Override // android.view.View.AccessibilityDelegate
            public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
                ScreenshotShelfViewProxy$$ExternalSyntheticLambda1 screenshotShelfViewProxy$$ExternalSyntheticLambda1 = ScreenshotShelfView.this.userInteractionCallback;
                if (screenshotShelfViewProxy$$ExternalSyntheticLambda1 != null) {
                    screenshotShelfViewProxy$$ExternalSyntheticLambda1.invoke();
                }
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
        });
    }
}
