package androidx.compose.foundation.text;

import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextLinkScope$shapeForRange$1$1 implements Shape {
    public /* synthetic */ AndroidPath $it;

    @Override // androidx.compose.ui.graphics.Shape
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public final Outline mo45createOutlinePq9zytI(long j, LayoutDirection layoutDirection, Density density) {
        return new Outline.Generic(this.$it);
    }
}
