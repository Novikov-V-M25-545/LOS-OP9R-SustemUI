package com.google.android.material.shape;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButton$$ExternalSyntheticLambda0;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.shadow.ShadowRenderer;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;
import com.google.android.material.shape.ShapePath;
import java.lang.invoke.VarHandle;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class MaterialShapeDrawable extends Drawable implements Shapeable {
    public static final SpringAnimatedCornerSizeProperty[] CORNER_SIZES_IN_PX;
    public static final Paint clearPaint;
    public boolean boundsIsEmpty;
    public final BitSet containsIncompatibleShadowOp;
    public final ShapePath.ShadowCompatOperation[] cornerShadowOperation;
    public final SpringAnimation[] cornerSpringAnimations;
    public SpringForce cornerSpringForce;
    public MaterialShapeDrawableState drawableState;
    public final ShapePath.ShadowCompatOperation[] edgeShadowOperation;
    public final Paint fillPaint;
    public final RectF insetRectF;
    public final Matrix matrix;
    public MaterialButton$$ExternalSyntheticLambda0 onCornerSizeChangeListener;
    public final Path path;
    public final RectF pathBounds;
    public boolean pathDirty;
    public final Path pathInsetByStroke;
    public final ShapeAppearancePathProvider pathProvider;
    public final AnonymousClass1 pathShadowListener;
    public final RectF rectF;
    public int resolvedTintColor;
    public final Region scratchRegion;
    public boolean shadowBitmapDrawingEnable;
    public final ShadowRenderer shadowRenderer;
    public float[] springAnimatedCornerSizes;
    public float[] springAnimatedStrokeCornerSizes;
    public final AnonymousClass1 strokeInsetCornerSizeUnaryOperator;
    public final Paint strokePaint;
    public boolean strokePathDirty;
    public ShapeAppearanceModel strokeShapeAppearanceModel;
    public PorterDuffColorFilter strokeTintFilter;
    public PorterDuffColorFilter tintFilter;
    public final Region transparentRegion;

    /* JADX INFO: renamed from: com.google.android.material.shape.MaterialShapeDrawable$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public /* synthetic */ MaterialShapeDrawable this$0;

        public CornerSize apply(CornerSize cornerSize) {
            if (cornerSize instanceof RelativeCornerSize) {
                return cornerSize;
            }
            float f = -this.this$0.getStrokeInsetLength();
            AdjustedCornerSize adjustedCornerSize = new AdjustedCornerSize();
            while (cornerSize instanceof AdjustedCornerSize) {
                cornerSize = ((AdjustedCornerSize) cornerSize).other;
                f += ((AdjustedCornerSize) cornerSize).adjustment;
            }
            adjustedCornerSize.other = cornerSize;
            adjustedCornerSize.adjustment = f;
            VarHandle.storeStoreFence();
            return adjustedCornerSize;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MaterialShapeDrawableState extends Drawable.ConstantState {
        public int alpha;
        public float elevation;
        public ElevationOverlayProvider elevationOverlayProvider;
        public ColorStateList fillColor;
        public float interpolation;
        public Rect padding;
        public Paint.Style paintStyle;
        public float parentAbsoluteElevation;
        public float scale;
        public int shadowCompatMode;
        public int shadowCompatOffset;
        public int shadowCompatRadius;
        public ShapeAppearanceModel shapeAppearanceModel;
        public StateListShapeAppearanceModel stateListShapeAppearanceModel;
        public ColorStateList strokeColor;
        public float strokeWidth;
        public ColorStateList tintList;
        public PorterDuff.Mode tintMode;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this);
            materialShapeDrawable.pathDirty = true;
            materialShapeDrawable.strokePathDirty = true;
            return materialShapeDrawable;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SpringAnimatedCornerSizeProperty extends FloatPropertyCompat {
        public int index;

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float getValue(Object obj) {
            float[] fArr = ((MaterialShapeDrawable) obj).springAnimatedCornerSizes;
            if (fArr != null) {
                return fArr[this.index];
            }
            return 0.0f;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void setValue(Object obj, float f) {
            MaterialShapeDrawable materialShapeDrawable = (MaterialShapeDrawable) obj;
            float[] fArr = materialShapeDrawable.springAnimatedCornerSizes;
            if (fArr != null) {
                int i = this.index;
                if (fArr[i] != f) {
                    fArr[i] = f;
                    MaterialButton$$ExternalSyntheticLambda0 materialButton$$ExternalSyntheticLambda0 = materialShapeDrawable.onCornerSizeChangeListener;
                    if (materialButton$$ExternalSyntheticLambda0 != null) {
                        float cornerSizeDiffX = materialShapeDrawable.getCornerSizeDiffX();
                        MaterialButton materialButton = materialButton$$ExternalSyntheticLambda0.f$0;
                        int i2 = (int) (cornerSizeDiffX * 0.11f);
                        if (materialButton.opticalCenterShift != i2) {
                            materialButton.opticalCenterShift = i2;
                            materialButton.updatePaddingsAndSizeForWidthAnimation();
                            materialButton.invalidate();
                        }
                    }
                    materialShapeDrawable.invalidateSelf();
                }
            }
        }
    }

    static {
        Paint paint = new Paint(1);
        clearPaint = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        CORNER_SIZES_IN_PX = new SpringAnimatedCornerSizeProperty[4];
        int i = 0;
        while (true) {
            SpringAnimatedCornerSizeProperty[] springAnimatedCornerSizePropertyArr = CORNER_SIZES_IN_PX;
            if (i >= springAnimatedCornerSizePropertyArr.length) {
                return;
            }
            SpringAnimatedCornerSizeProperty springAnimatedCornerSizeProperty = new SpringAnimatedCornerSizeProperty();
            springAnimatedCornerSizeProperty.index = i;
            VarHandle.storeStoreFence();
            springAnimatedCornerSizePropertyArr[i] = springAnimatedCornerSizeProperty;
            i++;
        }
    }

    public MaterialShapeDrawable() {
        this(new ShapeAppearanceModel());
    }

    public static float calculateRoundRectCornerSize(RectF rectF, ShapeAppearanceModel shapeAppearanceModel, float[] fArr) {
        if (fArr == null) {
            if (shapeAppearanceModel.isRoundRect(rectF)) {
                return shapeAppearanceModel.topLeftCornerSize.getCornerSize(rectF);
            }
            return -1.0f;
        }
        if (fArr.length > 1) {
            float f = fArr[0];
            for (int i = 1; i < fArr.length; i++) {
                if (fArr[i] != f) {
                    return -1.0f;
                }
            }
        }
        if (shapeAppearanceModel.hasRoundedCorners()) {
            return fArr[0];
        }
        return -1.0f;
    }

    public final void calculatePath(RectF rectF, Path path) {
        ShapeAppearancePathProvider shapeAppearancePathProvider = this.pathProvider;
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        shapeAppearancePathProvider.calculatePath(materialShapeDrawableState.shapeAppearanceModel, this.springAnimatedCornerSizes, materialShapeDrawableState.interpolation, rectF, this.pathShadowListener, path);
        if (this.drawableState.scale != 1.0f) {
            this.matrix.reset();
            Matrix matrix = this.matrix;
            float f = this.drawableState.scale;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.matrix);
        }
        path.computeBounds(this.pathBounds, true);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.fillPaint.setColorFilter(this.tintFilter);
        int alpha = this.fillPaint.getAlpha();
        Paint paint = this.fillPaint;
        int i = this.drawableState.alpha;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        this.strokePaint.setColorFilter(this.strokeTintFilter);
        this.strokePaint.setStrokeWidth(this.drawableState.strokeWidth);
        int alpha2 = this.strokePaint.getAlpha();
        Paint paint2 = this.strokePaint;
        int i2 = this.drawableState.alpha;
        paint2.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        Paint.Style style = this.drawableState.paintStyle;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            if (this.pathDirty) {
                calculatePath(getBoundsAsRectF$1(), this.path);
                this.pathDirty = false;
            }
            MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
            int i3 = materialShapeDrawableState.shadowCompatMode;
            if (i3 != 1 && materialShapeDrawableState.shadowCompatRadius > 0) {
                if (i3 == 2) {
                    canvas.save();
                    double d = 0;
                    canvas.translate((int) (Math.sin(Math.toRadians(d)) * ((double) this.drawableState.shadowCompatOffset)), (int) (Math.cos(Math.toRadians(d)) * ((double) this.drawableState.shadowCompatOffset)));
                    if (this.shadowBitmapDrawingEnable) {
                        int iWidth = (int) (this.pathBounds.width() - getBounds().width());
                        int iHeight = (int) (this.pathBounds.height() - getBounds().height());
                        if (iWidth < 0 || iHeight < 0) {
                            throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.drawableState.shadowCompatRadius * 2) + ((int) this.pathBounds.width()) + iWidth, (this.drawableState.shadowCompatRadius * 2) + ((int) this.pathBounds.height()) + iHeight, Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                        float f = (getBounds().left - this.drawableState.shadowCompatRadius) - iWidth;
                        float f2 = (getBounds().top - this.drawableState.shadowCompatRadius) - iHeight;
                        canvas2.translate(-f, -f2);
                        drawCompatShadow(canvas2);
                        canvas.drawBitmap(bitmapCreateBitmap, f, f2, (Paint) null);
                        bitmapCreateBitmap.recycle();
                        canvas.restore();
                    } else {
                        drawCompatShadow(canvas);
                        canvas.restore();
                    }
                } else if (!isRoundRect()) {
                    this.path.isConvex();
                }
            }
            Paint paint3 = this.fillPaint;
            Path path = this.path;
            ShapeAppearanceModel shapeAppearanceModel = this.drawableState.shapeAppearanceModel;
            float[] fArr = this.springAnimatedCornerSizes;
            RectF boundsAsRectF$1 = getBoundsAsRectF$1();
            float fCalculateRoundRectCornerSize = calculateRoundRectCornerSize(boundsAsRectF$1, shapeAppearanceModel, fArr);
            if (fCalculateRoundRectCornerSize >= 0.0f) {
                float f3 = fCalculateRoundRectCornerSize * this.drawableState.interpolation;
                canvas.drawRoundRect(boundsAsRectF$1, f3, f3, paint3);
            } else {
                canvas.drawPath(path, paint3);
            }
        }
        if (hasStroke()) {
            if (this.strokePathDirty) {
                ShapeAppearanceModel shapeAppearanceModel2 = this.drawableState.shapeAppearanceModel;
                AnonymousClass1 anonymousClass1 = this.strokeInsetCornerSizeUnaryOperator;
                ShapeAppearanceModel.Builder builder = shapeAppearanceModel2.toBuilder();
                builder.topLeftCornerSize = anonymousClass1.apply(shapeAppearanceModel2.topLeftCornerSize);
                builder.topRightCornerSize = anonymousClass1.apply(shapeAppearanceModel2.topRightCornerSize);
                builder.bottomLeftCornerSize = anonymousClass1.apply(shapeAppearanceModel2.bottomLeftCornerSize);
                builder.bottomRightCornerSize = anonymousClass1.apply(shapeAppearanceModel2.bottomRightCornerSize);
                this.strokeShapeAppearanceModel = builder.build();
                float[] fArr2 = this.springAnimatedCornerSizes;
                if (fArr2 != null) {
                    if (this.springAnimatedStrokeCornerSizes == null) {
                        this.springAnimatedStrokeCornerSizes = new float[fArr2.length];
                    }
                    float strokeInsetLength = getStrokeInsetLength();
                    int i4 = 0;
                    while (true) {
                        float[] fArr3 = this.springAnimatedCornerSizes;
                        if (i4 >= fArr3.length) {
                            break;
                        }
                        this.springAnimatedStrokeCornerSizes[i4] = Math.max(0.0f, fArr3[i4] - strokeInsetLength);
                        i4++;
                    }
                } else {
                    this.springAnimatedStrokeCornerSizes = null;
                }
                ShapeAppearancePathProvider shapeAppearancePathProvider = this.pathProvider;
                ShapeAppearanceModel shapeAppearanceModel3 = this.strokeShapeAppearanceModel;
                float[] fArr4 = this.springAnimatedStrokeCornerSizes;
                float f4 = this.drawableState.interpolation;
                this.insetRectF.set(getBoundsAsRectF$1());
                float strokeInsetLength2 = getStrokeInsetLength();
                this.insetRectF.inset(strokeInsetLength2, strokeInsetLength2);
                shapeAppearancePathProvider.calculatePath(shapeAppearanceModel3, fArr4, f4, this.insetRectF, null, this.pathInsetByStroke);
                this.strokePathDirty = false;
            }
            Paint paint4 = this.strokePaint;
            Path path2 = this.pathInsetByStroke;
            ShapeAppearanceModel shapeAppearanceModel4 = this.strokeShapeAppearanceModel;
            float[] fArr5 = this.springAnimatedStrokeCornerSizes;
            this.insetRectF.set(getBoundsAsRectF$1());
            float strokeInsetLength3 = getStrokeInsetLength();
            this.insetRectF.inset(strokeInsetLength3, strokeInsetLength3);
            RectF rectF = this.insetRectF;
            float fCalculateRoundRectCornerSize2 = calculateRoundRectCornerSize(rectF, shapeAppearanceModel4, fArr5);
            if (fCalculateRoundRectCornerSize2 >= 0.0f) {
                float f5 = fCalculateRoundRectCornerSize2 * this.drawableState.interpolation;
                canvas.drawRoundRect(rectF, f5, f5, paint4);
            } else {
                canvas.drawPath(path2, paint4);
            }
        }
        this.fillPaint.setAlpha(alpha);
        this.strokePaint.setAlpha(alpha2);
    }

    public final void drawCompatShadow(Canvas canvas) {
        if (this.containsIncompatibleShadowOp.cardinality() > 0) {
            Log.w("MaterialShapeDrawable", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.drawableState.shadowCompatOffset != 0) {
            canvas.drawPath(this.path, this.shadowRenderer.shadowPaint);
        }
        for (int i = 0; i < 4; i++) {
            ShapePath.ShadowCompatOperation shadowCompatOperation = this.cornerShadowOperation[i];
            ShadowRenderer shadowRenderer = this.shadowRenderer;
            int i2 = this.drawableState.shadowCompatRadius;
            Matrix matrix = ShapePath.ShadowCompatOperation.IDENTITY_MATRIX;
            shadowCompatOperation.draw(matrix, shadowRenderer, i2, canvas);
            this.edgeShadowOperation[i].draw(matrix, this.shadowRenderer, this.drawableState.shadowCompatRadius, canvas);
        }
        if (this.shadowBitmapDrawingEnable) {
            double d = 0;
            int iSin = (int) (Math.sin(Math.toRadians(d)) * ((double) this.drawableState.shadowCompatOffset));
            int iCos = (int) (Math.cos(Math.toRadians(d)) * ((double) this.drawableState.shadowCompatOffset));
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(this.path, clearPaint);
            canvas.translate(iSin, iCos);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.drawableState.alpha;
    }

    public final RectF getBoundsAsRectF$1() {
        this.rectF.set(getBounds());
        return this.rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.drawableState;
    }

    public final float getCornerSizeDiffX() {
        float[] fArr = this.springAnimatedCornerSizes;
        if (fArr != null) {
            return (((fArr[3] + fArr[2]) - fArr[1]) - fArr[0]) / 2.0f;
        }
        RectF boundsAsRectF$1 = getBoundsAsRectF$1();
        ShapeAppearancePathProvider shapeAppearancePathProvider = this.pathProvider;
        ShapeAppearanceModel shapeAppearanceModel = this.drawableState.shapeAppearanceModel;
        shapeAppearancePathProvider.getClass();
        float cornerSize = shapeAppearanceModel.topLeftCornerSize.getCornerSize(boundsAsRectF$1);
        ShapeAppearancePathProvider shapeAppearancePathProvider2 = this.pathProvider;
        ShapeAppearanceModel shapeAppearanceModel2 = this.drawableState.shapeAppearanceModel;
        shapeAppearancePathProvider2.getClass();
        float cornerSize2 = shapeAppearanceModel2.bottomLeftCornerSize.getCornerSize(boundsAsRectF$1) + cornerSize;
        ShapeAppearancePathProvider shapeAppearancePathProvider3 = this.pathProvider;
        ShapeAppearanceModel shapeAppearanceModel3 = this.drawableState.shapeAppearanceModel;
        shapeAppearancePathProvider3.getClass();
        float cornerSize3 = cornerSize2 - shapeAppearanceModel3.bottomRightCornerSize.getCornerSize(boundsAsRectF$1);
        ShapeAppearancePathProvider shapeAppearancePathProvider4 = this.pathProvider;
        ShapeAppearanceModel shapeAppearanceModel4 = this.drawableState.shapeAppearanceModel;
        shapeAppearancePathProvider4.getClass();
        return (cornerSize3 - shapeAppearanceModel4.topRightCornerSize.getCornerSize(boundsAsRectF$1)) / 2.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        if (this.drawableState.shadowCompatMode == 2) {
            return;
        }
        RectF boundsAsRectF$1 = getBoundsAsRectF$1();
        if (boundsAsRectF$1.isEmpty()) {
            return;
        }
        float fCalculateRoundRectCornerSize = calculateRoundRectCornerSize(boundsAsRectF$1, this.drawableState.shapeAppearanceModel, this.springAnimatedCornerSizes);
        if (fCalculateRoundRectCornerSize >= 0.0f) {
            outline.setRoundRect(getBounds(), fCalculateRoundRectCornerSize * this.drawableState.interpolation);
            return;
        }
        if (this.pathDirty) {
            calculatePath(boundsAsRectF$1, this.path);
            this.pathDirty = false;
        }
        DrawableUtils.OutlineCompatR.setPath(outline, this.path);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.drawableState.padding;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    public final float getStrokeInsetLength() {
        if (hasStroke()) {
            return this.strokePaint.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        this.transparentRegion.set(getBounds());
        calculatePath(getBoundsAsRectF$1(), this.path);
        this.scratchRegion.setPath(this.path, this.transparentRegion);
        this.transparentRegion.op(this.scratchRegion, Region.Op.DIFFERENCE);
        return this.transparentRegion;
    }

    public final boolean hasStroke() {
        Paint.Style style = this.drawableState.paintStyle;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.strokePaint.getStrokeWidth() > 0.0f;
    }

    public final void initializeElevationOverlay(Context context) {
        this.drawableState.elevationOverlayProvider = new ElevationOverlayProvider(context);
        updateZ();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.pathDirty = true;
        this.strokePathDirty = true;
        super.invalidateSelf();
    }

    public final boolean isRoundRect() {
        if (!this.drawableState.shapeAppearanceModel.isRoundRect(getBoundsAsRectF$1())) {
            float[] fArr = this.springAnimatedCornerSizes;
            if (fArr != null) {
                if (fArr.length > 1) {
                    float f = fArr[0];
                    for (int i = 1; i < fArr.length; i++) {
                        if (fArr[i] != f) {
                            break;
                        }
                    }
                }
                if (this.drawableState.shapeAppearanceModel.hasRoundedCorners()) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.drawableState.tintList;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.drawableState.getClass();
        ColorStateList colorStateList2 = this.drawableState.strokeColor;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.drawableState.fillColor;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        StateListShapeAppearanceModel stateListShapeAppearanceModel = this.drawableState.stateListShapeAppearanceModel;
        return stateListShapeAppearanceModel != null && stateListShapeAppearanceModel.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        MaterialShapeDrawableState materialShapeDrawableState2 = new MaterialShapeDrawableState();
        materialShapeDrawableState2.fillColor = null;
        materialShapeDrawableState2.strokeColor = null;
        materialShapeDrawableState2.tintList = null;
        materialShapeDrawableState2.tintMode = PorterDuff.Mode.SRC_IN;
        materialShapeDrawableState2.padding = null;
        materialShapeDrawableState2.scale = 1.0f;
        materialShapeDrawableState2.interpolation = 1.0f;
        materialShapeDrawableState2.alpha = 255;
        materialShapeDrawableState2.parentAbsoluteElevation = 0.0f;
        materialShapeDrawableState2.elevation = 0.0f;
        materialShapeDrawableState2.shadowCompatMode = 0;
        materialShapeDrawableState2.shadowCompatRadius = 0;
        materialShapeDrawableState2.shadowCompatOffset = 0;
        materialShapeDrawableState2.paintStyle = Paint.Style.FILL_AND_STROKE;
        materialShapeDrawableState2.shapeAppearanceModel = materialShapeDrawableState.shapeAppearanceModel;
        materialShapeDrawableState2.stateListShapeAppearanceModel = materialShapeDrawableState.stateListShapeAppearanceModel;
        materialShapeDrawableState2.elevationOverlayProvider = materialShapeDrawableState.elevationOverlayProvider;
        materialShapeDrawableState2.strokeWidth = materialShapeDrawableState.strokeWidth;
        materialShapeDrawableState2.fillColor = materialShapeDrawableState.fillColor;
        materialShapeDrawableState2.strokeColor = materialShapeDrawableState.strokeColor;
        materialShapeDrawableState2.tintMode = materialShapeDrawableState.tintMode;
        materialShapeDrawableState2.tintList = materialShapeDrawableState.tintList;
        materialShapeDrawableState2.alpha = materialShapeDrawableState.alpha;
        materialShapeDrawableState2.scale = materialShapeDrawableState.scale;
        materialShapeDrawableState2.shadowCompatOffset = materialShapeDrawableState.shadowCompatOffset;
        materialShapeDrawableState2.shadowCompatMode = materialShapeDrawableState.shadowCompatMode;
        materialShapeDrawableState2.interpolation = materialShapeDrawableState.interpolation;
        materialShapeDrawableState2.parentAbsoluteElevation = materialShapeDrawableState.parentAbsoluteElevation;
        materialShapeDrawableState2.elevation = materialShapeDrawableState.elevation;
        materialShapeDrawableState2.shadowCompatRadius = materialShapeDrawableState.shadowCompatRadius;
        materialShapeDrawableState2.paintStyle = materialShapeDrawableState.paintStyle;
        if (materialShapeDrawableState.padding != null) {
            materialShapeDrawableState2.padding = new Rect(materialShapeDrawableState.padding);
        }
        this.drawableState = materialShapeDrawableState2;
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.pathDirty = true;
        this.strokePathDirty = true;
        super.onBoundsChange(rect);
        if (this.drawableState.stateListShapeAppearanceModel != null && !rect.isEmpty()) {
            updateShape(getState(), this.boundsIsEmpty);
        }
        this.boundsIsEmpty = rect.isEmpty();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        if (this.drawableState.stateListShapeAppearanceModel != null) {
            updateShape(iArr, false);
        }
        boolean z = updateColorsForState(iArr) || updateTintFilter();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.alpha != i) {
            materialShapeDrawableState.alpha = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.drawableState.getClass();
        super.invalidateSelf();
    }

    public final void setCornerSpringForce(SpringForce springForce) {
        if (this.cornerSpringForce == springForce) {
            return;
        }
        this.cornerSpringForce = springForce;
        int i = 0;
        while (true) {
            SpringAnimation[] springAnimationArr = this.cornerSpringAnimations;
            if (i >= springAnimationArr.length) {
                updateShape(getState(), true);
                invalidateSelf();
                return;
            }
            if (springAnimationArr[i] == null) {
                springAnimationArr[i] = new SpringAnimation(this, CORNER_SIZES_IN_PX[i]);
            }
            SpringAnimation springAnimation = this.cornerSpringAnimations[i];
            SpringForce springForce2 = new SpringForce();
            springForce2.setDampingRatio((float) springForce.mDampingRatio);
            double d = springForce.mNaturalFreq;
            springForce2.setStiffness((float) (d * d));
            springAnimation.mSpring = springForce2;
            i++;
        }
    }

    public final void setElevation(float f) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.elevation != f) {
            materialShapeDrawableState.elevation = f;
            updateZ();
        }
    }

    public final void setFillColor(ColorStateList colorStateList) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.fillColor != colorStateList) {
            materialShapeDrawableState.fillColor = colorStateList;
            onStateChange(getState());
        }
    }

    public final void setShadowColor() {
        this.shadowRenderer.setShadowColor(-12303292);
        this.drawableState.getClass();
        super.invalidateSelf();
    }

    public final void setShadowCompatibilityMode() {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.shadowCompatMode != 2) {
            materialShapeDrawableState.shadowCompatMode = 2;
            super.invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.Shapeable
    public final void setShapeAppearanceModel(ShapeAppearanceModel shapeAppearanceModel) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        materialShapeDrawableState.shapeAppearanceModel = shapeAppearanceModel;
        materialShapeDrawableState.stateListShapeAppearanceModel = null;
        this.springAnimatedCornerSizes = null;
        this.springAnimatedStrokeCornerSizes = null;
        invalidateSelf();
    }

    public final void setStateListShapeAppearanceModel(StateListShapeAppearanceModel stateListShapeAppearanceModel) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.stateListShapeAppearanceModel != stateListShapeAppearanceModel) {
            materialShapeDrawableState.stateListShapeAppearanceModel = stateListShapeAppearanceModel;
            updateShape(getState(), true);
            invalidateSelf();
        }
    }

    public final void setStrokeColor(ColorStateList colorStateList) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.strokeColor != colorStateList) {
            materialShapeDrawableState.strokeColor = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.drawableState.tintList = colorStateList;
        updateTintFilter();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.tintMode != mode) {
            materialShapeDrawableState.tintMode = mode;
            updateTintFilter();
            super.invalidateSelf();
        }
    }

    public final boolean updateColorsForState(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.drawableState.fillColor == null || color2 == (colorForState2 = this.drawableState.fillColor.getColorForState(iArr, (color2 = this.fillPaint.getColor())))) {
            z = false;
        } else {
            this.fillPaint.setColor(colorForState2);
            z = true;
        }
        if (this.drawableState.strokeColor == null || color == (colorForState = this.drawableState.strokeColor.getColorForState(iArr, (color = this.strokePaint.getColor())))) {
            return z;
        }
        this.strokePaint.setColor(colorForState);
        return true;
    }

    public final void updateShape(int[] iArr, boolean z) {
        ShapeAppearanceModel shapeAppearanceModelBuild;
        int i;
        RectF boundsAsRectF$1 = getBoundsAsRectF$1();
        if (this.drawableState.stateListShapeAppearanceModel == null || boundsAsRectF$1.isEmpty()) {
            return;
        }
        boolean z2 = z | (this.cornerSpringForce == null);
        if (this.springAnimatedCornerSizes == null) {
            this.springAnimatedCornerSizes = new float[4];
        }
        StateListShapeAppearanceModel stateListShapeAppearanceModel = this.drawableState.stateListShapeAppearanceModel;
        ShapeAppearanceModel[] shapeAppearanceModelArr = stateListShapeAppearanceModel.shapeAppearanceModels;
        int i2 = stateListShapeAppearanceModel.stateCount;
        int[][] iArr2 = stateListShapeAppearanceModel.stateSpecs;
        StateListCornerSize stateListCornerSize = stateListShapeAppearanceModel.bottomRightCornerSizeOverride;
        StateListCornerSize stateListCornerSize2 = stateListShapeAppearanceModel.bottomLeftCornerSizeOverride;
        StateListCornerSize stateListCornerSize3 = stateListShapeAppearanceModel.topRightCornerSizeOverride;
        StateListCornerSize stateListCornerSize4 = stateListShapeAppearanceModel.topLeftCornerSizeOverride;
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                i3 = -1;
                break;
            } else if (StateSet.stateSetMatches(iArr2[i3], iArr)) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            int i4 = 0;
            while (true) {
                if (i4 >= i2) {
                    i = -1;
                    break;
                } else {
                    if (StateSet.stateSetMatches(iArr2[i4], iArr3)) {
                        i = i4;
                        break;
                    }
                    i4++;
                }
            }
            i3 = i;
        }
        if (stateListCornerSize4 == null && stateListCornerSize3 == null && stateListCornerSize2 == null && stateListCornerSize == null) {
            shapeAppearanceModelBuild = shapeAppearanceModelArr[i3];
        } else {
            ShapeAppearanceModel.Builder builder = shapeAppearanceModelArr[i3].toBuilder();
            if (stateListCornerSize4 != null) {
                builder.topLeftCornerSize = stateListCornerSize4.getCornerSizeForState(iArr);
            }
            if (stateListCornerSize3 != null) {
                builder.topRightCornerSize = stateListCornerSize3.getCornerSizeForState(iArr);
            }
            if (stateListCornerSize2 != null) {
                builder.bottomLeftCornerSize = stateListCornerSize2.getCornerSizeForState(iArr);
            }
            if (stateListCornerSize != null) {
                builder.bottomRightCornerSize = stateListCornerSize.getCornerSizeForState(iArr);
            }
            shapeAppearanceModelBuild = builder.build();
        }
        int i5 = 0;
        while (i5 < 4) {
            this.pathProvider.getClass();
            float cornerSize = (i5 != 1 ? i5 != 2 ? i5 != 3 ? shapeAppearanceModelBuild.topRightCornerSize : shapeAppearanceModelBuild.topLeftCornerSize : shapeAppearanceModelBuild.bottomLeftCornerSize : shapeAppearanceModelBuild.bottomRightCornerSize).getCornerSize(boundsAsRectF$1);
            if (z2) {
                this.springAnimatedCornerSizes[i5] = cornerSize;
            }
            SpringAnimation springAnimation = this.cornerSpringAnimations[i5];
            if (springAnimation != null) {
                springAnimation.animateToFinalPosition(cornerSize);
                if (z2) {
                    this.cornerSpringAnimations[i5].skipToEnd();
                }
            }
            i5++;
        }
        if (z2) {
            invalidateSelf();
        }
    }

    public final boolean updateTintFilter() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.tintFilter;
        PorterDuffColorFilter porterDuffColorFilter3 = this.strokeTintFilter;
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        ColorStateList colorStateList = materialShapeDrawableState.tintList;
        PorterDuff.Mode mode = materialShapeDrawableState.tintMode;
        Paint paint = this.fillPaint;
        if (colorStateList == null || mode == null) {
            int color = paint.getColor();
            MaterialShapeDrawableState materialShapeDrawableState2 = this.drawableState;
            float f = materialShapeDrawableState2.elevation + 0.0f + materialShapeDrawableState2.parentAbsoluteElevation;
            ElevationOverlayProvider elevationOverlayProvider = materialShapeDrawableState2.elevationOverlayProvider;
            int iCompositeOverlayIfNeeded = elevationOverlayProvider != null ? elevationOverlayProvider.compositeOverlayIfNeeded(f, color) : color;
            this.resolvedTintColor = iCompositeOverlayIfNeeded;
            porterDuffColorFilter = iCompositeOverlayIfNeeded != color ? new PorterDuffColorFilter(iCompositeOverlayIfNeeded, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int colorForState = colorStateList.getColorForState(getState(), 0);
            MaterialShapeDrawableState materialShapeDrawableState3 = this.drawableState;
            float f2 = materialShapeDrawableState3.elevation + 0.0f + materialShapeDrawableState3.parentAbsoluteElevation;
            ElevationOverlayProvider elevationOverlayProvider2 = materialShapeDrawableState3.elevationOverlayProvider;
            if (elevationOverlayProvider2 != null) {
                colorForState = elevationOverlayProvider2.compositeOverlayIfNeeded(f2, colorForState);
            }
            this.resolvedTintColor = colorForState;
            porterDuffColorFilter = new PorterDuffColorFilter(colorForState, mode);
        }
        this.tintFilter = porterDuffColorFilter;
        this.drawableState.getClass();
        this.strokeTintFilter = null;
        this.drawableState.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.tintFilter) && Objects.equals(porterDuffColorFilter3, this.strokeTintFilter)) ? false : true;
    }

    public final void updateZ() {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        float f = materialShapeDrawableState.elevation + 0.0f;
        materialShapeDrawableState.shadowCompatRadius = (int) Math.ceil(0.75f * f);
        this.drawableState.shadowCompatOffset = (int) Math.ceil(f * 0.25f);
        updateTintFilter();
        super.invalidateSelf();
    }

    public MaterialShapeDrawable(Context context, AttributeSet attributeSet, int i, int i2) {
        this(ShapeAppearanceModel.builder(context, attributeSet, i, i2).build());
    }

    public MaterialShapeDrawable(ShapeAppearanceModel shapeAppearanceModel) {
        MaterialShapeDrawableState materialShapeDrawableState = new MaterialShapeDrawableState();
        materialShapeDrawableState.fillColor = null;
        materialShapeDrawableState.strokeColor = null;
        materialShapeDrawableState.tintList = null;
        materialShapeDrawableState.tintMode = PorterDuff.Mode.SRC_IN;
        materialShapeDrawableState.padding = null;
        materialShapeDrawableState.scale = 1.0f;
        materialShapeDrawableState.interpolation = 1.0f;
        materialShapeDrawableState.alpha = 255;
        materialShapeDrawableState.parentAbsoluteElevation = 0.0f;
        materialShapeDrawableState.elevation = 0.0f;
        materialShapeDrawableState.shadowCompatMode = 0;
        materialShapeDrawableState.shadowCompatRadius = 0;
        materialShapeDrawableState.shadowCompatOffset = 0;
        materialShapeDrawableState.paintStyle = Paint.Style.FILL_AND_STROKE;
        materialShapeDrawableState.shapeAppearanceModel = shapeAppearanceModel;
        materialShapeDrawableState.elevationOverlayProvider = null;
        this(materialShapeDrawableState);
    }

    public MaterialShapeDrawable(MaterialShapeDrawableState materialShapeDrawableState) {
        ShapeAppearancePathProvider shapeAppearancePathProvider;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.strokeInsetCornerSizeUnaryOperator = anonymousClass1;
        this.cornerShadowOperation = new ShapePath.ShadowCompatOperation[4];
        this.edgeShadowOperation = new ShapePath.ShadowCompatOperation[4];
        this.containsIncompatibleShadowOp = new BitSet(8);
        this.matrix = new Matrix();
        this.path = new Path();
        this.pathInsetByStroke = new Path();
        this.rectF = new RectF();
        this.insetRectF = new RectF();
        this.transparentRegion = new Region();
        this.scratchRegion = new Region();
        Paint paint = new Paint(1);
        this.fillPaint = paint;
        Paint paint2 = new Paint(1);
        this.strokePaint = paint2;
        ShadowRenderer shadowRenderer = new ShadowRenderer();
        shadowRenderer.scratch = new Path();
        Paint paint3 = new Paint();
        shadowRenderer.transparentPaint = paint3;
        shadowRenderer.shadowPaint = new Paint();
        shadowRenderer.setShadowColor(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT);
        paint3.setColor(0);
        Paint paint4 = new Paint(4);
        shadowRenderer.cornerShadowPaint = paint4;
        Paint.Style style = Paint.Style.FILL;
        paint4.setStyle(style);
        shadowRenderer.edgeShadowPaint = new Paint(paint4);
        VarHandle.storeStoreFence();
        this.shadowRenderer = shadowRenderer;
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            shapeAppearancePathProvider = ShapeAppearancePathProvider.Lazy.INSTANCE;
        } else {
            shapeAppearancePathProvider = new ShapeAppearancePathProvider();
        }
        this.pathProvider = shapeAppearancePathProvider;
        this.pathBounds = new RectF();
        this.shadowBitmapDrawingEnable = true;
        this.boundsIsEmpty = true;
        this.cornerSpringAnimations = new SpringAnimation[4];
        this.drawableState = materialShapeDrawableState;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(style);
        updateTintFilter();
        updateColorsForState(getState());
        AnonymousClass1 anonymousClass12 = new AnonymousClass1();
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.pathShadowListener = anonymousClass12;
    }
}
