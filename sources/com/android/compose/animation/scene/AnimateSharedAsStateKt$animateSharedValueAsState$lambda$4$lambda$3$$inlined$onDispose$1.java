package com.android.compose.animation.scene;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnimateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ Object $content$inlined;
    public /* synthetic */ ElementKey $element$inlined;
    public /* synthetic */ ValueKey $key$inlined;
    public /* synthetic */ SceneTransitionLayoutImpl $layoutImpl$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SharedValue $sharedValue$inlined;
    public /* synthetic */ SnapshotStateMap $targetValues$inlined;
    public /* synthetic */ Map $valueMap$inlined;

    public /* synthetic */ AnimateSharedAsStateKt$animateSharedValueAsState$lambda$4$lambda$3$$inlined$onDispose$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        switch (this.$r8$classId) {
            case 0:
                this.$targetValues$inlined.remove((ContentKey) this.$content$inlined);
                AnimateSharedAsStateKt.access$maybePruneMaps(this.$layoutImpl$inlined, this.$element$inlined, this.$key$inlined, this.$valueMap$inlined, this.$sharedValue$inlined, this.$targetValues$inlined);
                break;
            default:
                SnapshotStateMap snapshotStateMap = this.$targetValues$inlined;
                List list = this.$layoutImpl$inlined.ancestors;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Ancestor ancestor = (Ancestor) list.get(i);
                    if (Intrinsics.areEqual(snapshotStateMap.get(ancestor.inContent), (SharedTargetValue) this.$content$inlined)) {
                        snapshotStateMap.remove(ancestor.inContent);
                    }
                }
                AnimateSharedAsStateKt.access$maybePruneMaps(this.$layoutImpl$inlined, this.$element$inlined, this.$key$inlined, this.$valueMap$inlined, this.$sharedValue$inlined, this.$targetValues$inlined);
                break;
        }
    }
}
