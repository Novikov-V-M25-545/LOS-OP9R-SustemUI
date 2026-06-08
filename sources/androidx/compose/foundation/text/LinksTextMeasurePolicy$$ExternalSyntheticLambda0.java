package androidx.compose.foundation.text;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LinksTextMeasurePolicy$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ List f$0;
    public /* synthetic */ LinksTextMeasurePolicy f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        List listAccess$measureWithTextRangeMeasureConstraints = BasicTextKt.access$measureWithTextRangeMeasureConstraints(this.f$0, this.f$1.shouldMeasureLinks);
        if (listAccess$measureWithTextRangeMeasureConstraints != null) {
            ArrayList arrayList = (ArrayList) listAccess$measureWithTextRangeMeasureConstraints;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                Pair pair = (Pair) arrayList.get(i);
                Placeable placeable = (Placeable) pair.component1();
                Function0 function0 = (Function0) pair.component2();
                Placeable.PlacementScope.m567place70tqf50$default(placementScope, placeable, function0 != null ? ((IntOffset) function0.invoke()).packedValue : 0L);
            }
        }
        return Unit.INSTANCE;
    }
}
