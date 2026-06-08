package com.android.compose.animation.scene;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatedStateImpl implements AnimatedState {
    public boolean canOverflow;
    public ContentKey content;
    public ElementKey element;
    public Object fallbackValue;
    public ValueKey key;
    public SceneTransitionLayoutImpl layoutImpl;

    public static Object get(SharedValue sharedValue, ContentKey contentKey) {
        SharedTargetValue sharedTargetValue = (SharedTargetValue) sharedValue.targetValues.get(contentKey);
        if (sharedTargetValue != null) {
            return sharedTargetValue.value;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f1, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0149 A[LOOP:3: B:61:0x0107->B:81:0x0149, LOOP_END] */
    /* JADX WARN: Type inference failed for: r3v15, types: [com.android.compose.animation.scene.content.state.TransitionState$Transition] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v23, types: [com.android.compose.animation.scene.content.state.TransitionState] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // androidx.compose.runtime.State
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getValue() {
        /*
            Method dump skipped, instruction units count: 564
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.AnimatedStateImpl.getValue():java.lang.Object");
    }
}
