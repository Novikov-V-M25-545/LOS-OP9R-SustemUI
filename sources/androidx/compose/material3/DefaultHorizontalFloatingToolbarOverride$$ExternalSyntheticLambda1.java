package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DefaultHorizontalFloatingToolbarOverride$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableState mutableState = this.f$0;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        mutableState.setValue(bool);
        return Unit.INSTANCE;
    }
}
