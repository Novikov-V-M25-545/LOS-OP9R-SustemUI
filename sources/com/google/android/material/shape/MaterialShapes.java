package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.graphics.shapes.CornerRounding;
import androidx.graphics.shapes.Cubic;
import androidx.graphics.shapes.PointKt;
import androidx.graphics.shapes.RoundedPolygon;
import androidx.graphics.shapes.RoundedPolygonKt;
import androidx.graphics.shapes.ShapesKt;
import androidx.graphics.shapes.Shapes_androidKt;
import androidx.graphics.shapes.Utils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MaterialShapes {
    public static final RoundedPolygon COOKIE_4;
    public static final RoundedPolygon COOKIE_9;
    public static final RoundedPolygon OVAL;
    public static final RoundedPolygon PENTAGON;
    public static final RoundedPolygon PILL;
    public static final RoundedPolygon SOFT_BURST;
    public static final RoundedPolygon SUNNY;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VertexAndRounding {
        public final CornerRounding rounding;
        public final PointF vertex;

        public VertexAndRounding(PointF pointF) {
            this(pointF, CornerRounding.Unrounded);
        }

        public VertexAndRounding(PointF pointF, CornerRounding cornerRounding) {
            this.vertex = pointF;
            this.rounding = cornerRounding;
        }
    }

    static {
        CornerRounding cornerRounding = new CornerRounding(0.15f, 0.0f);
        CornerRounding cornerRounding2 = new CornerRounding(0.2f, 0.0f);
        CornerRounding cornerRounding3 = new CornerRounding(0.3f, 0.0f);
        CornerRounding cornerRounding4 = new CornerRounding(0.5f, 0.0f);
        CornerRounding cornerRounding5 = new CornerRounding(1.0f, 0.0f);
        normalize(RoundedPolygonKt.RoundedPolygon((14 & 1) != 0 ? 8 : 10, 1.0f / ((float) Math.cos(Utils.FloatPi / 14)), new CornerRounding(2), null));
        float f = 2;
        float f2 = 1.0f / f;
        float f3 = 0.0f - f2;
        float f4 = f2 + 0.0f;
        normalize(RoundedPolygonKt.RoundedPolygon(new float[]{f4, f4, f3, f4, f3, f3, f4, f3}, cornerRounding3, null, 0.0f, 0.0f));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VertexAndRounding(new PointF(0.926f, 0.97f), new CornerRounding(0.189f, 0.811f)));
        arrayList.add(new VertexAndRounding(new PointF(-0.021f, 0.967f), new CornerRounding(0.187f, 0.057f)));
        normalize(customPolygon(2, arrayList, false));
        CornerRounding cornerRounding6 = CornerRounding.Unrounded;
        normalize(Shapes_androidKt.transformed(RoundedPolygonKt.RoundedPolygon(4, 1.0f, cornerRounding6, Arrays.asList(cornerRounding5, cornerRounding5, cornerRounding2, cornerRounding2)), createRotationMatrix(-135.0f)));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new VertexAndRounding(new PointF(1.0f, 1.0f), new CornerRounding(0.148f, 0.417f)));
        arrayList2.add(new VertexAndRounding(new PointF(0.0f, 1.0f), new CornerRounding(0.151f, 0.0f)));
        arrayList2.add(new VertexAndRounding(new PointF(0.0f, 0.0f), new CornerRounding(0.148f, 0.0f)));
        arrayList2.add(new VertexAndRounding(new PointF(0.978f, 0.02f), new CornerRounding(0.803f, 0.0f)));
        normalize(customPolygon(1, arrayList2, false));
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new VertexAndRounding(new PointF(0.5f, 0.892f), new CornerRounding(0.313f, 0.0f)));
        arrayList3.add(new VertexAndRounding(new PointF(-0.216f, 1.05f), new CornerRounding(0.207f, 0.0f)));
        arrayList3.add(new VertexAndRounding(new PointF(0.499f, -0.16f), new CornerRounding(0.215f, 1.0f)));
        arrayList3.add(new VertexAndRounding(new PointF(1.225f, 1.06f), new CornerRounding(0.211f, 0.0f)));
        normalize(customPolygon(1, arrayList3, false));
        float f5 = 1.6f / f;
        float f6 = 0.0f - f5;
        float f7 = f5 + 0.0f;
        normalize(RoundedPolygonKt.RoundedPolygon(new float[]{f7, f4, f6, f4, f6, f3, f7, f3}, cornerRounding6, Arrays.asList(cornerRounding2, cornerRounding2, cornerRounding5, cornerRounding5), 0.0f, 0.0f));
        RoundedPolygon RoundedPolygon = RoundedPolygonKt.RoundedPolygon((14 & 1) != 0 ? 8 : 10, 1.0f / ((float) Math.cos(Utils.FloatPi / 15)), new CornerRounding(2), null);
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, 0.64f);
        OVAL = normalize(Shapes_androidKt.transformed(Shapes_androidKt.transformed(RoundedPolygon, matrix), createRotationMatrix(-45.0f)));
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(new VertexAndRounding(new PointF(0.961f, 0.039f), new CornerRounding(0.426f, 0.0f)));
        arrayList4.add(new VertexAndRounding(new PointF(1.001f, 0.428f)));
        arrayList4.add(new VertexAndRounding(new PointF(1.0f, 0.609f), cornerRounding5));
        PILL = normalize(customPolygon(2, arrayList4, true));
        normalize(Shapes_androidKt.transformed(RoundedPolygonKt.RoundedPolygon(3, 1.0f, cornerRounding2, null), createRotationMatrix(-90.0f)));
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(new VertexAndRounding(new PointF(0.5f, 1.096f), new CornerRounding(0.151f, 0.524f)));
        arrayList5.add(new VertexAndRounding(new PointF(0.04f, 0.5f), new CornerRounding(0.159f, 0.0f)));
        normalize(customPolygon(2, arrayList5, false));
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(new VertexAndRounding(new PointF(0.171f, 0.841f), new CornerRounding(0.159f, 0.0f)));
        arrayList6.add(new VertexAndRounding(new PointF(-0.02f, 0.5f), new CornerRounding(0.14f, 0.0f)));
        arrayList6.add(new VertexAndRounding(new PointF(0.17f, 0.159f), new CornerRounding(0.159f, 0.0f)));
        normalize(customPolygon(2, arrayList6, false));
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(new VertexAndRounding(new PointF(0.5f, -0.009f), new CornerRounding(0.172f, 0.0f)));
        PENTAGON = normalize(customPolygon(5, arrayList7, false));
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(new VertexAndRounding(new PointF(0.499f, 1.023f), new CornerRounding(0.241f, 0.778f)));
        arrayList8.add(new VertexAndRounding(new PointF(-0.005f, 0.792f), new CornerRounding(0.208f, 0.0f)));
        arrayList8.add(new VertexAndRounding(new PointF(0.073f, 0.258f), new CornerRounding(0.228f, 0.0f)));
        arrayList8.add(new VertexAndRounding(new PointF(0.433f, -0.0f), new CornerRounding(0.491f, 0.0f)));
        normalize(Shapes_androidKt.transformed(customPolygon(1, arrayList8, true), createRotationMatrix(-90.0f)));
        SUNNY = normalize(ShapesKt.star(8, 0.8f, cornerRounding));
        ArrayList arrayList9 = new ArrayList();
        arrayList9.add(new VertexAndRounding(new PointF(0.5f, 1.08f), new CornerRounding(0.085f, 0.0f)));
        arrayList9.add(new VertexAndRounding(new PointF(0.358f, 0.843f), new CornerRounding(0.085f, 0.0f)));
        normalize(customPolygon(8, arrayList9, false));
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(new VertexAndRounding(new PointF(1.237f, 1.236f), new CornerRounding(0.258f, 0.0f)));
        arrayList10.add(new VertexAndRounding(new PointF(0.5f, 0.918f), new CornerRounding(0.233f, 0.0f)));
        COOKIE_4 = normalize(customPolygon(4, arrayList10, false));
        ArrayList arrayList11 = new ArrayList();
        arrayList11.add(new VertexAndRounding(new PointF(0.723f, 0.884f), new CornerRounding(0.394f, 0.0f)));
        arrayList11.add(new VertexAndRounding(new PointF(0.5f, 1.099f), new CornerRounding(0.398f, 0.0f)));
        normalize(customPolygon(6, arrayList11, false));
        normalize(Shapes_androidKt.transformed(ShapesKt.star(7, 0.75f, cornerRounding4), createRotationMatrix(-90.0f)));
        COOKIE_9 = normalize(Shapes_androidKt.transformed(ShapesKt.star(9, 0.8f, cornerRounding4), createRotationMatrix(-90.0f)));
        normalize(Shapes_androidKt.transformed(ShapesKt.star(12, 0.8f, cornerRounding4), createRotationMatrix(-90.0f)));
        ArrayList arrayList12 = new ArrayList();
        arrayList12.add(new VertexAndRounding(new PointF(0.5f, 0.0f), cornerRounding5));
        arrayList12.add(new VertexAndRounding(new PointF(1.0f, 0.0f), cornerRounding5));
        arrayList12.add(new VertexAndRounding(new PointF(1.0f, 1.14f), new CornerRounding(0.254f, 0.106f)));
        arrayList12.add(new VertexAndRounding(new PointF(0.575f, 0.906f), new CornerRounding(0.253f, 0.0f)));
        normalize(customPolygon(1, arrayList12, true));
        ArrayList arrayList13 = new ArrayList();
        arrayList13.add(new VertexAndRounding(new PointF(0.5f, 0.074f)));
        arrayList13.add(new VertexAndRounding(new PointF(0.725f, -0.099f), new CornerRounding(0.476f, 0.0f)));
        normalize(customPolygon(4, arrayList13, true));
        ArrayList arrayList14 = new ArrayList();
        arrayList14.add(new VertexAndRounding(new PointF(0.5f, 0.036f)));
        arrayList14.add(new VertexAndRounding(new PointF(0.758f, -0.101f), new CornerRounding(0.209f, 0.0f)));
        normalize(customPolygon(8, arrayList14, false));
        ArrayList arrayList15 = new ArrayList();
        arrayList15.add(new VertexAndRounding(new PointF(0.5f, -0.006f), new CornerRounding(0.006f, 0.0f)));
        arrayList15.add(new VertexAndRounding(new PointF(0.592f, 0.158f), new CornerRounding(0.006f, 0.0f)));
        normalize(customPolygon(12, arrayList15, false));
        ArrayList arrayList16 = new ArrayList();
        arrayList16.add(new VertexAndRounding(new PointF(0.193f, 0.277f), new CornerRounding(0.053f, 0.0f)));
        arrayList16.add(new VertexAndRounding(new PointF(0.176f, 0.055f), new CornerRounding(0.053f, 0.0f)));
        SOFT_BURST = normalize(customPolygon(10, arrayList16, false));
        ArrayList arrayList17 = new ArrayList();
        arrayList17.add(new VertexAndRounding(new PointF(0.457f, 0.296f), new CornerRounding(0.007f, 0.0f)));
        arrayList17.add(new VertexAndRounding(new PointF(0.5f, -0.051f), new CornerRounding(0.007f, 0.0f)));
        normalize(customPolygon(15, arrayList17, false));
        ArrayList arrayList18 = new ArrayList();
        arrayList18.add(new VertexAndRounding(new PointF(0.733f, 0.454f)));
        arrayList18.add(new VertexAndRounding(new PointF(0.839f, 0.437f), new CornerRounding(0.532f, 0.0f)));
        arrayList18.add(new VertexAndRounding(new PointF(0.949f, 0.449f), new CornerRounding(0.439f, 1.0f)));
        arrayList18.add(new VertexAndRounding(new PointF(0.998f, 0.478f), new CornerRounding(0.174f, 0.0f)));
        normalize(customPolygon(16, arrayList18, true));
        ArrayList arrayList19 = new ArrayList();
        arrayList19.add(new VertexAndRounding(new PointF(0.37f, 0.187f)));
        arrayList19.add(new VertexAndRounding(new PointF(0.416f, 0.049f), new CornerRounding(0.381f, 0.0f)));
        arrayList19.add(new VertexAndRounding(new PointF(0.479f, 0.0f), new CornerRounding(0.095f, 0.0f)));
        normalize(customPolygon(8, arrayList19, true));
        ArrayList arrayList20 = new ArrayList();
        arrayList20.add(new VertexAndRounding(new PointF(0.5f, 0.053f)));
        arrayList20.add(new VertexAndRounding(new PointF(0.545f, -0.04f), new CornerRounding(0.405f, 0.0f)));
        arrayList20.add(new VertexAndRounding(new PointF(0.67f, -0.035f), new CornerRounding(0.426f, 0.0f)));
        arrayList20.add(new VertexAndRounding(new PointF(0.717f, 0.066f), new CornerRounding(0.574f, 0.0f)));
        arrayList20.add(new VertexAndRounding(new PointF(0.722f, 0.128f)));
        arrayList20.add(new VertexAndRounding(new PointF(0.777f, 0.002f), new CornerRounding(0.36f, 0.0f)));
        arrayList20.add(new VertexAndRounding(new PointF(0.914f, 0.149f), new CornerRounding(0.66f, 0.0f)));
        arrayList20.add(new VertexAndRounding(new PointF(0.926f, 0.289f), new CornerRounding(0.66f, 0.0f)));
        arrayList20.add(new VertexAndRounding(new PointF(0.881f, 0.346f)));
        arrayList20.add(new VertexAndRounding(new PointF(0.94f, 0.344f), new CornerRounding(0.126f, 0.0f)));
        arrayList20.add(new VertexAndRounding(new PointF(1.003f, 0.437f), new CornerRounding(0.255f, 0.0f)));
        RoundedPolygon roundedPolygonCustomPolygon = customPolygon(2, arrayList20, true);
        Matrix matrix2 = new Matrix();
        matrix2.setScale(1.0f, 0.742f);
        normalize(Shapes_androidKt.transformed(roundedPolygonCustomPolygon, matrix2));
        ArrayList arrayList21 = new ArrayList();
        arrayList21.add(new VertexAndRounding(new PointF(0.87f, 0.13f), new CornerRounding(0.146f, 0.0f)));
        arrayList21.add(new VertexAndRounding(new PointF(0.818f, 0.357f)));
        arrayList21.add(new VertexAndRounding(new PointF(1.0f, 0.332f), new CornerRounding(0.853f, 0.0f)));
        normalize(customPolygon(4, arrayList21, true));
        ArrayList arrayList22 = new ArrayList();
        arrayList22.add(new VertexAndRounding(new PointF(0.5f, 0.0f)));
        arrayList22.add(new VertexAndRounding(new PointF(0.704f, 0.0f)));
        arrayList22.add(new VertexAndRounding(new PointF(0.704f, 0.065f)));
        arrayList22.add(new VertexAndRounding(new PointF(0.843f, 0.065f)));
        arrayList22.add(new VertexAndRounding(new PointF(0.843f, 0.148f)));
        arrayList22.add(new VertexAndRounding(new PointF(0.926f, 0.148f)));
        arrayList22.add(new VertexAndRounding(new PointF(0.926f, 0.296f)));
        arrayList22.add(new VertexAndRounding(new PointF(1.0f, 0.296f)));
        normalize(customPolygon(2, arrayList22, true));
        ArrayList arrayList23 = new ArrayList();
        arrayList23.add(new VertexAndRounding(new PointF(0.11f, 0.5f)));
        arrayList23.add(new VertexAndRounding(new PointF(0.113f, 0.0f)));
        arrayList23.add(new VertexAndRounding(new PointF(0.287f, 0.0f)));
        arrayList23.add(new VertexAndRounding(new PointF(0.287f, 0.087f)));
        arrayList23.add(new VertexAndRounding(new PointF(0.421f, 0.087f)));
        arrayList23.add(new VertexAndRounding(new PointF(0.421f, 0.17f)));
        arrayList23.add(new VertexAndRounding(new PointF(0.56f, 0.17f)));
        arrayList23.add(new VertexAndRounding(new PointF(0.56f, 0.265f)));
        arrayList23.add(new VertexAndRounding(new PointF(0.674f, 0.265f)));
        arrayList23.add(new VertexAndRounding(new PointF(0.675f, 0.344f)));
        arrayList23.add(new VertexAndRounding(new PointF(0.789f, 0.344f)));
        arrayList23.add(new VertexAndRounding(new PointF(0.789f, 0.439f)));
        arrayList23.add(new VertexAndRounding(new PointF(0.888f, 0.439f)));
        normalize(customPolygon(1, arrayList23, true));
        ArrayList arrayList24 = new ArrayList();
        arrayList24.add(new VertexAndRounding(new PointF(0.796f, 0.5f)));
        arrayList24.add(new VertexAndRounding(new PointF(0.853f, 0.518f), cornerRounding5));
        arrayList24.add(new VertexAndRounding(new PointF(0.992f, 0.631f), cornerRounding5));
        arrayList24.add(new VertexAndRounding(new PointF(0.968f, 1.0f), cornerRounding5));
        normalize(customPolygon(2, arrayList24, true));
        ArrayList arrayList25 = new ArrayList();
        arrayList25.add(new VertexAndRounding(new PointF(0.5f, 0.268f), new CornerRounding(0.016f, 0.0f)));
        arrayList25.add(new VertexAndRounding(new PointF(0.792f, -0.066f), new CornerRounding(0.958f, 0.0f)));
        arrayList25.add(new VertexAndRounding(new PointF(1.064f, 0.276f), cornerRounding5));
        arrayList25.add(new VertexAndRounding(new PointF(0.501f, 0.946f), new CornerRounding(0.129f, 0.0f)));
        normalize(customPolygon(1, arrayList25, true));
    }

    public static Matrix createRotationMatrix(float f) {
        Matrix matrix = new Matrix();
        matrix.setRotate(f);
        return matrix;
    }

    public static RoundedPolygon customPolygon(int i, List list, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            VertexAndRounding vertexAndRounding = (VertexAndRounding) it.next();
            vertexAndRounding.vertex.offset(-0.5f, -0.5f);
            PointF pointF = vertexAndRounding.vertex;
            float fAtan2 = (float) Math.atan2(pointF.y, pointF.x);
            PointF pointF2 = vertexAndRounding.vertex;
            float fHypot = (float) Math.hypot(pointF2.x, pointF2.y);
            PointF pointF3 = vertexAndRounding.vertex;
            pointF3.x = fAtan2;
            pointF3.y = fHypot;
        }
        float f = (float) (6.283185307179586d / ((double) i));
        if (z) {
            int i2 = i * 2;
            float f2 = f / 2.0f;
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = 0;
                while (true) {
                    ArrayList arrayList2 = (ArrayList) list;
                    if (i4 < arrayList2.size()) {
                        boolean z2 = i3 % 2 != 0;
                        int size = z2 ? (arrayList2.size() - 1) - i4 : i4;
                        VertexAndRounding vertexAndRounding2 = (VertexAndRounding) arrayList2.get(size);
                        if (size > 0 || !z2) {
                            arrayList.add(new VertexAndRounding(new PointF((i3 * f2) + (z2 ? (((VertexAndRounding) arrayList2.get(0)).vertex.x * 2.0f) + (f2 - vertexAndRounding2.vertex.x) : vertexAndRounding2.vertex.x), vertexAndRounding2.vertex.y), vertexAndRounding2.rounding));
                        }
                        i4++;
                    }
                }
            }
        } else {
            for (int i5 = 0; i5 < i; i5++) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    VertexAndRounding vertexAndRounding3 = (VertexAndRounding) it2.next();
                    arrayList.add(new VertexAndRounding(new PointF((i5 * f) + vertexAndRounding3.vertex.x, vertexAndRounding3.vertex.y), vertexAndRounding3.rounding));
                }
            }
        }
        int size2 = arrayList.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj = arrayList.get(i6);
            i6++;
            VertexAndRounding vertexAndRounding4 = (VertexAndRounding) obj;
            double dCos = Math.cos(r4.x) * ((double) vertexAndRounding4.vertex.y);
            double d = 0.5f;
            float f3 = (float) (dCos + d);
            float fSin = (float) ((Math.sin(r6.x) * ((double) vertexAndRounding4.vertex.y)) + d);
            PointF pointF4 = vertexAndRounding4.vertex;
            pointF4.x = f3;
            pointF4.y = fSin;
        }
        float[] fArr = new float[arrayList.size() * 2];
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            int i8 = i7 * 2;
            fArr[i8] = ((VertexAndRounding) arrayList.get(i7)).vertex.x;
            fArr[i8 + 1] = ((VertexAndRounding) arrayList.get(i7)).vertex.y;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            arrayList3.add(((VertexAndRounding) arrayList.get(i9)).rounding);
        }
        return RoundedPolygonKt.RoundedPolygon(fArr, CornerRounding.Unrounded, arrayList3, 0.5f, 0.5f);
    }

    public static RoundedPolygon normalize(RoundedPolygon roundedPolygon, RectF rectF) {
        float[] fArr = new float[4];
        long j = roundedPolygon.center;
        ListBuilder listBuilder = roundedPolygon.cubics;
        int size = listBuilder.getSize();
        float fMax = 0.0f;
        for (int i = 0; i < size; i++) {
            Cubic cubic = (Cubic) listBuilder.get(i);
            float fM807getXDnnuFBc = cubic.points[0] - PointKt.m807getXDnnuFBc(j);
            float fM808getYDnnuFBc = cubic.points[1] - PointKt.m808getYDnnuFBc(j);
            float f = Utils.FloatPi;
            long jM802pointOnCurveOOQOV4g$graphics_shapes = cubic.m802pointOnCurveOOQOV4g$graphics_shapes(0.5f);
            float fM807getXDnnuFBc2 = PointKt.m807getXDnnuFBc(jM802pointOnCurveOOQOV4g$graphics_shapes) - PointKt.m807getXDnnuFBc(j);
            float fM808getYDnnuFBc2 = PointKt.m808getYDnnuFBc(jM802pointOnCurveOOQOV4g$graphics_shapes) - PointKt.m808getYDnnuFBc(j);
            fMax = Math.max(fMax, Math.max((fM808getYDnnuFBc * fM808getYDnnuFBc) + (fM807getXDnnuFBc * fM807getXDnnuFBc), (fM808getYDnnuFBc2 * fM808getYDnnuFBc2) + (fM807getXDnnuFBc2 * fM807getXDnnuFBc2)));
        }
        float fSqrt = (float) Math.sqrt(fMax);
        fArr[0] = PointKt.m807getXDnnuFBc(j) - fSqrt;
        fArr[1] = PointKt.m808getYDnnuFBc(j) - fSqrt;
        fArr[2] = PointKt.m807getXDnnuFBc(j) + fSqrt;
        fArr[3] = PointKt.m808getYDnnuFBc(j) + fSqrt;
        RectF rectF2 = new RectF(fArr[0], fArr[1], fArr[2], fArr[3]);
        float fMin = Math.min(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        Matrix matrix = new Matrix();
        matrix.setScale(fMin, fMin);
        matrix.preTranslate(-rectF2.centerX(), -rectF2.centerY());
        matrix.postTranslate(rectF.centerX(), rectF.centerY());
        return Shapes_androidKt.transformed(roundedPolygon, matrix);
    }

    public static RoundedPolygon normalize(RoundedPolygon roundedPolygon) {
        return normalize(roundedPolygon, new RectF(0.0f, 0.0f, 1.0f, 1.0f));
    }
}
