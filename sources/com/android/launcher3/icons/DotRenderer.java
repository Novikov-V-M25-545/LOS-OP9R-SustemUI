package com.android.launcher3.icons;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.Rect;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DotRenderer {
    public Bitmap mBackgroundWithShadow;
    public float mBitmapOffset;
    public Paint mCirclePaint;
    public float mCircleRadius;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DrawParams {
        public Rect iconBounds;
        public boolean leftAlign;
        public int mDotColor;
        public float scale;
        public IconShapeInfo shapeInfo;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IconShapeInfo extends Record {
        public static final IconShapeInfo DEFAULT;
        public static final IconShapeInfo DEFAULT_NORMALIZED;
        public final PointF leftCornerPosition;
        public final PointF rightCornerPosition;

        static {
            IconShape iconShape = IconShape.EMPTY;
            Path path = iconShape.path;
            float f = iconShape.pathSize;
            PointF pointFM869$$Nest$smgetPathPoint = DotRenderer.m869$$Nest$smgetPathPoint(path, f, -1.0f);
            PointF pointFM869$$Nest$smgetPathPoint2 = DotRenderer.m869$$Nest$smgetPathPoint(path, f, 1.0f);
            DEFAULT = new IconShapeInfo(pointFM869$$Nest$smgetPathPoint, pointFM869$$Nest$smgetPathPoint2);
            float f2 = IconNormalizer.ICON_VISIBLE_AREA_FACTOR;
            DEFAULT_NORMALIZED = new IconShapeInfo(new PointF(AndroidFlingSpline$$ExternalSyntheticOutline0.m(pointFM869$$Nest$smgetPathPoint.x, 0.5f, f2, 0.5f), AndroidFlingSpline$$ExternalSyntheticOutline0.m(pointFM869$$Nest$smgetPathPoint.y, 0.5f, f2, 0.5f)), new PointF(AndroidFlingSpline$$ExternalSyntheticOutline0.m(pointFM869$$Nest$smgetPathPoint2.x, 0.5f, f2, 0.5f), AndroidFlingSpline$$ExternalSyntheticOutline0.m(pointFM869$$Nest$smgetPathPoint2.y, 0.5f, f2, 0.5f)));
        }

        public IconShapeInfo(PointF pointF, PointF pointF2) {
            this.leftCornerPosition = pointF;
            this.rightCornerPosition = pointF2;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof IconShapeInfo)) {
                return false;
            }
            IconShapeInfo iconShapeInfo = (IconShapeInfo) obj;
            return Objects.equals(this.leftCornerPosition, iconShapeInfo.leftCornerPosition) && Objects.equals(this.rightCornerPosition, iconShapeInfo.rightCornerPosition);
        }

        @Override // java.lang.Record
        public final int hashCode() {
            PointF pointF = this.leftCornerPosition;
            PointF pointF2 = this.rightCornerPosition;
            return Objects.hashCode(pointF2) + (Objects.hashCode(pointF) * 31);
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {this.leftCornerPosition, this.rightCornerPosition};
            String[] strArrSplit = "leftCornerPosition;rightCornerPosition".length() == 0 ? new String[0] : "leftCornerPosition;rightCornerPosition".split(";");
            StringBuilder sb = new StringBuilder();
            sb.append(IconShapeInfo.class.getSimpleName());
            sb.append("[");
            for (int i = 0; i < strArrSplit.length; i++) {
                sb.append(strArrSplit[i]);
                sb.append("=");
                sb.append(objArr[i]);
                if (i != strArrSplit.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: -$$Nest$smgetPathPoint, reason: not valid java name */
    public static PointF m869$$Nest$smgetPathPoint(Path path, float f, float f2) {
        float f3 = f / 2.0f;
        float f4 = (f2 * f3) + f3;
        Path path2 = new Path();
        path2.moveTo(f3, f3);
        path2.lineTo((f2 * 1.0f) + f4, 0.0f);
        path2.lineTo(f4, -1.0f);
        path2.close();
        path2.op(path, Path.Op.INTERSECT);
        float[] fArr = new float[2];
        new PathMeasure(path2, false).getPosTan(0.0f, fArr, null);
        return new PointF(fArr[0] / f, fArr[1] / f);
    }
}
