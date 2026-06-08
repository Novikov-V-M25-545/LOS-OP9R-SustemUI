package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LazyLayoutSemanticsModifierNode f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        LazyLayoutSemanticsModifierNode lazyLayoutSemanticsModifierNode = this.f$0;
        switch (i) {
            case 0:
                return Float.valueOf(lazyLayoutSemanticsModifierNode.state.getScrollOffset());
            case 1:
                return Float.valueOf(lazyLayoutSemanticsModifierNode.state.getMaxScrollOffset());
            default:
                return Float.valueOf(lazyLayoutSemanticsModifierNode.state.getViewport() - lazyLayoutSemanticsModifierNode.state.getContentPadding());
        }
    }
}
