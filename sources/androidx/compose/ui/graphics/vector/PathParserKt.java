package androidx.compose.ui.graphics.vector;

import android.graphics.Path;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.vector.PathNode;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PathParserKt {
    public static final void drawArc(AndroidPath androidPath, double d, double d2, double d3, double d4, double d5, double d6, double d7, boolean z, boolean z2) {
        double d8;
        double d9;
        double d10 = (d7 / ((double) 180)) * 3.141592653589793d;
        double dCos = Math.cos(d10);
        double dSin = Math.sin(d10);
        double dM = CubicBezierEasing$$ExternalSyntheticOutline0.m(d2, dSin, d * dCos, d5);
        double dM2 = CubicBezierEasing$$ExternalSyntheticOutline0.m(d2, dCos, (-d) * dSin, d6);
        double dM3 = CubicBezierEasing$$ExternalSyntheticOutline0.m(d4, dSin, d3 * dCos, d5);
        double dM4 = CubicBezierEasing$$ExternalSyntheticOutline0.m(d4, dCos, (-d3) * dSin, d6);
        double d11 = dM - dM3;
        double d12 = dM2 - dM4;
        double d13 = 2;
        double d14 = (dM + dM3) / d13;
        double d15 = (dM2 + dM4) / d13;
        double d16 = (d12 * d12) + (d11 * d11);
        if (d16 == 0.0d) {
            return;
        }
        double d17 = (1.0d / d16) - 0.25d;
        if (d17 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d16) / 1.99999d);
            drawArc(androidPath, d, d2, d3, d4, d5 * dSqrt, d6 * dSqrt, d7, z, z2);
            return;
        }
        double dSqrt2 = Math.sqrt(d17);
        double d18 = d11 * dSqrt2;
        double d19 = dSqrt2 * d12;
        if (z == z2) {
            d8 = d14 - d19;
            d9 = d15 + d18;
        } else {
            d8 = d14 + d19;
            d9 = d15 - d18;
        }
        double dAtan2 = Math.atan2(dM2 - d9, dM - d8);
        double dAtan22 = Math.atan2(dM4 - d9, dM3 - d8) - dAtan2;
        if (z2 != (dAtan22 >= 0.0d)) {
            dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
        }
        double d20 = d8 * d5;
        double d21 = d9 * d6;
        double d22 = (d20 * dCos) - (d21 * dSin);
        double d23 = (d21 * dCos) + (d20 * dSin);
        double d24 = 4;
        int iCeil = (int) Math.ceil(Math.abs((dAtan22 * d24) / 3.141592653589793d));
        double dCos2 = Math.cos(d10);
        double dSin2 = Math.sin(d10);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d25 = -d5;
        double d26 = d25 * dCos2;
        double d27 = d6 * dSin2;
        double d28 = (d26 * dSin3) - (d27 * dCos3);
        double d29 = d25 * dSin2;
        double d30 = d6 * dCos2;
        double d31 = dAtan22 / ((double) iCeil);
        double d32 = d;
        double d33 = (dCos3 * d30) + (dSin3 * d29);
        int i = 0;
        double d34 = dAtan2;
        double d35 = d2;
        while (i < iCeil) {
            double d36 = d34 + d31;
            double dSin4 = Math.sin(d36);
            double dCos4 = Math.cos(d36);
            double d37 = d32;
            d32 = (((d5 * dCos2) * dCos4) + d22) - (d27 * dSin4);
            double d38 = d13;
            double d39 = (d30 * dSin4) + (d5 * dSin2 * dCos4) + d23;
            double d40 = (d26 * dSin4) - (d27 * dCos4);
            double d41 = (dCos4 * d30) + (dSin4 * d29);
            double d42 = d36 - d34;
            double dTan = Math.tan(d42 / d38);
            double dSqrt3 = ((Math.sqrt(((3.0d * dTan) * dTan) + d24) - ((double) 1)) * Math.sin(d42)) / ((double) 3);
            int i2 = i;
            androidPath.internalPath.cubicTo((float) ((d28 * dSqrt3) + d37), (float) ((d33 * dSqrt3) + d35), (float) (d32 - (dSqrt3 * d40)), (float) (d39 - (dSqrt3 * d41)), (float) d32, (float) d39);
            i = i2 + 1;
            d31 = d31;
            d35 = d39;
            iCeil = iCeil;
            d24 = d24;
            d34 = d36;
            d33 = d41;
            d28 = d40;
            d13 = d38;
        }
    }

    public static final AndroidPath toPath(List list, AndroidPath androidPath) {
        int i;
        float f;
        int i2;
        PathNode pathNode;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        List list2 = list;
        AndroidPath androidPath2 = androidPath;
        Path.FillType fillType = androidPath2.internalPath.getFillType();
        Path.FillType fillType2 = Path.FillType.EVEN_ODD;
        int i3 = 0;
        boolean z = fillType == fillType2;
        androidPath2.internalPath.rewind();
        Path path = androidPath2.internalPath;
        if (!z) {
            fillType2 = Path.FillType.WINDING;
        }
        path.setFillType(fillType2);
        PathNode pathNode2 = list2.isEmpty() ? PathNode.Close.INSTANCE : (PathNode) list2.get(0);
        int size = list2.size();
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        float f20 = 0.0f;
        while (i3 < size) {
            PathNode pathNode3 = (PathNode) list2.get(i3);
            if (pathNode3 instanceof PathNode.Close) {
                androidPath2.close();
                i = size;
                f = f14;
                i2 = i3;
                pathNode = pathNode3;
                f15 = f19;
                f17 = f15;
                f16 = f20;
                f18 = f16;
            } else {
                if (pathNode3 instanceof PathNode.RelativeMoveTo) {
                    PathNode.RelativeMoveTo relativeMoveTo = (PathNode.RelativeMoveTo) pathNode3;
                    float f21 = relativeMoveTo.dx;
                    f15 += f21;
                    float f22 = relativeMoveTo.dy;
                    f16 += f22;
                    androidPath2.internalPath.rMoveTo(f21, f22);
                    i = size;
                    f = f14;
                    i2 = i3;
                    f19 = f15;
                    f20 = f16;
                } else if (pathNode3 instanceof PathNode.MoveTo) {
                    PathNode.MoveTo moveTo = (PathNode.MoveTo) pathNode3;
                    f15 = moveTo.x;
                    float f23 = moveTo.y;
                    androidPath2.moveTo(f15, f23);
                    f16 = f23;
                    f20 = f16;
                    i = size;
                    f = f14;
                    i2 = i3;
                    f19 = f15;
                } else {
                    if (pathNode3 instanceof PathNode.RelativeLineTo) {
                        PathNode.RelativeLineTo relativeLineTo = (PathNode.RelativeLineTo) pathNode3;
                        float f24 = relativeLineTo.dy;
                        float f25 = relativeLineTo.dx;
                        androidPath2.internalPath.rLineTo(f25, f24);
                        f15 += f25;
                        f16 += f24;
                    } else {
                        if (pathNode3 instanceof PathNode.LineTo) {
                            PathNode.LineTo lineTo = (PathNode.LineTo) pathNode3;
                            float f26 = lineTo.y;
                            f2 = lineTo.x;
                            androidPath2.lineTo(f2, f26);
                            i = size;
                            f = f14;
                            i2 = i3;
                            f16 = f26;
                            pathNode = pathNode3;
                        } else if (pathNode3 instanceof PathNode.RelativeHorizontalTo) {
                            float f27 = ((PathNode.RelativeHorizontalTo) pathNode3).dx;
                            androidPath2.internalPath.rLineTo(f27, f14);
                            f15 += f27;
                        } else if (pathNode3 instanceof PathNode.HorizontalTo) {
                            float f28 = ((PathNode.HorizontalTo) pathNode3).x;
                            androidPath2.lineTo(f28, f16);
                            f15 = f28;
                        } else {
                            if (pathNode3 instanceof PathNode.RelativeVerticalTo) {
                                f13 = ((PathNode.RelativeVerticalTo) pathNode3).dy;
                                androidPath2.internalPath.rLineTo(f14, f13);
                            } else if (pathNode3 instanceof PathNode.VerticalTo) {
                                float f29 = ((PathNode.VerticalTo) pathNode3).y;
                                androidPath2.lineTo(f15, f29);
                                f16 = f29;
                            } else if (pathNode3 instanceof PathNode.RelativeCurveTo) {
                                PathNode.RelativeCurveTo relativeCurveTo = (PathNode.RelativeCurveTo) pathNode3;
                                androidPath2.internalPath.rCubicTo(relativeCurveTo.dx1, relativeCurveTo.dy1, relativeCurveTo.dx2, relativeCurveTo.dy2, relativeCurveTo.dx3, relativeCurveTo.dy3);
                                f17 = relativeCurveTo.dx2 + f15;
                                f18 = relativeCurveTo.dy2 + f16;
                                f15 += relativeCurveTo.dx3;
                                f13 = relativeCurveTo.dy3;
                            } else {
                                if (pathNode3 instanceof PathNode.CurveTo) {
                                    PathNode.CurveTo curveTo = (PathNode.CurveTo) pathNode3;
                                    androidPath2.internalPath.cubicTo(curveTo.x1, curveTo.y1, curveTo.x2, curveTo.y2, curveTo.x3, curveTo.y3);
                                    f7 = curveTo.x2;
                                    f8 = curveTo.y2;
                                    f9 = curveTo.x3;
                                    f10 = curveTo.y3;
                                } else if (pathNode3 instanceof PathNode.RelativeReflectiveCurveTo) {
                                    if (pathNode2.isCurve) {
                                        f11 = f15 - f17;
                                        f12 = f16 - f18;
                                    } else {
                                        f11 = f14;
                                        f12 = f11;
                                    }
                                    PathNode.RelativeReflectiveCurveTo relativeReflectiveCurveTo = (PathNode.RelativeReflectiveCurveTo) pathNode3;
                                    androidPath2.internalPath.rCubicTo(f11, f12, relativeReflectiveCurveTo.dx1, relativeReflectiveCurveTo.dy1, relativeReflectiveCurveTo.dx2, relativeReflectiveCurveTo.dy2);
                                    f17 = relativeReflectiveCurveTo.dx1 + f15;
                                    f18 = relativeReflectiveCurveTo.dy1 + f16;
                                    f15 += relativeReflectiveCurveTo.dx2;
                                    f13 = relativeReflectiveCurveTo.dy2;
                                } else if (pathNode3 instanceof PathNode.ReflectiveCurveTo) {
                                    if (pathNode2.isCurve) {
                                        float f30 = 2;
                                        f15 = (f15 * f30) - f17;
                                        f16 = (f30 * f16) - f18;
                                    }
                                    PathNode.ReflectiveCurveTo reflectiveCurveTo = (PathNode.ReflectiveCurveTo) pathNode3;
                                    androidPath2.internalPath.cubicTo(f15, f16, reflectiveCurveTo.x1, reflectiveCurveTo.y1, reflectiveCurveTo.x2, reflectiveCurveTo.y2);
                                    f7 = reflectiveCurveTo.x1;
                                    f8 = reflectiveCurveTo.y1;
                                    f9 = reflectiveCurveTo.x2;
                                    f10 = reflectiveCurveTo.y2;
                                } else if (pathNode3 instanceof PathNode.RelativeQuadTo) {
                                    PathNode.RelativeQuadTo relativeQuadTo = (PathNode.RelativeQuadTo) pathNode3;
                                    float f31 = relativeQuadTo.dy2;
                                    float f32 = relativeQuadTo.dx2;
                                    float f33 = relativeQuadTo.dy1;
                                    float f34 = relativeQuadTo.dx1;
                                    androidPath2.internalPath.rQuadTo(f34, f33, f32, f31);
                                    float f35 = f34 + f15;
                                    float f36 = f33 + f16;
                                    f15 += f32;
                                    f16 += f31;
                                    f17 = f35;
                                    i = size;
                                    f = f14;
                                    i2 = i3;
                                    pathNode = pathNode3;
                                    f18 = f36;
                                } else {
                                    if (pathNode3 instanceof PathNode.QuadTo) {
                                        PathNode.QuadTo quadTo = (PathNode.QuadTo) pathNode3;
                                        float f37 = quadTo.y2;
                                        float f38 = quadTo.x2;
                                        f6 = quadTo.y1;
                                        f5 = quadTo.x1;
                                        androidPath2.internalPath.quadTo(f5, f6, f38, f37);
                                        f16 = f37;
                                        f15 = f38;
                                    } else if (pathNode3 instanceof PathNode.RelativeReflectiveQuadTo) {
                                        if (pathNode2.isQuad) {
                                            f3 = f15 - f17;
                                            f4 = f16 - f18;
                                        } else {
                                            f3 = f14;
                                            f4 = f3;
                                        }
                                        PathNode.RelativeReflectiveQuadTo relativeReflectiveQuadTo = (PathNode.RelativeReflectiveQuadTo) pathNode3;
                                        float f39 = relativeReflectiveQuadTo.dy;
                                        float f40 = relativeReflectiveQuadTo.dx;
                                        androidPath2.internalPath.rQuadTo(f3, f4, f40, f39);
                                        f5 = f3 + f15;
                                        f6 = f4 + f16;
                                        f15 += f40;
                                        f16 += f39;
                                    } else if (pathNode3 instanceof PathNode.ReflectiveQuadTo) {
                                        if (pathNode2.isQuad) {
                                            float f41 = 2;
                                            f15 = (f15 * f41) - f17;
                                            f16 = (f41 * f16) - f18;
                                        }
                                        PathNode.ReflectiveQuadTo reflectiveQuadTo = (PathNode.ReflectiveQuadTo) pathNode3;
                                        float f42 = reflectiveQuadTo.y;
                                        f2 = reflectiveQuadTo.x;
                                        androidPath2.internalPath.quadTo(f15, f16, f2, f42);
                                        i = size;
                                        f = f14;
                                        i2 = i3;
                                        f18 = f16;
                                        f16 = f42;
                                        pathNode = pathNode3;
                                        f17 = f15;
                                    } else if (pathNode3 instanceof PathNode.RelativeArcTo) {
                                        PathNode.RelativeArcTo relativeArcTo = (PathNode.RelativeArcTo) pathNode3;
                                        float f43 = relativeArcTo.arcStartDx + f15;
                                        float f44 = relativeArcTo.arcStartDy + f16;
                                        i = size;
                                        i2 = i3;
                                        f = 0.0f;
                                        drawArc(androidPath, f15, f16, f43, f44, relativeArcTo.horizontalEllipseRadius, relativeArcTo.verticalEllipseRadius, relativeArcTo.theta, relativeArcTo.isMoreThanHalf, relativeArcTo.isPositiveArc);
                                        f15 = f43;
                                        f17 = f15;
                                        f16 = f44;
                                        f18 = f16;
                                        pathNode = pathNode3;
                                    } else {
                                        i = size;
                                        f = f14;
                                        i2 = i3;
                                        if (!(pathNode3 instanceof PathNode.ArcTo)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        PathNode.ArcTo arcTo = (PathNode.ArcTo) pathNode3;
                                        float f45 = arcTo.arcStartY;
                                        float f46 = arcTo.arcStartX;
                                        pathNode = pathNode3;
                                        drawArc(androidPath, f15, f16, f46, f45, arcTo.horizontalEllipseRadius, arcTo.verticalEllipseRadius, arcTo.theta, arcTo.isMoreThanHalf, arcTo.isPositiveArc);
                                        f16 = f45;
                                        f18 = f16;
                                        f15 = f46;
                                        f17 = f15;
                                    }
                                    i = size;
                                    f = f14;
                                    i2 = i3;
                                    f18 = f6;
                                    pathNode = pathNode3;
                                    f17 = f5;
                                }
                                float f47 = f9;
                                f17 = f7;
                                f15 = f47;
                                i = size;
                                f = f14;
                                i2 = i3;
                                f18 = f8;
                                pathNode = pathNode3;
                                f16 = f10;
                            }
                            f16 += f13;
                        }
                        f15 = f2;
                    }
                    i = size;
                    f = f14;
                    i2 = i3;
                }
                pathNode = pathNode3;
            }
            i3 = i2 + 1;
            list2 = list;
            androidPath2 = androidPath;
            size = i;
            pathNode2 = pathNode;
            f14 = f;
        }
        return androidPath;
    }
}
