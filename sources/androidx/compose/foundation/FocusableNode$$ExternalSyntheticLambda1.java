package androidx.compose.foundation;

import androidx.compose.ui.layout.PinnableContainerKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FocusableNode$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ FocusableNode f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.element = CompositionLocalConsumerModifierNodeKt.currentValueOf(this.f$1, PinnableContainerKt.LocalPinnableContainer);
        return Unit.INSTANCE;
    }
}
