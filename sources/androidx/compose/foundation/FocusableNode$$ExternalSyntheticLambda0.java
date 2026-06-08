package androidx.compose.foundation;

import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FocusableNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MutableInteractionSource f$0;
    public /* synthetic */ Interaction f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((MutableInteractionSourceImpl) this.f$0).tryEmit(this.f$1);
        return Unit.INSTANCE;
    }
}
