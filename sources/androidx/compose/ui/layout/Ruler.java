package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Ruler {
    public final Function2 calculate;

    public Ruler(Function2 function2) {
        this.calculate = function2;
    }

    public abstract float calculateCoordinate$ui_release(float f, LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2);
}
