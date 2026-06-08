package androidx.compose.foundation.text.selection;

import androidx.compose.ui.layout.Placeable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SimpleLayoutKt$SimpleLayout$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ List f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        ArrayList arrayList = (ArrayList) this.f$0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            placementScope.place((Placeable) arrayList.get(i), 0, 0, 0.0f);
        }
        return Unit.INSTANCE;
    }
}
