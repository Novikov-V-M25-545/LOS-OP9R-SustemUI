package androidx.compose.ui.layout;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RootMeasurePolicy extends LayoutNode.NoIntrinsicsMeasurePolicy {
    public static final RootMeasurePolicy INSTANCE = new RootMeasurePolicy("Undefined intrinsics block and it is required");

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        int size = list.size();
        if (size == 0) {
            return MeasureScope.layout$default(measureScope, Constraints.m728getMinWidthimpl(j), Constraints.m727getMinHeightimpl(j), null, new Function1() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return Unit.INSTANCE;
                }
            }, 4, null);
        }
        if (size == 1) {
            final Placeable placeableMo549measureBRTryo0 = ((Measurable) list.get(0)).mo549measureBRTryo0(j);
            return MeasureScope.layout$default(measureScope, ConstraintsKt.m735constrainWidthK40F9xA(placeableMo549measureBRTryo0.width, j), ConstraintsKt.m734constrainHeightK40F9xA(placeableMo549measureBRTryo0.height, j), null, new Function1() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Placeable.PlacementScope.placeRelativeWithLayer$default((Placeable.PlacementScope) obj, placeableMo549measureBRTryo0, 0, 0, 0.0f, (Function1) null, 12, (Object) null);
                    return Unit.INSTANCE;
                }
            }, 4, null);
        }
        final ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i = 0; i < size2; i++) {
            Placeable placeableMo549measureBRTryo02 = ((Measurable) list.get(i)).mo549measureBRTryo0(j);
            iMax = Math.max(placeableMo549measureBRTryo02.width, iMax);
            iMax2 = Math.max(placeableMo549measureBRTryo02.height, iMax2);
            arrayList.add(placeableMo549measureBRTryo02);
        }
        return MeasureScope.layout$default(measureScope, ConstraintsKt.m735constrainWidthK40F9xA(iMax, j), ConstraintsKt.m734constrainHeightK40F9xA(iMax2, j), null, new Function1() { // from class: androidx.compose.ui.layout.RootMeasurePolicy$measure$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                List list2 = arrayList;
                int size3 = list2.size();
                for (int i2 = 0; i2 < size3; i2++) {
                    Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, (Placeable) list2.get(i2), 0, 0, 0.0f, (Function1) null, 12, (Object) null);
                }
                return Unit.INSTANCE;
            }
        }, 4, null);
    }
}
