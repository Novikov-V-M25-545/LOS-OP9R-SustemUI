package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.vector.PathNode;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PathBuilder {
    public final ArrayList _nodes = new ArrayList(32);

    public final void close() {
        this._nodes.add(PathNode.Close.INSTANCE);
    }

    public final void curveTo(float f, float f2, float f3, float f4, float f5, float f6) {
        this._nodes.add(new PathNode.CurveTo(f, f2, f3, f4, f5, f6));
    }

    public final void curveToRelative(float f, float f2, float f3, float f4, float f5, float f6) {
        this._nodes.add(new PathNode.RelativeCurveTo(f, f2, f3, f4, f5, f6));
    }

    public final void horizontalLineTo(float f) {
        this._nodes.add(new PathNode.HorizontalTo(f));
    }

    public final void horizontalLineToRelative(float f) {
        this._nodes.add(new PathNode.RelativeHorizontalTo(f));
    }

    public final void lineTo(float f, float f2) {
        this._nodes.add(new PathNode.LineTo(f, f2));
    }

    public final void lineToRelative(float f, float f2) {
        this._nodes.add(new PathNode.RelativeLineTo(f, f2));
    }

    public final void moveTo(float f, float f2) {
        this._nodes.add(new PathNode.MoveTo(f, f2));
    }

    public final void quadTo(float f, float f2, float f3, float f4) {
        this._nodes.add(new PathNode.QuadTo(f, f2, f3, f4));
    }

    public final void quadToRelative(float f, float f2, float f3, float f4) {
        this._nodes.add(new PathNode.RelativeQuadTo(f, f2, f3, f4));
    }

    public final void reflectiveCurveTo(float f, float f2, float f3, float f4) {
        this._nodes.add(new PathNode.ReflectiveCurveTo(f, f2, f3, f4));
    }

    public final void reflectiveCurveToRelative(float f, float f2, float f3, float f4) {
        this._nodes.add(new PathNode.RelativeReflectiveCurveTo(f, f2, f3, f4));
    }

    public final void reflectiveQuadTo(float f, float f2) {
        this._nodes.add(new PathNode.ReflectiveQuadTo(f, f2));
    }

    public final void reflectiveQuadToRelative(float f, float f2) {
        this._nodes.add(new PathNode.RelativeReflectiveQuadTo(f, f2));
    }

    public final void verticalLineTo(float f) {
        this._nodes.add(new PathNode.VerticalTo(f));
    }

    public final void verticalLineToRelative(float f) {
        this._nodes.add(new PathNode.RelativeVerticalTo(f));
    }
}
