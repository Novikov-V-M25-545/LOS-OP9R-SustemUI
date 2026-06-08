package com.android.wm.shell.bubbles;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.DotRenderer;
import com.android.launcher3.icons.GraphicsUtils;
import com.android.launcher3.icons.GraphicsUtils$sOnNewBitmapRunnable$1;
import com.android.launcher3.icons.IconNormalizer;
import com.android.launcher3.icons.ShadowGenerator;
import com.android.launcher3.icons.ShadowGenerator$Builder$$ExternalSyntheticLambda0;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;
import java.util.EnumSet;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class BadgedImageView extends ConstraintLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public float mAnimatingToDotScale;
    public final ImageView mAppIcon;
    public boolean mBadgeOnLeft;
    public BubbleViewProvider mBubble;
    public final ImageView mBubbleIcon;
    public int mDotColor;
    public boolean mDotIsAnimating;
    public DotRenderer mDotRenderer;
    public float mDotScale;
    public final EnumSet mDotSuppressionFlags;
    public final DotRenderer.DrawParams mDrawParams;
    public BubblePositioner mPositioner;
    public final Rect mTempBounds;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class SuppressionFlag {
        public static final /* synthetic */ SuppressionFlag[] $VALUES;
        public static final SuppressionFlag BEHIND_STACK;
        public static final SuppressionFlag FLYOUT_VISIBLE;

        static {
            SuppressionFlag suppressionFlag = new SuppressionFlag("FLYOUT_VISIBLE", 0);
            FLYOUT_VISIBLE = suppressionFlag;
            SuppressionFlag suppressionFlag2 = new SuppressionFlag("BEHIND_STACK", 1);
            BEHIND_STACK = suppressionFlag2;
            $VALUES = new SuppressionFlag[]{suppressionFlag, suppressionFlag2};
        }

        public static SuppressionFlag valueOf(String str) {
            return (SuppressionFlag) Enum.valueOf(SuppressionFlag.class, str);
        }

        public static SuppressionFlag[] values() {
            return (SuppressionFlag[]) $VALUES.clone();
        }
    }

    public BadgedImageView(Context context) {
        this(context, null);
    }

    public final void animateDotScale(float f, Runnable runnable) {
        this.mDotIsAnimating = true;
        if (this.mAnimatingToDotScale == f || !shouldDrawDot()) {
            this.mDotIsAnimating = false;
            return;
        }
        this.mAnimatingToDotScale = f;
        boolean z = f > 0.0f;
        clearAnimation();
        ViewPropertyAnimator interpolator = animate().setDuration(200L).setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        BadgedImageView$$ExternalSyntheticLambda0 badgedImageView$$ExternalSyntheticLambda0 = new BadgedImageView$$ExternalSyntheticLambda0();
        badgedImageView$$ExternalSyntheticLambda0.f$0 = this;
        badgedImageView$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        ViewPropertyAnimator updateListener = interpolator.setUpdateListener(badgedImageView$$ExternalSyntheticLambda0);
        BadgedImageView$$ExternalSyntheticLambda1 badgedImageView$$ExternalSyntheticLambda1 = new BadgedImageView$$ExternalSyntheticLambda1();
        badgedImageView$$ExternalSyntheticLambda1.f$0 = this;
        badgedImageView$$ExternalSyntheticLambda1.f$1 = z;
        badgedImageView$$ExternalSyntheticLambda1.f$2 = runnable;
        VarHandle.storeStoreFence();
        updateListener.withEndAction(badgedImageView$$ExternalSyntheticLambda1).start();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (shouldDrawDot()) {
            getDrawingRect(this.mTempBounds);
            DotRenderer.DrawParams drawParams = this.mDrawParams;
            drawParams.iconBounds = this.mTempBounds;
            drawParams.scale = this.mDotScale;
            DotRenderer dotRenderer = this.mDotRenderer;
            float f = dotRenderer.mBitmapOffset;
            canvas.save();
            Rect rect = drawParams.iconBounds;
            PointF pointF = drawParams.leftAlign ? drawParams.shapeInfo.leftCornerPosition : drawParams.shapeInfo.rightCornerPosition;
            float fWidth = (rect.width() * pointF.x) + rect.left;
            float fHeight = (rect.height() * pointF.y) + rect.top;
            Rect clipBounds = canvas.getClipBounds();
            canvas.translate(fWidth + (drawParams.leftAlign ? Math.max(0.0f, clipBounds.left - (fWidth + f)) : Math.min(0.0f, clipBounds.right - (fWidth - f))), fHeight + Math.max(0.0f, clipBounds.top - (fHeight + f)));
            float f2 = drawParams.scale;
            canvas.scale(f2, f2);
            dotRenderer.mCirclePaint.setColor(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT);
            canvas.drawBitmap(dotRenderer.mBackgroundWithShadow, f, f, dotRenderer.mCirclePaint);
            dotRenderer.mCirclePaint.setColor(drawParams.mDotColor);
            canvas.drawCircle(0.0f, 0.0f, dotRenderer.mCircleRadius, dotRenderer.mCirclePaint);
            canvas.restore();
        }
    }

    public final float[] getDotCenter() {
        DotRenderer.DrawParams drawParams = this.mDrawParams;
        boolean z = drawParams.leftAlign;
        DotRenderer.IconShapeInfo iconShapeInfo = drawParams.shapeInfo;
        PointF pointF = z ? iconShapeInfo.leftCornerPosition : iconShapeInfo.rightCornerPosition;
        getDrawingRect(this.mTempBounds);
        return new float[]{this.mTempBounds.width() * pointF.x, this.mTempBounds.height() * pointF.y};
    }

    public final void hideDotAndBadge(boolean z) {
        if (this.mDotSuppressionFlags.add(SuppressionFlag.BEHIND_STACK)) {
            updateDotVisibility(true);
        }
        this.mBadgeOnLeft = z;
        this.mDrawParams.leftAlign = z;
        this.mAppIcon.setVisibility(8);
    }

    public final void initialize(BubblePositioner bubblePositioner) {
        this.mPositioner = bubblePositioner;
        int i = bubblePositioner.mBubbleSize;
        DotRenderer dotRenderer = new DotRenderer();
        dotRenderer.mCirclePaint = new Paint(3);
        int iRound = Math.round(i * 0.228f);
        if (iRound <= 0) {
            iRound = 1;
        }
        ShadowGenerator.Builder builder = new ShadowGenerator.Builder();
        RectF rectF = new RectF();
        builder.bounds = rectF;
        builder.keyShadowAlpha = 7;
        VarHandle.storeStoreFence();
        builder.ambientShadowAlpha = 88;
        float f = iRound;
        float f2 = 1.0f * f;
        float f3 = f2 / 24.0f;
        builder.shadowBlur = f3;
        builder.keyShadowDistance = f2 / 16.0f;
        float f4 = f / 2.0f;
        builder.radius = f4;
        int iMax = Math.max(Math.round(f3 + f4), Math.round(builder.radius + builder.shadowBlur + builder.keyShadowDistance));
        rectF.set(0.0f, 0.0f, f, f);
        float f5 = iMax - f4;
        rectF.offsetTo(f5, f5);
        int i2 = iMax * 2;
        ShadowGenerator$Builder$$ExternalSyntheticLambda0 shadowGenerator$Builder$$ExternalSyntheticLambda0 = new ShadowGenerator$Builder$$ExternalSyntheticLambda0();
        shadowGenerator$Builder$$ExternalSyntheticLambda0.f$0 = builder;
        VarHandle.storeStoreFence();
        GraphicsUtils.noteNewBitmapCreated();
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(i2, i2);
        ShadowGenerator.Builder builder2 = shadowGenerator$Builder$$ExternalSyntheticLambda0.f$0;
        Paint paint = new Paint(3);
        paint.setColor(0);
        float f6 = builder2.shadowBlur;
        float f7 = builder2.keyShadowDistance;
        int i3 = builder2.keyShadowAlpha;
        GraphicsUtils$sOnNewBitmapRunnable$1 graphicsUtils$sOnNewBitmapRunnable$1 = GraphicsUtils.sOnNewBitmapRunnable;
        paint.setShadowLayer(f6, 0.0f, f7, RangesKt.coerceIn(i3, 0, 255) << 24);
        RectF rectF2 = builder2.bounds;
        float f8 = builder2.radius;
        canvasBeginRecording.drawRoundRect(rectF2, f8, f8, paint);
        paint.setShadowLayer(builder2.shadowBlur, 0.0f, 0.0f, RangesKt.coerceIn(builder2.ambientShadowAlpha, 0, 255) << 24);
        RectF rectF3 = builder2.bounds;
        float f9 = builder2.radius;
        canvasBeginRecording.drawRoundRect(rectF3, f9, f9, paint);
        if (Color.alpha(0) < 255) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            paint.clearShadowLayer();
            paint.setColor(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT);
            RectF rectF4 = builder2.bounds;
            float f10 = builder2.radius;
            canvasBeginRecording.drawRoundRect(rectF4, f10, f10, paint);
            paint.setXfermode(null);
            paint.setColor(0);
            RectF rectF5 = builder2.bounds;
            float f11 = builder2.radius;
            canvasBeginRecording.drawRoundRect(rectF5, f11, f11, paint);
        }
        picture.endRecording();
        dotRenderer.mBackgroundWithShadow = Bitmap.createBitmap(picture);
        dotRenderer.mCircleRadius = builder.radius;
        dotRenderer.mBitmapOffset = (-r12.getHeight()) * 0.5f;
        VarHandle.storeStoreFence();
        this.mDotRenderer = dotRenderer;
    }

    public final void removeDotSuppressionFlag(SuppressionFlag suppressionFlag) {
        if (this.mDotSuppressionFlags.remove(suppressionFlag)) {
            updateDotVisibility(suppressionFlag == SuppressionFlag.BEHIND_STACK);
        }
    }

    public final void setRenderedBubble(BubbleViewProvider bubbleViewProvider) {
        this.mBubble = bubbleViewProvider;
        this.mBubbleIcon.setImageBitmap(bubbleViewProvider.getBubbleIcon());
        BitmapInfo appBadge = bubbleViewProvider.getAppBadge();
        this.mAppIcon.setImageDrawable(appBadge == null ? null : BitmapInfo.newIcon$default(appBadge, getContext(), 0, 6));
        if (this.mDotSuppressionFlags.contains(SuppressionFlag.BEHIND_STACK)) {
            this.mAppIcon.setVisibility(8);
        } else {
            showBadge();
        }
        int dotColor = bubbleViewProvider.getDotColor();
        this.mDotColor = dotColor;
        this.mDrawParams.mDotColor = dotColor;
        invalidate();
    }

    public final boolean shouldDrawDot() {
        if (this.mDotIsAnimating) {
            return true;
        }
        return this.mBubble.showDot() && this.mDotSuppressionFlags.isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void showBadge() {
        /*
            r4 = this;
            com.android.wm.shell.bubbles.BubbleViewProvider r0 = r4.mBubble
            com.android.launcher3.icons.BitmapInfo r0 = r0.getAppBadge()
            com.android.wm.shell.bubbles.BubbleViewProvider r1 = r4.mBubble
            boolean r2 = r1 instanceof com.android.wm.shell.bubbles.Bubble
            r3 = 0
            if (r2 == 0) goto L23
            com.android.wm.shell.bubbles.Bubble r1 = (com.android.wm.shell.bubbles.Bubble) r1
            boolean r2 = r1.isChat()
            if (r2 != 0) goto L21
            boolean r2 = r1.isShortcut()
            if (r2 != 0) goto L21
            com.android.wm.shell.bubbles.Bubble$BubbleType r1 = r1.mType
            com.android.wm.shell.bubbles.Bubble$BubbleType r2 = com.android.wm.shell.bubbles.Bubble.BubbleType.TYPE_NOTE
            if (r1 != r2) goto L23
        L21:
            r1 = 1
            goto L24
        L23:
            r1 = r3
        L24:
            if (r0 == 0) goto L4d
            if (r1 != 0) goto L29
            goto L4d
        L29:
            boolean r1 = r4.mBadgeOnLeft
            if (r1 == 0) goto L40
            com.android.wm.shell.bubbles.BubbleViewProvider r1 = r4.mBubble
            android.graphics.Bitmap r1 = r1.getBubbleIcon()
            int r1 = r1.getWidth()
            android.graphics.Bitmap r0 = r0.icon
            int r0 = r0.getWidth()
            int r1 = r1 - r0
            int r0 = -r1
            goto L41
        L40:
            r0 = r3
        L41:
            android.widget.ImageView r1 = r4.mAppIcon
            float r0 = (float) r0
            r1.setTranslationX(r0)
            android.widget.ImageView r4 = r4.mAppIcon
            r4.setVisibility(r3)
            return
        L4d:
            android.widget.ImageView r4 = r4.mAppIcon
            r0 = 8
            r4.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.bubbles.BadgedImageView.showBadge():void");
    }

    public final void showDotAndBadge(boolean z) {
        removeDotSuppressionFlag(SuppressionFlag.BEHIND_STACK);
        if (z != this.mDrawParams.leftAlign) {
            if (shouldDrawDot()) {
                BadgedImageView$$ExternalSyntheticLambda2 badgedImageView$$ExternalSyntheticLambda2 = new BadgedImageView$$ExternalSyntheticLambda2();
                badgedImageView$$ExternalSyntheticLambda2.f$0 = this;
                badgedImageView$$ExternalSyntheticLambda2.f$1 = z;
                VarHandle.storeStoreFence();
                animateDotScale(0.0f, badgedImageView$$ExternalSyntheticLambda2);
            } else {
                this.mDrawParams.leftAlign = z;
            }
        }
        this.mBadgeOnLeft = z;
        showBadge();
    }

    @Override // android.view.View
    public final String toString() {
        return "BadgedImageView{" + this.mBubble + "}";
    }

    public final void updateDotVisibility(boolean z) {
        float f = shouldDrawDot() ? 1.0f : 0.0f;
        if (z) {
            animateDotScale(f, null);
            return;
        }
        this.mDotScale = f;
        this.mAnimatingToDotScale = f;
        invalidate();
    }

    public BadgedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BadgedImageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public BadgedImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mDotSuppressionFlags = EnumSet.of(SuppressionFlag.FLYOUT_VISIBLE);
        this.mDotScale = 0.0f;
        this.mAnimatingToDotScale = 0.0f;
        this.mDotIsAnimating = false;
        this.mTempBounds = new Rect();
        setLayoutDirection(0);
        LayoutInflater.from(context).inflate(R.layout.badged_image_view, this);
        ImageView imageView = (ImageView) findViewById(R.id.icon_view);
        this.mBubbleIcon = imageView;
        this.mAppIcon = (ImageView) findViewById(R.id.app_icon_view);
        TypedArray typedArrayObtainStyledAttributes = ((ViewGroup) this).mContext.obtainStyledAttributes(attributeSet, new int[]{android.R.attr.src}, i, i2);
        imageView.setImageResource(typedArrayObtainStyledAttributes.getResourceId(0, 0));
        typedArrayObtainStyledAttributes.recycle();
        DotRenderer.DrawParams drawParams = new DotRenderer.DrawParams();
        drawParams.iconBounds = new Rect();
        drawParams.shapeInfo = DotRenderer.IconShapeInfo.DEFAULT;
        this.mDrawParams = drawParams;
        drawParams.shapeInfo = DotRenderer.IconShapeInfo.DEFAULT_NORMALIZED;
        setFocusable(true);
        setClickable(true);
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.android.wm.shell.bubbles.BadgedImageView.1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                int i3 = BadgedImageView.this.mPositioner.mBubbleSize;
                int iRound = Math.round(IconNormalizer.ICON_VISIBLE_AREA_FACTOR * i3);
                int i4 = (i3 - iRound) / 2;
                int i5 = iRound + i4;
                outline.setOval(i4, i4, i5, i5);
            }
        });
    }
}
