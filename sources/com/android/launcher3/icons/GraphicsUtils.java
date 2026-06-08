package com.android.launcher3.icons;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RegionIterator;
import androidx.core.graphics.ColorUtils;
import com.android.launcher3.icons.ShapeRenderer;
import java.lang.invoke.VarHandle;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class GraphicsUtils {
    public static final GraphicsUtils$sOnNewBitmapRunnable$1 sOnNewBitmapRunnable = GraphicsUtils$sOnNewBitmapRunnable$1.INSTANCE;

    public static final IconShape generateIconShape(int i, Path path) {
        ShapeRenderer shapeRenderer;
        float f = i;
        float f2 = 2;
        int iMax = Math.max((int) Math.ceil(0.035f * f), Math.round(((1 - IconNormalizer.ICON_VISIBLE_AREA_FACTOR) * f) / f2));
        noteNewBitmapCreated();
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(i, i);
        int iSave = canvasBeginRecording.save();
        float f3 = iMax;
        canvasBeginRecording.translate(f3, f3);
        Path path2 = new Path(path);
        Matrix matrix = new Matrix();
        float f4 = i;
        float f5 = 0.0f;
        float f6 = i - (iMax * 2);
        matrix.setRectToRect(new RectF(0.0f, 0.0f, f4, f4), new RectF(0.0f, 0.0f, f6, f6), Matrix.ScaleToFit.CENTER);
        path2.transform(matrix);
        new ShadowGenerator(i).addPathShadow(path2, canvasBeginRecording);
        canvasBeginRecording.restoreToCount(iSave);
        picture.endRecording();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(picture);
        int i2 = 1000;
        Region region = new Region(0, 0, 1000, 1000);
        Path path3 = new Path();
        Matrix matrix2 = new Matrix();
        float f7 = 1000;
        float f8 = f7 / f;
        matrix2.setScale(f8, f8);
        path.transform(matrix2, path3);
        Region region2 = new Region();
        region2.setPath(path3, region);
        Path path4 = new Path();
        Region region3 = new Region();
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        float f9 = -1.0f;
        while (i4 < 21) {
            path4.reset();
            float f10 = f5;
            float f11 = i4 / 20;
            float f12 = (f11 * f7) / f2;
            int i5 = i4;
            path4.addRoundRect(0.0f, 0.0f, 1000.0f, 1000.0f, f12, f12, Path.Direction.CW);
            region3.setPath(path4, region);
            region3.op(region2, Region.Op.XOR);
            RegionIterator regionIterator = new RegionIterator(region3);
            Rect rect = new Rect();
            int iHeight = 0;
            while (regionIterator.next(rect)) {
                iHeight = (rect.height() * rect.width()) + iHeight;
            }
            if (iHeight < i3) {
                f9 = f11;
                i3 = iHeight;
            }
            i4 = i5 + 1;
            f5 = f10;
            i2 = 1000;
        }
        float f13 = f5;
        float f14 = i3 < i2 ? f9 : -1.0f;
        bitmapCreateBitmap.getClass();
        if (f14 >= 1.0f) {
            ShapeRenderer.CircleRenderer circleRenderer = new ShapeRenderer.CircleRenderer();
            circleRenderer.r = f / f2;
            VarHandle.storeStoreFence();
            shapeRenderer = circleRenderer;
        } else if (f14 >= f13) {
            ShapeRenderer.RoundedRectRenderer roundedRectRenderer = new ShapeRenderer.RoundedRectRenderer();
            roundedRectRenderer.size = f;
            roundedRectRenderer.r = (f14 * f) / f2;
            VarHandle.storeStoreFence();
            shapeRenderer = roundedRectRenderer;
        } else {
            ShapeRenderer.PathRenderer pathRenderer = new ShapeRenderer.PathRenderer(1);
            noteNewBitmapCreated();
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap2).drawPath(path, new Paint(1));
            pathRenderer.path = bitmapCreateBitmap2.extractAlpha();
            VarHandle.storeStoreFence();
            shapeRenderer = pathRenderer;
        }
        return new IconShape(i, path, bitmapCreateBitmap, shapeRenderer);
    }

    public static ColorFilter getColorMultipliedFilter(int i, ColorFilter colorFilter) {
        if (Color.alpha(i) == 0) {
            return colorFilter;
        }
        if (colorFilter == null) {
            return new BlendModeColorFilter(i, BlendMode.SRC_IN);
        }
        if (colorFilter instanceof BlendModeColorFilter) {
            BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) colorFilter;
            BlendMode mode = blendModeColorFilter.getMode();
            BlendMode blendMode = BlendMode.SRC_IN;
            if (mode == blendMode) {
                return new BlendModeColorFilter(ColorUtils.compositeColors(blendModeColorFilter.getColor(), i), blendMode);
            }
        }
        if (!(colorFilter instanceof ColorMatrixColorFilter)) {
            noteNewBitmapCreated();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            paint.setColor(i);
            paint.setColorFilter(colorFilter);
            canvas.drawPaint(paint);
            return new BlendModeColorFilter(bitmapCreateBitmap.getPixel(0, 0), BlendMode.SRC_IN);
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        ((ColorMatrixColorFilter) colorFilter).getColorMatrix(colorMatrix);
        float[] array = colorMatrix.getArray();
        int[] iArr = new int[4];
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = i2 * 5;
            iArr[i2] = RangesKt.coerceIn((int) ((Color.alpha(i) * array[i3 + 3]) + (Color.blue(i) * array[i3 + 2]) + (Color.green(i) * array[i3 + 1]) + (Color.red(i) * array[i3]) + array[i3 + 4]), 0, 255);
        }
        return new BlendModeColorFilter(Color.argb(iArr[3], iArr[0], iArr[1], iArr[2]), BlendMode.SRC_IN);
    }

    public static final void noteNewBitmapCreated() {
        sOnNewBitmapRunnable.getClass();
    }
}
