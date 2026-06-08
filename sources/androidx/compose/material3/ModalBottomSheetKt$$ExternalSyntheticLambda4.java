package androidx.compose.material3;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ModalBottomSheetKt$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SheetState f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ ModalBottomSheetKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005b  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke() {
        /*
            r8 = this;
            int r0 = r8.$r8$classId
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            switch(r0) {
                case 0: goto L1c;
                default: goto L7;
            }
        L7:
            androidx.compose.material3.SheetState r0 = r8.f$0
            java.lang.Object r2 = r8.f$1
            androidx.compose.animation.core.FiniteAnimationSpec r2 = (androidx.compose.animation.core.FiniteAnimationSpec) r2
            java.lang.Object r3 = r8.f$2
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            java.lang.Object r8 = r8.f$3
            androidx.compose.animation.core.FiniteAnimationSpec r8 = (androidx.compose.animation.core.FiniteAnimationSpec) r8
            r0.showMotionSpec = r2
            r0.hideMotionSpec = r3
            r0.anchoredDraggableMotionSpec = r8
            return r1
        L1c:
            androidx.compose.material3.SheetState r0 = r8.f$0
            java.lang.Object r2 = r8.f$1
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            java.lang.Object r3 = r8.f$2
            androidx.compose.animation.core.Animatable r3 = (androidx.compose.animation.core.Animatable) r3
            java.lang.Object r8 = r8.f$3
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            androidx.compose.material3.internal.AnchoredDraggableState r4 = r0.anchoredDraggableState
            androidx.compose.runtime.ParcelableSnapshotMutableState r4 = r4.currentValue$delegate
            java.lang.Object r4 = r4.getValue()
            androidx.compose.material3.SheetValue r4 = (androidx.compose.material3.SheetValue) r4
            androidx.compose.material3.SheetValue r5 = androidx.compose.material3.SheetValue.Expanded
            r6 = 3
            r7 = 0
            if (r4 != r5) goto L5b
            androidx.compose.material3.internal.AnchoredDraggableState r4 = r0.anchoredDraggableState
            androidx.compose.material3.internal.MapDraggableAnchors r4 = r4.getAnchors()
            androidx.compose.material3.SheetValue r5 = androidx.compose.material3.SheetValue.PartiallyExpanded
            java.util.Map r4 = r4.anchors
            boolean r4 = r4.containsKey(r5)
            if (r4 == 0) goto L5b
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$1 r8 = new androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$1
            r8.<init>(r3, r7)
            kotlinx.coroutines.BuildersKt.launch$default(r2, r7, r7, r8, r6)
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$2 r8 = new androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$2
            r8.<init>(r0, r7)
            kotlinx.coroutines.BuildersKt.launch$default(r2, r7, r7, r8, r6)
            goto L72
        L5b:
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$3 r3 = new androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$3
            r3.<init>(r0, r7)
            kotlinx.coroutines.StandaloneCoroutine r0 = kotlinx.coroutines.BuildersKt.launch$default(r2, r7, r7, r3, r6)
            androidx.compose.material3.ModalBottomSheetKt$$ExternalSyntheticLambda7 r2 = new androidx.compose.material3.ModalBottomSheetKt$$ExternalSyntheticLambda7
            r3 = 0
            r2.<init>(r3)
            r2.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.invokeOnCompletion(r2)
        L72:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ModalBottomSheetKt$$ExternalSyntheticLambda4.invoke():java.lang.Object");
    }
}
