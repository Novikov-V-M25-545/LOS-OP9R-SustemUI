package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TooltipCaretShape implements Shape {
    public final MutableState caretPath;
    public final Shape tooltipShape;
    public final AndroidPath tooltipPath = AndroidPath_androidKt.Path();
    public final AndroidPath combinedPath = AndroidPath_androidKt.Path();

    public TooltipCaretShape(Shape shape, MutableState mutableState) {
        this.tooltipShape = shape;
        this.caretPath = mutableState;
    }

    @Override // androidx.compose.ui.graphics.Shape
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public final Outline mo45createOutlinePq9zytI(long j, LayoutDirection layoutDirection, Density density) {
        AndroidPath androidPath = this.tooltipPath;
        androidPath.reset();
        AndroidPath androidPath2 = this.combinedPath;
        androidPath2.reset();
        Outline outlineMo45createOutlinePq9zytI = this.tooltipShape.mo45createOutlinePq9zytI(j, layoutDirection, density);
        if (outlineMo45createOutlinePq9zytI instanceof Outline.Generic) {
            AndroidPath.m425addPathUv8p0NA$default(androidPath, ((Outline.Generic) outlineMo45createOutlinePq9zytI).path);
        } else if (outlineMo45createOutlinePq9zytI instanceof Outline.Rounded) {
            AndroidPath.addRoundRect$default(androidPath, ((Outline.Rounded) outlineMo45createOutlinePq9zytI).roundRect);
        } else {
            if (!(outlineMo45createOutlinePq9zytI instanceof Outline.Rectangle)) {
                throw new NoWhenBranchMatchedException();
            }
            AndroidPath.addRect$default(androidPath, ((Outline.Rectangle) outlineMo45createOutlinePq9zytI).rect);
        }
        androidPath2.m426opN5in7k0(androidPath, (AndroidPath) this.caretPath.getValue(), 2);
        return new Outline.Generic(androidPath2);
    }
}
