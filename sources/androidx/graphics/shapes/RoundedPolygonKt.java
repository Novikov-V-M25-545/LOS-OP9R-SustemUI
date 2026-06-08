package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import androidx.collection.internal.RuntimeHelpersKt;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import androidx.graphics.shapes.Feature;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.collections.builders.ListBuilder;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class RoundedPolygonKt {
    public static final RoundedPolygon RoundedPolygon(float[] fArr, CornerRounding cornerRounding, List list, float f, float f2) {
        ArrayList arrayList;
        List listSingletonList;
        Cubic Cubic;
        CornerRounding cornerRounding2;
        Float fValueOf = Float.valueOf(1.0f);
        if (fArr.length < 6) {
            throw new IllegalArgumentException("Polygons must have at least 3 vertices");
        }
        int i = 2;
        int i2 = 1;
        if (fArr.length % 2 == 1) {
            throw new IllegalArgumentException("The vertices array should have even size");
        }
        if (list != null && list.size() * 2 != fArr.length) {
            throw new IllegalArgumentException("perVertexRounding list should be either null or the same size as the number of vertices (vertices.size / 2)");
        }
        ArrayList arrayList2 = new ArrayList();
        int length = fArr.length / 2;
        ArrayList arrayList3 = new ArrayList();
        int i3 = 0;
        while (i3 < length) {
            if (list == null || (cornerRounding2 = (CornerRounding) list.get(i3)) == null) {
                cornerRounding2 = cornerRounding;
            }
            int i4 = (((i3 + length) - i2) % length) * i;
            int i5 = i3 + 1;
            int i6 = (i5 % length) * i;
            int i7 = i;
            long jM2constructorimpl = FloatFloatPair.m2constructorimpl(fArr[i4], fArr[i4 + i2]);
            int i8 = i3 * 2;
            int i9 = i2;
            int i10 = length;
            long jM2constructorimpl2 = FloatFloatPair.m2constructorimpl(fArr[i8], fArr[i8 + i2]);
            CornerRounding cornerRounding3 = cornerRounding2;
            long jM2constructorimpl3 = FloatFloatPair.m2constructorimpl(fArr[i6], fArr[i6 + 1]);
            RoundedCorner roundedCorner = new RoundedCorner();
            roundedCorner.p0 = jM2constructorimpl;
            roundedCorner.p1 = jM2constructorimpl2;
            roundedCorner.p2 = jM2constructorimpl3;
            long jM809minusybeJwSQ = PointKt.m809minusybeJwSQ(jM2constructorimpl, jM2constructorimpl2);
            long jM809minusybeJwSQ2 = PointKt.m809minusybeJwSQ(jM2constructorimpl3, jM2constructorimpl2);
            float fM806getDistanceDnnuFBc = PointKt.m806getDistanceDnnuFBc(jM809minusybeJwSQ);
            float fM806getDistanceDnnuFBc2 = PointKt.m806getDistanceDnnuFBc(jM809minusybeJwSQ2);
            if (fM806getDistanceDnnuFBc <= 0.0f || fM806getDistanceDnnuFBc2 <= 0.0f) {
                roundedCorner.d1 = FloatFloatPair.m2constructorimpl(0.0f, 0.0f);
                roundedCorner.d2 = FloatFloatPair.m2constructorimpl(0.0f, 0.0f);
                roundedCorner.cornerRadius = 0.0f;
                roundedCorner.smoothing = 0.0f;
                roundedCorner.expectedRoundCut = 0.0f;
            } else {
                long jM804divso9K2fw = PointKt.m804divso9K2fw(fM806getDistanceDnnuFBc, jM809minusybeJwSQ);
                roundedCorner.d1 = jM804divso9K2fw;
                long jM804divso9K2fw2 = PointKt.m804divso9K2fw(fM806getDistanceDnnuFBc2, jM809minusybeJwSQ2);
                roundedCorner.d2 = jM804divso9K2fw2;
                float f3 = cornerRounding3 != null ? cornerRounding3.radius : 0.0f;
                roundedCorner.cornerRadius = f3;
                roundedCorner.smoothing = cornerRounding3 != null ? cornerRounding3.smoothing : 0.0f;
                float fM805dotProductybeJwSQ = PointKt.m805dotProductybeJwSQ(jM804divso9K2fw, jM804divso9K2fw2);
                float f4 = i9;
                float f5 = Utils.FloatPi;
                float fSqrt = (float) Math.sqrt(f4 - (fM805dotProductybeJwSQ * fM805dotProductybeJwSQ));
                roundedCorner.expectedRoundCut = ((double) fSqrt) > 0.001d ? ((fM805dotProductybeJwSQ + f4) * f3) / fSqrt : 0.0f;
            }
            roundedCorner.center = FloatFloatPair.m2constructorimpl(0.0f, 0.0f);
            VarHandle.storeStoreFence();
            arrayList3.add(roundedCorner);
            i3 = i5;
            i = i7;
            length = i10;
            i2 = 1;
        }
        int i11 = i;
        IntRange intRangeUntil = RangesKt.until(0, length);
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator it = intRangeUntil.iterator();
        while (((IntProgressionIterator) it).hasNext) {
            int iNextInt = ((IntIterator) it).nextInt();
            int i12 = (iNextInt + 1) % length;
            float f6 = ((RoundedCorner) arrayList3.get(iNextInt)).expectedRoundCut + ((RoundedCorner) arrayList3.get(i12)).expectedRoundCut;
            float expectedCut = ((RoundedCorner) arrayList3.get(i12)).getExpectedCut() + ((RoundedCorner) arrayList3.get(iNextInt)).getExpectedCut();
            int i13 = iNextInt * 2;
            float f7 = fArr[i13];
            float f8 = fArr[i13 + 1];
            int i14 = i12 * 2;
            float f9 = f7 - fArr[i14];
            float f10 = f8 - fArr[i14 + 1];
            float f11 = Utils.FloatPi;
            float fSqrt2 = (float) Math.sqrt((f10 * f10) + (f9 * f9));
            arrayList4.add(f6 > fSqrt2 ? new Pair(Float.valueOf(fSqrt2 / f6), Float.valueOf(0.0f)) : expectedCut > fSqrt2 ? new Pair(fValueOf, Float.valueOf((fSqrt2 - f6) / (expectedCut - f6))) : new Pair(fValueOf, fValueOf));
        }
        int i15 = 0;
        while (i15 < length) {
            int i16 = i11;
            float[] fArrCopyOf = new float[i16];
            int i17 = 0;
            int i18 = 0;
            while (i17 < i16) {
                Pair pair = (Pair) arrayList4.get((((i15 + length) - 1) + i17) % length);
                float fM = AndroidFlingSpline$$ExternalSyntheticOutline0.m(((RoundedCorner) arrayList3.get(i15)).getExpectedCut(), ((RoundedCorner) arrayList3.get(i15)).expectedRoundCut, ((Number) pair.component2()).floatValue(), ((RoundedCorner) arrayList3.get(i15)).expectedRoundCut * ((Number) pair.component1()).floatValue());
                int i19 = i18 + 1;
                if (fArrCopyOf.length < i19) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, Math.max(i19, (fArrCopyOf.length * 3) / 2));
                }
                fArrCopyOf[i18] = fM;
                i17++;
                i18 = i19;
                i16 = 2;
            }
            RoundedCorner roundedCorner2 = (RoundedCorner) arrayList3.get(i15);
            if (i18 <= 0) {
                RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
                throw null;
            }
            float f12 = fArrCopyOf[0];
            if (1 >= i18) {
                RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
                throw null;
            }
            float f13 = fArrCopyOf[1];
            long j = roundedCorner2.d2;
            ArrayList arrayList5 = arrayList2;
            long j2 = roundedCorner2.d1;
            float f14 = roundedCorner2.cornerRadius;
            int i20 = i15;
            long j3 = roundedCorner2.p1;
            float fMin = Math.min(f12, f13);
            float f15 = roundedCorner2.expectedRoundCut;
            if (f15 < 1.0E-4f || fMin < 1.0E-4f || f14 < 1.0E-4f) {
                arrayList = arrayList4;
                roundedCorner2.center = j3;
                float fM807getXDnnuFBc = PointKt.m807getXDnnuFBc(j3);
                float fM808getYDnnuFBc = PointKt.m808getYDnnuFBc(j3);
                float fM807getXDnnuFBc2 = PointKt.m807getXDnnuFBc(j3);
                float fM808getYDnnuFBc2 = PointKt.m808getYDnnuFBc(j3);
                listSingletonList = Collections.singletonList(CubicKt.Cubic(fM807getXDnnuFBc, fM808getYDnnuFBc, Utils.interpolate(fM807getXDnnuFBc, fM807getXDnnuFBc2, 0.33333334f), Utils.interpolate(fM808getYDnnuFBc, fM808getYDnnuFBc2, 0.33333334f), Utils.interpolate(fM807getXDnnuFBc, fM807getXDnnuFBc2, 0.6666667f), Utils.interpolate(fM808getYDnnuFBc, fM808getYDnnuFBc2, 0.6666667f), fM807getXDnnuFBc2, fM808getYDnnuFBc2));
            } else {
                float fMin2 = Math.min(fMin, f15);
                float fCalculateActualSmoothingValue = roundedCorner2.calculateActualSmoothingValue(f12);
                float fCalculateActualSmoothingValue2 = roundedCorner2.calculateActualSmoothingValue(f13);
                float f16 = (f14 * fMin2) / f15;
                float f17 = Utils.FloatPi;
                float fSqrt3 = (float) Math.sqrt((fMin2 * fMin2) + (f16 * f16));
                long jM804divso9K2fw3 = PointKt.m804divso9K2fw(2.0f, PointKt.m810plusybeJwSQ(j2, j));
                float fM806getDistanceDnnuFBc3 = PointKt.m806getDistanceDnnuFBc(jM804divso9K2fw3);
                arrayList = arrayList4;
                if (fM806getDistanceDnnuFBc3 <= 0.0f) {
                    throw new IllegalArgumentException("Can't get the direction of a 0-length vector");
                }
                roundedCorner2.center = PointKt.m810plusybeJwSQ(j3, PointKt.m811timesso9K2fw(fSqrt3, PointKt.m804divso9K2fw(fM806getDistanceDnnuFBc3, jM804divso9K2fw3)));
                long jM810plusybeJwSQ = PointKt.m810plusybeJwSQ(j3, PointKt.m811timesso9K2fw(fMin2, j2));
                long jM810plusybeJwSQ2 = PointKt.m810plusybeJwSQ(j3, PointKt.m811timesso9K2fw(fMin2, j));
                Cubic cubicM812computeFlankingCurveoAJzIJU = RoundedCorner.m812computeFlankingCurveoAJzIJU(fMin2, fCalculateActualSmoothingValue, roundedCorner2.p1, roundedCorner2.p0, jM810plusybeJwSQ, jM810plusybeJwSQ2, roundedCorner2.center, f16);
                Cubic cubicM812computeFlankingCurveoAJzIJU2 = RoundedCorner.m812computeFlankingCurveoAJzIJU(fMin2, fCalculateActualSmoothingValue2, roundedCorner2.p1, roundedCorner2.p2, jM810plusybeJwSQ2, jM810plusybeJwSQ, roundedCorner2.center, f16);
                float anchor1X = cubicM812computeFlankingCurveoAJzIJU2.getAnchor1X();
                float anchor1Y = cubicM812computeFlankingCurveoAJzIJU2.getAnchor1Y();
                float[] fArr2 = cubicM812computeFlankingCurveoAJzIJU2.points;
                Cubic Cubic2 = CubicKt.Cubic(anchor1X, anchor1Y, fArr2[4], fArr2[5], fArr2[2], fArr2[3], fArr2[0], fArr2[1]);
                float fM807getXDnnuFBc3 = PointKt.m807getXDnnuFBc(roundedCorner2.center);
                float fM808getYDnnuFBc3 = PointKt.m808getYDnnuFBc(roundedCorner2.center);
                float anchor1X2 = cubicM812computeFlankingCurveoAJzIJU.getAnchor1X();
                float anchor1Y2 = cubicM812computeFlankingCurveoAJzIJU.getAnchor1Y();
                float[] fArr3 = Cubic2.points;
                float f18 = fArr3[0];
                float f19 = fArr3[1];
                long jDirectionVector = Utils.directionVector(anchor1X2 - fM807getXDnnuFBc3, anchor1Y2 - fM808getYDnnuFBc3);
                float f20 = f18 - fM807getXDnnuFBc3;
                float f21 = f19 - fM808getYDnnuFBc3;
                long jDirectionVector2 = Utils.directionVector(f20, f21);
                long jM2constructorimpl4 = FloatFloatPair.m2constructorimpl(-PointKt.m808getYDnnuFBc(jDirectionVector), PointKt.m807getXDnnuFBc(jDirectionVector));
                long jM2constructorimpl5 = FloatFloatPair.m2constructorimpl(-PointKt.m808getYDnnuFBc(jDirectionVector2), PointKt.m807getXDnnuFBc(jDirectionVector2));
                boolean z = (PointKt.m808getYDnnuFBc(jM2constructorimpl4) * f21) + (PointKt.m807getXDnnuFBc(jM2constructorimpl4) * f20) >= 0.0f;
                float fM805dotProductybeJwSQ2 = PointKt.m805dotProductybeJwSQ(jDirectionVector, jDirectionVector2);
                if (fM805dotProductybeJwSQ2 > 0.999f) {
                    Cubic = CubicKt.Cubic(anchor1X2, anchor1Y2, Utils.interpolate(anchor1X2, f18, 0.33333334f), Utils.interpolate(anchor1Y2, f19, 0.33333334f), Utils.interpolate(anchor1X2, f18, 0.6666667f), Utils.interpolate(anchor1Y2, f19, 0.6666667f), f18, f19);
                } else {
                    float fSqrt4 = (((((float) Math.sqrt(2 * r6)) - ((float) Math.sqrt(r10 - (fM805dotProductybeJwSQ2 * fM805dotProductybeJwSQ2)))) * ((((float) Math.sqrt((r11 * r11) + (r10 * r10))) * 4.0f) / 3.0f)) / (1 - fM805dotProductybeJwSQ2)) * (z ? 1.0f : -1.0f);
                    Cubic = CubicKt.Cubic(anchor1X2, anchor1Y2, (PointKt.m807getXDnnuFBc(jM2constructorimpl4) * fSqrt4) + anchor1X2, (PointKt.m808getYDnnuFBc(jM2constructorimpl4) * fSqrt4) + anchor1Y2, f18 - (PointKt.m807getXDnnuFBc(jM2constructorimpl5) * fSqrt4), f19 - (PointKt.m808getYDnnuFBc(jM2constructorimpl5) * fSqrt4), f18, f19);
                }
                listSingletonList = Arrays.asList(cubicM812computeFlankingCurveoAJzIJU, Cubic, Cubic2);
            }
            arrayList5.add(listSingletonList);
            i15 = i20 + 1;
            arrayList2 = arrayList5;
            arrayList4 = arrayList;
            i11 = 2;
        }
        ArrayList arrayList6 = arrayList2;
        ArrayList arrayList7 = new ArrayList();
        int i21 = 0;
        while (i21 < length) {
            int i22 = i21 + 1;
            int i23 = i22 % length;
            int i24 = i21 * 2;
            long jM2constructorimpl6 = FloatFloatPair.m2constructorimpl(fArr[i24], fArr[i24 + 1]);
            int i25 = (((i21 + length) - 1) % length) * 2;
            long jM2constructorimpl7 = FloatFloatPair.m2constructorimpl(fArr[i25], fArr[i25 + 1]);
            int i26 = i23 * 2;
            long jM2constructorimpl8 = FloatFloatPair.m2constructorimpl(fArr[i26], fArr[i26 + 1]);
            float f22 = Utils.FloatPi;
            long jM809minusybeJwSQ3 = PointKt.m809minusybeJwSQ(jM2constructorimpl6, jM2constructorimpl7);
            long jM809minusybeJwSQ4 = PointKt.m809minusybeJwSQ(jM2constructorimpl8, jM2constructorimpl6);
            arrayList7.add(new Feature.Corner((List) arrayList6.get(i21), (PointKt.m808getYDnnuFBc(jM809minusybeJwSQ4) * PointKt.m807getXDnnuFBc(jM809minusybeJwSQ3)) - (PointKt.m807getXDnnuFBc(jM809minusybeJwSQ4) * PointKt.m808getYDnnuFBc(jM809minusybeJwSQ3)) > 0.0f));
            float anchor1X3 = ((Cubic) CollectionsKt.last((List) arrayList6.get(i21))).getAnchor1X();
            float anchor1Y3 = ((Cubic) CollectionsKt.last((List) arrayList6.get(i21))).getAnchor1Y();
            float f23 = ((Cubic) CollectionsKt.first((List) arrayList6.get(i23))).points[0];
            float f24 = ((Cubic) CollectionsKt.first((List) arrayList6.get(i23))).points[1];
            arrayList7.add(new Feature.Edge(Collections.singletonList(CubicKt.Cubic(anchor1X3, anchor1Y3, Utils.interpolate(anchor1X3, f23, 0.33333334f), Utils.interpolate(anchor1Y3, f24, 0.33333334f), Utils.interpolate(anchor1X3, f23, 0.6666667f), Utils.interpolate(anchor1Y3, f24, 0.6666667f), f23, f24))));
            i21 = i22;
        }
        long jCalculateCenter = (f == Float.MIN_VALUE || f2 == Float.MIN_VALUE) ? calculateCenter(fArr) : FloatFloatPair.m2constructorimpl(f, f2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jCalculateCenter >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jCalculateCenter & 4294967295L));
        if (arrayList7.size() < 2) {
            throw new IllegalArgumentException("Polygons must have at least 2 features");
        }
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int size = arrayList7.size();
        int i27 = 0;
        while (i27 < size) {
            Object obj = arrayList7.get(i27);
            i27++;
            for (Cubic cubic : ((Feature) obj).cubics) {
                listBuilderCreateListBuilder.add(Float.valueOf(cubic.points[0]));
                listBuilderCreateListBuilder.add(Float.valueOf(cubic.points[1]));
            }
        }
        float[] floatArray = CollectionsKt.toFloatArray(listBuilderCreateListBuilder.build());
        if (Float.isNaN(fIntBitsToFloat)) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (calculateCenter(floatArray) >> 32));
        }
        if (Float.isNaN(fIntBitsToFloat2)) {
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (calculateCenter(floatArray) & 4294967295L));
        }
        return new RoundedPolygon(FloatFloatPair.m2constructorimpl(fIntBitsToFloat, fIntBitsToFloat2), arrayList7);
    }

    public static final long calculateCenter(float[] fArr) {
        float f = 0.0f;
        int i = 0;
        float f2 = 0.0f;
        while (i < fArr.length) {
            int i2 = i + 1;
            f += fArr[i];
            i += 2;
            f2 += fArr[i2];
        }
        return FloatFloatPair.m2constructorimpl(f / (fArr.length / 2), f2 / (fArr.length / 2));
    }

    public static final RoundedPolygon RoundedPolygon(int i, float f, CornerRounding cornerRounding, List list) {
        float[] fArr = new float[i * 2];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            long jM810plusybeJwSQ = PointKt.m810plusybeJwSQ(Utils.m813radialToCartesianL6JJ3z0$default(f, (Utils.FloatPi / i) * 2 * i3), FloatFloatPair.m2constructorimpl(0.0f, 0.0f));
            int i4 = i2 + 1;
            fArr[i2] = PointKt.m807getXDnnuFBc(jM810plusybeJwSQ);
            i2 += 2;
            fArr[i4] = PointKt.m808getYDnnuFBc(jM810plusybeJwSQ);
        }
        return RoundedPolygon(fArr, cornerRounding, list, 0.0f, 0.0f);
    }
}
