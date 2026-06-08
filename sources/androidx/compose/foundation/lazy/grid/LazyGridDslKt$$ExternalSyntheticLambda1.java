package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyGridDslKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GridCells$Fixed f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                GridCells$Fixed gridCells$Fixed = this.f$0;
                Arrangement.Horizontal horizontal = (Arrangement.Horizontal) this.f$1;
                Density density = (Density) obj;
                Constraints constraints = (Constraints) obj2;
                if (Constraints.m726getMaxWidthimpl(constraints.value) == Integer.MAX_VALUE) {
                    InlineClassHelperKt.throwIllegalArgumentException("LazyVerticalGrid's width should be bound by parent.");
                }
                int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(constraints.value);
                int[] intArray = CollectionsKt.toIntArray(gridCells$Fixed.calculateCrossAxisCellSizes(iM726getMaxWidthimpl, density.mo52roundToPx0680j_4(horizontal.mo99getSpacingD9Ej5fM())));
                int[] iArr = new int[intArray.length];
                horizontal.arrange(density, iM726getMaxWidthimpl, intArray, LayoutDirection.Ltr, iArr);
                return new LazyGridSlots(intArray, iArr);
            default:
                GridCells$Fixed gridCells$Fixed2 = this.f$0;
                Arrangement.Vertical vertical = (Arrangement.Vertical) this.f$1;
                Density density2 = (Density) obj;
                Constraints constraints2 = (Constraints) obj2;
                if (Constraints.m725getMaxHeightimpl(constraints2.value) == Integer.MAX_VALUE) {
                    InlineClassHelperKt.throwIllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
                }
                int iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(constraints2.value);
                int[] intArray2 = CollectionsKt.toIntArray(gridCells$Fixed2.calculateCrossAxisCellSizes(iM725getMaxHeightimpl, density2.mo52roundToPx0680j_4(vertical.mo99getSpacingD9Ej5fM())));
                int[] iArr2 = new int[intArray2.length];
                vertical.arrange(density2, iM725getMaxHeightimpl, intArray2, iArr2);
                return new LazyGridSlots(intArray2, iArr2);
        }
    }
}
