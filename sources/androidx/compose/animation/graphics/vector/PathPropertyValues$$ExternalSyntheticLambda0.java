package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.Transition;
import androidx.compose.ui.graphics.vector.PathNode;
import androidx.compose.ui.util.MathHelpersKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PathPropertyValues$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PathPropertyValues f$0;
    public /* synthetic */ Transition.TransitionAnimationState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objPrevious;
        PathNode reflectiveQuadTo;
        PathNode arcTo;
        PathPropertyValues pathPropertyValues = this.f$0;
        float fFloatValue = ((Number) this.f$1.value$delegate.getValue()).floatValue();
        ArrayList arrayList = (ArrayList) pathPropertyValues.timestamps;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            if (((Timestamp) objPrevious).timeMillis <= fFloatValue) {
                break;
            }
        }
        Timestamp timestamp = (Timestamp) objPrevious;
        if (timestamp == null) {
            timestamp = (Timestamp) CollectionsKt.first(pathPropertyValues.timestamps);
        }
        float f = (fFloatValue - timestamp.timeMillis) / timestamp.durationMillis;
        if (timestamp.repeatCount != 0) {
            int i = 0;
            while (f > 1.0f) {
                f -= 1.0f;
                i++;
            }
            if (timestamp.repeatMode == RepeatMode.Reverse && i % 2 != 0) {
                f = 1.0f - f;
            }
        }
        PropertyValuesHolderPath propertyValuesHolderPath = (PropertyValuesHolderPath) timestamp.holder;
        Iterator it = propertyValuesHolderPath.animatorKeyframes.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (((Keyframe) it.next()).fraction >= f) {
                break;
            }
            i2++;
        }
        int i3 = i2 - 1;
        if (i3 < 0) {
            i3 = 0;
        }
        int i4 = i3 + 1;
        Easing easing = ((Keyframe) ((ArrayList) propertyValuesHolderPath.animatorKeyframes).get(i4)).interpolator;
        float f2 = (f - ((Keyframe) ((ArrayList) propertyValuesHolderPath.animatorKeyframes).get(i3)).fraction) / (((Keyframe) ((ArrayList) propertyValuesHolderPath.animatorKeyframes).get(i4)).fraction - ((Keyframe) ((ArrayList) propertyValuesHolderPath.animatorKeyframes).get(i3)).fraction);
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        float fTransform = easing.transform(f2 <= 1.0f ? f2 : 1.0f);
        List list = (List) ((Keyframe) ((ArrayList) propertyValuesHolderPath.animatorKeyframes).get(i3)).value;
        List list2 = (List) ((Keyframe) ((ArrayList) propertyValuesHolderPath.animatorKeyframes).get(i4)).value;
        int iMin = Math.min(list.size(), list2.size());
        ArrayList arrayList2 = new ArrayList(iMin);
        for (int i5 = 0; i5 < iMin; i5++) {
            Object obj = list.get(i5);
            PathNode pathNode = (PathNode) list2.get(i5);
            PathNode pathNode2 = (PathNode) obj;
            if (pathNode2 instanceof PathNode.RelativeMoveTo) {
                if (!(pathNode instanceof PathNode.RelativeMoveTo)) {
                    throw new IllegalArgumentException("start and stop path nodes have different types");
                }
                PathNode.RelativeMoveTo relativeMoveTo = (PathNode.RelativeMoveTo) pathNode2;
                PathNode.RelativeMoveTo relativeMoveTo2 = (PathNode.RelativeMoveTo) pathNode;
                reflectiveQuadTo = new PathNode.RelativeMoveTo(MathHelpersKt.lerp(relativeMoveTo.dx, relativeMoveTo2.dx, fTransform), MathHelpersKt.lerp(relativeMoveTo.dy, relativeMoveTo2.dy, fTransform));
            } else if (pathNode2 instanceof PathNode.MoveTo) {
                if (!(pathNode instanceof PathNode.MoveTo)) {
                    throw new IllegalArgumentException("start and stop path nodes have different types");
                }
                PathNode.MoveTo moveTo = (PathNode.MoveTo) pathNode2;
                PathNode.MoveTo moveTo2 = (PathNode.MoveTo) pathNode;
                reflectiveQuadTo = new PathNode.MoveTo(MathHelpersKt.lerp(moveTo.x, moveTo2.x, fTransform), MathHelpersKt.lerp(moveTo.y, moveTo2.y, fTransform));
            } else if (pathNode2 instanceof PathNode.RelativeLineTo) {
                if (!(pathNode instanceof PathNode.RelativeLineTo)) {
                    throw new IllegalArgumentException("start and stop path nodes have different types");
                }
                PathNode.RelativeLineTo relativeLineTo = (PathNode.RelativeLineTo) pathNode2;
                PathNode.RelativeLineTo relativeLineTo2 = (PathNode.RelativeLineTo) pathNode;
                reflectiveQuadTo = new PathNode.RelativeLineTo(MathHelpersKt.lerp(relativeLineTo.dx, relativeLineTo2.dx, fTransform), MathHelpersKt.lerp(relativeLineTo.dy, relativeLineTo2.dy, fTransform));
            } else if (pathNode2 instanceof PathNode.LineTo) {
                if (!(pathNode instanceof PathNode.LineTo)) {
                    throw new IllegalArgumentException("start and stop path nodes have different types");
                }
                PathNode.LineTo lineTo = (PathNode.LineTo) pathNode2;
                PathNode.LineTo lineTo2 = (PathNode.LineTo) pathNode;
                reflectiveQuadTo = new PathNode.LineTo(MathHelpersKt.lerp(lineTo.x, lineTo2.x, fTransform), MathHelpersKt.lerp(lineTo.y, lineTo2.y, fTransform));
            } else if (pathNode2 instanceof PathNode.RelativeHorizontalTo) {
                if (!(pathNode instanceof PathNode.RelativeHorizontalTo)) {
                    throw new IllegalArgumentException("start and stop path nodes have different types");
                }
                reflectiveQuadTo = new PathNode.RelativeHorizontalTo(MathHelpersKt.lerp(((PathNode.RelativeHorizontalTo) pathNode2).dx, ((PathNode.RelativeHorizontalTo) pathNode).dx, fTransform));
            } else if (pathNode2 instanceof PathNode.HorizontalTo) {
                if (!(pathNode instanceof PathNode.HorizontalTo)) {
                    throw new IllegalArgumentException("start and stop path nodes have different types");
                }
                reflectiveQuadTo = new PathNode.HorizontalTo(MathHelpersKt.lerp(((PathNode.HorizontalTo) pathNode2).x, ((PathNode.HorizontalTo) pathNode).x, fTransform));
            } else if (pathNode2 instanceof PathNode.RelativeVerticalTo) {
                if (!(pathNode instanceof PathNode.RelativeVerticalTo)) {
                    throw new IllegalArgumentException("start and stop path nodes have different types");
                }
                reflectiveQuadTo = new PathNode.RelativeVerticalTo(MathHelpersKt.lerp(((PathNode.RelativeVerticalTo) pathNode2).dy, ((PathNode.RelativeVerticalTo) pathNode).dy, fTransform));
            } else if (!(pathNode2 instanceof PathNode.VerticalTo)) {
                if (pathNode2 instanceof PathNode.RelativeCurveTo) {
                    if (!(pathNode instanceof PathNode.RelativeCurveTo)) {
                        throw new IllegalArgumentException("start and stop path nodes have different types");
                    }
                    PathNode.RelativeCurveTo relativeCurveTo = (PathNode.RelativeCurveTo) pathNode2;
                    PathNode.RelativeCurveTo relativeCurveTo2 = (PathNode.RelativeCurveTo) pathNode;
                    arcTo = new PathNode.RelativeCurveTo(MathHelpersKt.lerp(relativeCurveTo.dx1, relativeCurveTo2.dx1, fTransform), MathHelpersKt.lerp(relativeCurveTo.dy1, relativeCurveTo2.dy1, fTransform), MathHelpersKt.lerp(relativeCurveTo.dx2, relativeCurveTo2.dx2, fTransform), MathHelpersKt.lerp(relativeCurveTo.dy2, relativeCurveTo2.dy2, fTransform), MathHelpersKt.lerp(relativeCurveTo.dx3, relativeCurveTo2.dx3, fTransform), MathHelpersKt.lerp(relativeCurveTo.dy3, relativeCurveTo2.dy3, fTransform));
                } else if (pathNode2 instanceof PathNode.CurveTo) {
                    if (!(pathNode instanceof PathNode.CurveTo)) {
                        throw new IllegalArgumentException("start and stop path nodes have different types");
                    }
                    PathNode.CurveTo curveTo = (PathNode.CurveTo) pathNode2;
                    PathNode.CurveTo curveTo2 = (PathNode.CurveTo) pathNode;
                    arcTo = new PathNode.CurveTo(MathHelpersKt.lerp(curveTo.x1, curveTo2.x1, fTransform), MathHelpersKt.lerp(curveTo.y1, curveTo2.y1, fTransform), MathHelpersKt.lerp(curveTo.x2, curveTo2.x2, fTransform), MathHelpersKt.lerp(curveTo.y2, curveTo2.y2, fTransform), MathHelpersKt.lerp(curveTo.x3, curveTo2.x3, fTransform), MathHelpersKt.lerp(curveTo.y3, curveTo2.y3, fTransform));
                } else if (pathNode2 instanceof PathNode.RelativeReflectiveCurveTo) {
                    if (!(pathNode instanceof PathNode.RelativeReflectiveCurveTo)) {
                        throw new IllegalArgumentException("start and stop path nodes have different types");
                    }
                    PathNode.RelativeReflectiveCurveTo relativeReflectiveCurveTo = (PathNode.RelativeReflectiveCurveTo) pathNode2;
                    PathNode.RelativeReflectiveCurveTo relativeReflectiveCurveTo2 = (PathNode.RelativeReflectiveCurveTo) pathNode;
                    reflectiveQuadTo = new PathNode.RelativeReflectiveCurveTo(MathHelpersKt.lerp(relativeReflectiveCurveTo.dx1, relativeReflectiveCurveTo2.dx1, fTransform), MathHelpersKt.lerp(relativeReflectiveCurveTo.dy1, relativeReflectiveCurveTo2.dy1, fTransform), MathHelpersKt.lerp(relativeReflectiveCurveTo.dx2, relativeReflectiveCurveTo2.dx2, fTransform), MathHelpersKt.lerp(relativeReflectiveCurveTo.dy2, relativeReflectiveCurveTo2.dy2, fTransform));
                } else if (pathNode2 instanceof PathNode.ReflectiveCurveTo) {
                    if (!(pathNode instanceof PathNode.ReflectiveCurveTo)) {
                        throw new IllegalArgumentException("start and stop path nodes have different types");
                    }
                    PathNode.ReflectiveCurveTo reflectiveCurveTo = (PathNode.ReflectiveCurveTo) pathNode2;
                    PathNode.ReflectiveCurveTo reflectiveCurveTo2 = (PathNode.ReflectiveCurveTo) pathNode;
                    reflectiveQuadTo = new PathNode.ReflectiveCurveTo(MathHelpersKt.lerp(reflectiveCurveTo.x1, reflectiveCurveTo2.x1, fTransform), MathHelpersKt.lerp(reflectiveCurveTo.y1, reflectiveCurveTo2.y1, fTransform), MathHelpersKt.lerp(reflectiveCurveTo.x2, reflectiveCurveTo2.x2, fTransform), MathHelpersKt.lerp(reflectiveCurveTo.y2, reflectiveCurveTo2.y2, fTransform));
                } else if (pathNode2 instanceof PathNode.RelativeQuadTo) {
                    if (!(pathNode instanceof PathNode.RelativeQuadTo)) {
                        throw new IllegalArgumentException("start and stop path nodes have different types");
                    }
                    PathNode.RelativeQuadTo relativeQuadTo = (PathNode.RelativeQuadTo) pathNode2;
                    PathNode.RelativeQuadTo relativeQuadTo2 = (PathNode.RelativeQuadTo) pathNode;
                    reflectiveQuadTo = new PathNode.RelativeQuadTo(MathHelpersKt.lerp(relativeQuadTo.dx1, relativeQuadTo2.dx1, fTransform), MathHelpersKt.lerp(relativeQuadTo.dy1, relativeQuadTo2.dy1, fTransform), MathHelpersKt.lerp(relativeQuadTo.dx2, relativeQuadTo2.dx2, fTransform), MathHelpersKt.lerp(relativeQuadTo.dy2, relativeQuadTo2.dy2, fTransform));
                } else if (pathNode2 instanceof PathNode.QuadTo) {
                    if (!(pathNode instanceof PathNode.QuadTo)) {
                        throw new IllegalArgumentException("start and stop path nodes have different types");
                    }
                    PathNode.QuadTo quadTo = (PathNode.QuadTo) pathNode2;
                    PathNode.QuadTo quadTo2 = (PathNode.QuadTo) pathNode;
                    reflectiveQuadTo = new PathNode.QuadTo(MathHelpersKt.lerp(quadTo.x1, quadTo2.x1, fTransform), MathHelpersKt.lerp(quadTo.y1, quadTo2.y1, fTransform), MathHelpersKt.lerp(quadTo.x2, quadTo2.x2, fTransform), MathHelpersKt.lerp(quadTo.y2, quadTo2.y2, fTransform));
                } else if (pathNode2 instanceof PathNode.RelativeReflectiveQuadTo) {
                    if (!(pathNode instanceof PathNode.RelativeReflectiveQuadTo)) {
                        throw new IllegalArgumentException("start and stop path nodes have different types");
                    }
                    PathNode.RelativeReflectiveQuadTo relativeReflectiveQuadTo = (PathNode.RelativeReflectiveQuadTo) pathNode2;
                    PathNode.RelativeReflectiveQuadTo relativeReflectiveQuadTo2 = (PathNode.RelativeReflectiveQuadTo) pathNode;
                    reflectiveQuadTo = new PathNode.RelativeReflectiveQuadTo(MathHelpersKt.lerp(relativeReflectiveQuadTo.dx, relativeReflectiveQuadTo2.dx, fTransform), MathHelpersKt.lerp(relativeReflectiveQuadTo.dy, relativeReflectiveQuadTo2.dy, fTransform));
                } else if (pathNode2 instanceof PathNode.ReflectiveQuadTo) {
                    if (!(pathNode instanceof PathNode.ReflectiveQuadTo)) {
                        throw new IllegalArgumentException("start and stop path nodes have different types");
                    }
                    PathNode.ReflectiveQuadTo reflectiveQuadTo2 = (PathNode.ReflectiveQuadTo) pathNode2;
                    PathNode.ReflectiveQuadTo reflectiveQuadTo3 = (PathNode.ReflectiveQuadTo) pathNode;
                    reflectiveQuadTo = new PathNode.ReflectiveQuadTo(MathHelpersKt.lerp(reflectiveQuadTo2.x, reflectiveQuadTo3.x, fTransform), MathHelpersKt.lerp(reflectiveQuadTo2.y, reflectiveQuadTo3.y, fTransform));
                } else if (pathNode2 instanceof PathNode.RelativeArcTo) {
                    if (!(pathNode instanceof PathNode.RelativeArcTo)) {
                        throw new IllegalArgumentException("start and stop path nodes have different types");
                    }
                    PathNode.RelativeArcTo relativeArcTo = (PathNode.RelativeArcTo) pathNode2;
                    PathNode.RelativeArcTo relativeArcTo2 = (PathNode.RelativeArcTo) pathNode;
                    arcTo = new PathNode.RelativeArcTo(MathHelpersKt.lerp(relativeArcTo.horizontalEllipseRadius, relativeArcTo2.horizontalEllipseRadius, fTransform), MathHelpersKt.lerp(relativeArcTo.verticalEllipseRadius, relativeArcTo2.verticalEllipseRadius, fTransform), MathHelpersKt.lerp(relativeArcTo.theta, relativeArcTo2.theta, fTransform), relativeArcTo.isMoreThanHalf, relativeArcTo.isPositiveArc, MathHelpersKt.lerp(relativeArcTo.arcStartDx, relativeArcTo2.arcStartDx, fTransform), MathHelpersKt.lerp(relativeArcTo.arcStartDy, relativeArcTo2.arcStartDy, fTransform));
                } else if (!(pathNode2 instanceof PathNode.ArcTo)) {
                    reflectiveQuadTo = PathNode.Close.INSTANCE;
                    if (!Intrinsics.areEqual(pathNode2, reflectiveQuadTo)) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    if (!(pathNode instanceof PathNode.ArcTo)) {
                        throw new IllegalArgumentException("start and stop path nodes have different types");
                    }
                    PathNode.ArcTo arcTo2 = (PathNode.ArcTo) pathNode2;
                    PathNode.ArcTo arcTo3 = (PathNode.ArcTo) pathNode;
                    arcTo = new PathNode.ArcTo(MathHelpersKt.lerp(arcTo2.horizontalEllipseRadius, arcTo3.horizontalEllipseRadius, fTransform), MathHelpersKt.lerp(arcTo2.verticalEllipseRadius, arcTo3.verticalEllipseRadius, fTransform), MathHelpersKt.lerp(arcTo2.theta, arcTo3.theta, fTransform), arcTo2.isMoreThanHalf, arcTo2.isPositiveArc, MathHelpersKt.lerp(arcTo2.arcStartX, arcTo3.arcStartX, fTransform), MathHelpersKt.lerp(arcTo2.arcStartY, arcTo3.arcStartY, fTransform));
                }
                reflectiveQuadTo = arcTo;
            } else {
                if (!(pathNode instanceof PathNode.VerticalTo)) {
                    throw new IllegalArgumentException("start and stop path nodes have different types");
                }
                reflectiveQuadTo = new PathNode.VerticalTo(MathHelpersKt.lerp(((PathNode.VerticalTo) pathNode2).y, ((PathNode.VerticalTo) pathNode).y, fTransform));
            }
            arrayList2.add(reflectiveQuadTo);
        }
        return arrayList2;
    }
}
