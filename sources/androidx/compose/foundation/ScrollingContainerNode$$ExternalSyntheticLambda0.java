package androidx.compose.foundation;

import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScrollingContainerNode$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ScrollingContainerNode f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ScrollingContainerNode scrollingContainerNode = this.f$0;
        OverscrollFactory overscrollFactory = (OverscrollFactory) CompositionLocalConsumerModifierNodeKt.currentValueOf(scrollingContainerNode, OverscrollKt.LocalOverscrollFactory);
        scrollingContainerNode.localOverscrollFactory = overscrollFactory;
        scrollingContainerNode.localOverscrollFactoryCreatedOverscrollEffect = overscrollFactory != null ? overscrollFactory.createOverscrollEffect() : null;
        return Unit.INSTANCE;
    }
}
