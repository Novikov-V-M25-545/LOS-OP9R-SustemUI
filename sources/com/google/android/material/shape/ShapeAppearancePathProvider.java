package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.google.android.material.shadow.ShadowRenderer;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapePath;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShapeAppearancePathProvider {
    public final ShapePath[] cornerPaths = new ShapePath[4];
    public final Matrix[] cornerTransforms = new Matrix[4];
    public final Matrix[] edgeTransforms = new Matrix[4];
    public final PointF pointF = new PointF();
    public final Path overlappedEdgePath = new Path();
    public final Path boundsPath = new Path();
    public final ShapePath shapePath = new ShapePath();
    public final float[] scratch = new float[2];
    public final float[] scratch2 = new float[2];
    public final Path edgePath = new Path();
    public final Path cornerPath = new Path();
    public final boolean edgeIntersectionCheckEnabled = true;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Lazy {
        public static final ShapeAppearancePathProvider INSTANCE = new ShapeAppearancePathProvider();
    }

    public ShapeAppearancePathProvider() {
        for (int i = 0; i < 4; i++) {
            this.cornerPaths[i] = new ShapePath();
            this.cornerTransforms[i] = new Matrix();
            this.edgeTransforms[i] = new Matrix();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.BitSet] */
    public final void calculatePath(ShapeAppearanceModel shapeAppearanceModel, float[] fArr, float f, RectF rectF, MaterialShapeDrawable.AnonymousClass1 anonymousClass1, Path path) {
        float[] fArr2;
        int i;
        ShapePath[] shapePathArr;
        int i2;
        char c;
        EdgeTreatment edgeTreatment;
        boolean z;
        CornerSize cornerSize;
        RectF rectF2 = rectF;
        path.rewind();
        this.overlappedEdgePath.rewind();
        this.boundsPath.rewind();
        this.boundsPath.addRect(rectF2, Path.Direction.CW);
        ?? r6 = 0;
        int i3 = 0;
        while (true) {
            fArr2 = this.scratch;
            i = 4;
            shapePathArr = this.cornerPaths;
            i2 = 1;
            if (i3 >= 4) {
                break;
            }
            if (fArr == null) {
                cornerSize = i3 != 1 ? i3 != 2 ? i3 != 3 ? shapeAppearanceModel.topRightCornerSize : shapeAppearanceModel.topLeftCornerSize : shapeAppearanceModel.bottomLeftCornerSize : shapeAppearanceModel.bottomRightCornerSize;
            } else {
                float f2 = fArr[i3];
                ClampedCornerSize clampedCornerSize = new ClampedCornerSize();
                clampedCornerSize.target = f2;
                VarHandle.storeStoreFence();
                cornerSize = clampedCornerSize;
            }
            CornerTreatment cornerTreatment = i3 != 1 ? i3 != 2 ? i3 != 3 ? shapeAppearanceModel.topRightCorner : shapeAppearanceModel.topLeftCorner : shapeAppearanceModel.bottomLeftCorner : shapeAppearanceModel.bottomRightCorner;
            ShapePath shapePath = shapePathArr[i3];
            cornerTreatment.getClass();
            cornerTreatment.getCornerPath(shapePath, f, cornerSize.getCornerSize(rectF2));
            int i4 = i3 + 1;
            float f3 = (i4 % 4) * 90;
            this.cornerTransforms[i3].reset();
            PointF pointF = this.pointF;
            if (i3 == 1) {
                pointF.set(rectF2.right, rectF2.bottom);
            } else if (i3 == 2) {
                pointF.set(rectF2.left, rectF2.bottom);
            } else if (i3 != 3) {
                pointF.set(rectF2.right, rectF2.top);
            } else {
                pointF.set(rectF2.left, rectF2.top);
            }
            Matrix matrix = this.cornerTransforms[i3];
            PointF pointF2 = this.pointF;
            matrix.setTranslate(pointF2.x, pointF2.y);
            this.cornerTransforms[i3].preRotate(f3);
            ShapePath shapePath2 = shapePathArr[i3];
            fArr2[0] = shapePath2.endX;
            fArr2[1] = shapePath2.endY;
            this.cornerTransforms[i3].mapPoints(fArr2);
            this.edgeTransforms[i3].reset();
            this.edgeTransforms[i3].setTranslate(fArr2[0], fArr2[1]);
            this.edgeTransforms[i3].preRotate(f3);
            i3 = i4;
        }
        int i5 = 0;
        while (i5 < i) {
            ShapePath shapePath3 = shapePathArr[i5];
            fArr2[r6] = shapePath3.startX;
            fArr2[i2] = shapePath3.startY;
            this.cornerTransforms[i5].mapPoints(fArr2);
            if (i5 == 0) {
                path.moveTo(fArr2[r6], fArr2[i2]);
            } else {
                path.lineTo(fArr2[r6], fArr2[i2]);
            }
            shapePathArr[i5].applyToPath(this.cornerTransforms[i5], path);
            if (anonymousClass1 != null) {
                ShapePath shapePath4 = shapePathArr[i5];
                Matrix matrix2 = this.cornerTransforms[i5];
                MaterialShapeDrawable materialShapeDrawable = anonymousClass1.this$0;
                ?? r8 = materialShapeDrawable.containsIncompatibleShadowOp;
                shapePath4.getClass();
                r8.set(i5, r6);
                ShapePath.ShadowCompatOperation[] shadowCompatOperationArr = materialShapeDrawable.cornerShadowOperation;
                shapePath4.addConnectingShadowIfNecessary(shapePath4.endShadowAngle);
                shadowCompatOperationArr[i5] = new ShapePath.ShadowCompatOperation() { // from class: com.google.android.material.shape.ShapePath.1
                    public final /* synthetic */ List val$operations;
                    public final /* synthetic */ Matrix val$transformCopy;

                    public AnonymousClass1(List list, Matrix matrix3) {
                        list = list;
                        matrix = matrix3;
                    }

                    @Override // com.google.android.material.shape.ShapePath.ShadowCompatOperation
                    public final void draw(Matrix matrix3, ShadowRenderer shadowRenderer, int i6, Canvas canvas) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((ShadowCompatOperation) it.next()).draw(matrix, shadowRenderer, i6, canvas);
                        }
                    }
                };
            }
            int i6 = i5 + 1;
            int i7 = i6 % 4;
            ShapePath shapePath5 = shapePathArr[i5];
            fArr2[r6] = shapePath5.endX;
            fArr2[i2] = shapePath5.endY;
            this.cornerTransforms[i5].mapPoints(fArr2);
            ShapePath shapePath6 = shapePathArr[i7];
            float f4 = shapePath6.startX;
            ?? r16 = r6;
            float[] fArr3 = this.scratch2;
            fArr3[r16 == true ? 1 : 0] = f4;
            fArr3[i2] = shapePath6.startY;
            this.cornerTransforms[i7].mapPoints(fArr3);
            float[] fArr4 = fArr2;
            float fMax = Math.max(((float) Math.hypot(fArr2[r16 == true ? 1 : 0] - fArr3[r16 == true ? 1 : 0], fArr2[i2] - fArr3[i2])) - 0.001f, 0.0f);
            ShapePath shapePath7 = shapePathArr[i5];
            fArr4[r16 == true ? 1 : 0] = shapePath7.endX;
            fArr4[i2] = shapePath7.endY;
            this.cornerTransforms[i5].mapPoints(fArr4);
            float fAbs = (i5 == i2 || i5 == 3) ? Math.abs(rectF2.centerX() - fArr4[r16 == true ? 1 : 0]) : Math.abs(rectF2.centerY() - fArr4[i2]);
            ShapePath shapePath8 = this.shapePath;
            shapePath8.reset(0.0f, 0.0f, 270.0f, 0.0f);
            if (i5 == i2) {
                c = 3;
                edgeTreatment = shapeAppearanceModel.bottomEdge;
            } else if (i5 != 2) {
                c = 3;
                edgeTreatment = i5 != 3 ? shapeAppearanceModel.rightEdge : shapeAppearanceModel.topEdge;
            } else {
                c = 3;
                edgeTreatment = shapeAppearanceModel.leftEdge;
            }
            edgeTreatment.getEdgePath(fMax, fAbs, f, shapePath8);
            this.edgePath.reset();
            shapePath8.applyToPath(this.edgeTransforms[i5], this.edgePath);
            if (this.edgeIntersectionCheckEnabled && (edgeTreatment.forceIntersection() || pathOverlapsCorner(i5, this.edgePath) || pathOverlapsCorner(i7, this.edgePath))) {
                Path path2 = this.edgePath;
                path2.op(path2, this.boundsPath, Path.Op.DIFFERENCE);
                fArr4[r16 == true ? 1 : 0] = shapePath8.startX;
                fArr4[i2] = shapePath8.startY;
                this.edgeTransforms[i5].mapPoints(fArr4);
                this.overlappedEdgePath.moveTo(fArr4[r16 == true ? 1 : 0], fArr4[i2]);
                shapePath8.applyToPath(this.edgeTransforms[i5], this.overlappedEdgePath);
            } else {
                shapePath8.applyToPath(this.edgeTransforms[i5], path);
            }
            if (anonymousClass1 != null) {
                Matrix matrix3 = this.edgeTransforms[i5];
                MaterialShapeDrawable materialShapeDrawable2 = anonymousClass1.this$0;
                z = r16 == true ? 1 : 0;
                materialShapeDrawable2.containsIncompatibleShadowOp.set(i5 + 4, z);
                ShapePath.ShadowCompatOperation[] shadowCompatOperationArr2 = materialShapeDrawable2.edgeShadowOperation;
                shapePath8.addConnectingShadowIfNecessary(shapePath8.endShadowAngle);
                shadowCompatOperationArr2[i5] = new ShapePath.ShadowCompatOperation() { // from class: com.google.android.material.shape.ShapePath.1
                    public final /* synthetic */ List val$operations;
                    public final /* synthetic */ Matrix val$transformCopy;

                    public AnonymousClass1(List list, Matrix matrix32) {
                        list = list;
                        matrix = matrix32;
                    }

                    @Override // com.google.android.material.shape.ShapePath.ShadowCompatOperation
                    public final void draw(Matrix matrix32, ShadowRenderer shadowRenderer, int i62, Canvas canvas) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((ShadowCompatOperation) it.next()).draw(matrix, shadowRenderer, i62, canvas);
                        }
                    }
                };
            } else {
                z = r16 == true ? 1 : 0;
            }
            rectF2 = rectF;
            i5 = i6;
            r6 = z;
            fArr2 = fArr4;
            i = 4;
            i2 = 1;
        }
        path.close();
        this.overlappedEdgePath.close();
        if (this.overlappedEdgePath.isEmpty()) {
            return;
        }
        path.op(this.overlappedEdgePath, Path.Op.UNION);
    }

    public final boolean pathOverlapsCorner(int i, Path path) {
        this.cornerPath.reset();
        this.cornerPaths[i].applyToPath(this.cornerTransforms[i], this.cornerPath);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.cornerPath.computeBounds(rectF, true);
        path.op(this.cornerPath, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }
}
