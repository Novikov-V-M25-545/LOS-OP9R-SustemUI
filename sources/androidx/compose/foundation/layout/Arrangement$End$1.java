package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Arrangement$End$1 implements Arrangement.Horizontal {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Arrangement$End$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
    public final void arrange(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
        switch (this.$r8$classId) {
            case 0:
                if (layoutDirection != LayoutDirection.Ltr) {
                    Arrangement.INSTANCE.getClass();
                    Arrangement.placeLeftOrTop$foundation_layout(iArr, iArr2, true);
                } else {
                    Arrangement.INSTANCE.getClass();
                    Arrangement.placeRightOrBottom$foundation_layout(i, iArr, iArr2, false);
                }
                break;
            case 1:
                Arrangement.INSTANCE.getClass();
                Arrangement.placeLeftOrTop$foundation_layout(iArr, iArr2, false);
                break;
            case 2:
                Arrangement.INSTANCE.getClass();
                Arrangement.placeRightOrBottom$foundation_layout(i, iArr, iArr2, false);
                break;
            default:
                if (layoutDirection != LayoutDirection.Ltr) {
                    Arrangement.INSTANCE.getClass();
                    Arrangement.placeRightOrBottom$foundation_layout(i, iArr, iArr2, true);
                } else {
                    Arrangement.INSTANCE.getClass();
                    Arrangement.placeLeftOrTop$foundation_layout(iArr, iArr2, false);
                }
                break;
        }
    }

    public final String toString() {
        switch (this.$r8$classId) {
            case 0:
                return "Arrangement#End";
            case 1:
                return "AbsoluteArrangement#Left";
            case 2:
                return "AbsoluteArrangement#Right";
            default:
                return "Arrangement#Start";
        }
    }
}
