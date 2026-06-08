package androidx.compose.animation;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.snapshots.SnapshotStateList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatedContentKt$AnimatedContent$6$1$5$1$1$invoke$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ SnapshotStateList $currentlyVisible$inlined;
    public /* synthetic */ AnimatedContentTransitionScopeImpl $rootScope$inlined;
    public /* synthetic */ Object $stateForContent$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        SnapshotStateList snapshotStateList = this.$currentlyVisible$inlined;
        Object obj = this.$stateForContent$inlined;
        snapshotStateList.remove(obj);
        this.$rootScope$inlined.targetSizeMap.remove(obj);
    }
}
