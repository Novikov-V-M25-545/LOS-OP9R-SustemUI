package androidx.compose.material3.internal;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AccessibilityUtilKt$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((Placeable.PlacementScope) obj).place(this.f$0, 0, -this.f$1, 0.0f);
                break;
            default:
                ((Placeable.PlacementScope) obj).place(this.f$0, -this.f$1, 0, 0.0f);
                break;
        }
        return Unit.INSTANCE;
    }
}
