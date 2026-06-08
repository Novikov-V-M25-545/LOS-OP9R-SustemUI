package androidx.compose.runtime;

import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComposerKt$extractMovableContentAtCurrent$movableContentRecomposeScopeOwner$1 implements RecomposeScopeOwner {
    public /* synthetic */ CompositionImpl $composition;
    public /* synthetic */ MovableContentStateReference $reference;

    @Override // androidx.compose.runtime.RecomposeScopeOwner
    public final InvalidationResult invalidate(RecomposeScopeImpl recomposeScopeImpl, Object obj) {
        InvalidationResult invalidationResultInvalidate;
        CompositionImpl compositionImpl = this.$composition;
        if (compositionImpl == null) {
            compositionImpl = null;
        }
        if (compositionImpl == null || (invalidationResultInvalidate = compositionImpl.invalidate(recomposeScopeImpl, obj)) == null) {
            invalidationResultInvalidate = InvalidationResult.IGNORED;
        }
        if (invalidationResultInvalidate != InvalidationResult.IGNORED) {
            return invalidationResultInvalidate;
        }
        MovableContentStateReference movableContentStateReference = this.$reference;
        movableContentStateReference.invalidations = CollectionsKt.plus(movableContentStateReference.invalidations, new Pair(recomposeScopeImpl, obj));
        return InvalidationResult.SCHEDULED;
    }

    @Override // androidx.compose.runtime.RecomposeScopeOwner
    public final void recomposeScopeReleased() {
    }

    @Override // androidx.compose.runtime.RecomposeScopeOwner
    public final void recordReadOf(Object obj) {
    }
}
