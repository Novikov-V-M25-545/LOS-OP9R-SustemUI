package androidx.compose.foundation;

import androidx.compose.ui.graphics.SolidColor;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BorderStrokeKt {
    /* JADX INFO: renamed from: BorderStroke-cXLIe8U, reason: not valid java name */
    public static final BorderStroke m37BorderStrokecXLIe8U(float f, long j) {
        SolidColor solidColor = new SolidColor(j);
        BorderStroke borderStroke = new BorderStroke();
        borderStroke.width = f;
        borderStroke.brush = solidColor;
        VarHandle.storeStoreFence();
        return borderStroke;
    }
}
