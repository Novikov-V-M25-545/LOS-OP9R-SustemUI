package com.android.wm.shell.windowdecor.tiling;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.DeviceConfig;
import android.util.AttributeSet;
import android.util.Size;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.android.wm.shell.common.split.DividerHandleView;
import com.android.wm.shell.common.split.DividerRoundedCorner;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.windowdecor.DragDetector;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TilingDividerView extends FrameLayout implements View.OnTouchListener, DragDetector.MotionEventHandler {
    public final Rect backgroundRect;
    public DesktopTilingDividerWindowManager callback;
    public boolean canResize;
    public DividerRoundedCorner corners;
    public final Rect dividerBounds;
    public DragDetector dragDetector;
    public DividerHandleView handle;
    public int handleRegionHeight;
    public IntRange handleY;
    public int lastAcceptedPos;
    public boolean moving;
    public final Paint paint;
    public boolean resized;
    public int startPos;
    public int touchElevation;

    public TilingDividerView(Context context) {
        super(context);
        this.paint = new Paint();
        this.backgroundRect = new Rect();
        this.handleY = new IntRange(0, 0, 1);
        this.dividerBounds = new Rect();
    }

    public final int getDividerColor() {
        return getContext().getResources().getColor(R.color.customColorShadeInactive, getContext().getTheme());
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    @Override // com.android.wm.shell.windowdecor.DragDetector.MotionEventHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean handleMotionEvent(android.view.View r24, android.view.MotionEvent r25) {
        /*
            Method dump skipped, instruction units count: 741
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.tiling.TilingDividerView.handleMotionEvent(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(this.backgroundRect, this.paint);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.handle = (DividerHandleView) requireViewById(com.android.wm.shell.R.id.docked_divider_handle);
        this.corners = (DividerRoundedCorner) requireViewById(com.android.wm.shell.R.id.docked_divider_rounded_corner);
        this.touchElevation = getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.docked_stack_divider_lift_elevation);
        setOnTouchListener(this);
        setWillNotDraw(false);
        this.paint.setColor(getDividerColor());
        this.paint.setAntiAlias(true);
        this.paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        if (!DeviceConfig.getBoolean("systemui", "cursor_hover_states_enabled", false)) {
            return false;
        }
        if (motionEvent.getAction() == 9) {
            setHovering();
            return true;
        }
        if (motionEvent.getAction() != 10) {
            return false;
        }
        releaseHovering();
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.split_divider_bar_width);
            int width = (getWidth() - dimensionPixelSize) / 2;
            int height = getHeight();
            this.backgroundRect.set(width, 0, dimensionPixelSize + width, height);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        int y = (int) motionEvent.getY();
        IntRange intRange = this.handleY;
        return (y > intRange.last || intRange.first > y) ? PointerIcon.getSystemIcon(getContext(), 1000) : PointerIcon.getSystemIcon(getContext(), 1014);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        DragDetector dragDetector = this.dragDetector;
        if (dragDetector == null) {
            dragDetector = null;
        }
        return dragDetector.onMotionEvent(view, motionEvent);
    }

    public final void releaseHovering() {
        DividerHandleView dividerHandleView = this.handle;
        if (dividerHandleView == null) {
            dividerHandleView = null;
        }
        dividerHandleView.setHovering(false);
        DividerHandleView dividerHandleView2 = this.handle;
        (dividerHandleView2 != null ? dividerHandleView2 : null).animate().setInterpolator(Interpolators.FAST_OUT_SLOW_IN).setDuration(200L).translationZ(0.0f).start();
    }

    public final void setHovering() {
        DividerHandleView dividerHandleView = this.handle;
        if (dividerHandleView == null) {
            dividerHandleView = null;
        }
        dividerHandleView.setHovering(true);
        DividerHandleView dividerHandleView2 = this.handle;
        (dividerHandleView2 != null ? dividerHandleView2 : null).animate().setInterpolator(Interpolators.TOUCH_RESPONSE).setDuration(150L).translationZ(this.touchElevation).start();
    }

    public final void setup(DesktopTilingDividerWindowManager desktopTilingDividerWindowManager, Rect rect, Size size, boolean z) {
        this.callback = desktopTilingDividerWindowManager;
        this.dividerBounds.set(rect);
        this.paint.setColor(getDividerColor());
        DividerHandleView dividerHandleView = this.handle;
        if (dividerHandleView == null) {
            dividerHandleView = null;
        }
        dividerHandleView.mIsLeftRightSplit = true;
        dividerHandleView.updateDimens();
        DividerHandleView dividerHandleView2 = this.handle;
        if (dividerHandleView2 == null) {
            dividerHandleView2 = null;
        }
        dividerHandleView2.mPaint.setColor(getResources().getColor(z ? com.android.wm.shell.R.color.tiling_handle_background_dark : com.android.wm.shell.R.color.tiling_handle_background_light, null));
        DividerHandleView dividerHandleView3 = this.handle;
        if (dividerHandleView3 == null) {
            dividerHandleView3 = null;
        }
        dividerHandleView3.setAlpha(0.9f);
        DividerRoundedCorner dividerRoundedCorner = this.corners;
        (dividerRoundedCorner == null ? null : dividerRoundedCorner).mIsLeftRightSplit = true;
        (dividerRoundedCorner == null ? null : dividerRoundedCorner).mRadiusResourceId = com.android.wm.shell.R.dimen.desktop_windowing_freeform_rounded_corner_radius;
        (dividerRoundedCorner != null ? dividerRoundedCorner : null).mDividerBarBackground.setColor(this.paint.getColor());
        this.handleRegionHeight = size.getHeight();
        size.getWidth();
        int iHeight = this.dividerBounds.height();
        int i = this.handleRegionHeight;
        int i2 = (iHeight - i) / 2;
        this.handleY = new IntRange(i2, i + i2, 1);
        this.dragDetector = new DragDetector(this, 0L, ViewConfiguration.get(((FrameLayout) this).mContext).getScaledTouchSlop());
    }

    public TilingDividerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.paint = new Paint();
        this.backgroundRect = new Rect();
        this.handleY = new IntRange(0, 0, 1);
        this.dividerBounds = new Rect();
    }

    public TilingDividerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.paint = new Paint();
        this.backgroundRect = new Rect();
        this.handleY = new IntRange(0, 0, 1);
        this.dividerBounds = new Rect();
    }

    public TilingDividerView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.paint = new Paint();
        this.backgroundRect = new Rect();
        this.handleY = new IntRange(0, 0, 1);
        this.dividerBounds = new Rect();
    }

    public static /* synthetic */ void getHandleY$annotations() {
    }
}
