package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Arrangement$Center$1 implements Arrangement.HorizontalOrVertical {
    public final /* synthetic */ int $r8$classId;
    public float spacing;

    public /* synthetic */ Arrangement$Center$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
    public final void arrange(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
        switch (this.$r8$classId) {
            case 0:
                if (layoutDirection != LayoutDirection.Ltr) {
                    Arrangement.INSTANCE.getClass();
                    Arrangement.placeCenter$foundation_layout(i, iArr, iArr2, true);
                } else {
                    Arrangement.INSTANCE.getClass();
                    Arrangement.placeCenter$foundation_layout(i, iArr, iArr2, false);
                }
                break;
            default:
                if (layoutDirection != LayoutDirection.Ltr) {
                    Arrangement.INSTANCE.getClass();
                    Arrangement.placeSpaceBetween$foundation_layout(i, iArr, iArr2, true);
                } else {
                    Arrangement.INSTANCE.getClass();
                    Arrangement.placeSpaceBetween$foundation_layout(i, iArr, iArr2, false);
                }
                break;
        }
    }

    @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
    /* JADX INFO: renamed from: getSpacing-D9Ej5fM, reason: not valid java name */
    public final float mo99getSpacingD9Ej5fM() {
        switch (this.$r8$classId) {
        }
        return this.spacing;
    }

    public final String toString() {
        switch (this.$r8$classId) {
            case 0:
                return "Arrangement#Center";
            default:
                return "Arrangement#SpaceBetween";
        }
    }

    @Override // androidx.compose.foundation.layout.Arrangement.Vertical
    public final void arrange(Density density, int i, int[] iArr, int[] iArr2) {
        switch (this.$r8$classId) {
            case 0:
                Arrangement.INSTANCE.getClass();
                Arrangement.placeCenter$foundation_layout(i, iArr, iArr2, false);
                break;
            default:
                Arrangement.INSTANCE.getClass();
                Arrangement.placeSpaceBetween$foundation_layout(i, iArr, iArr2, false);
                break;
        }
    }
}
