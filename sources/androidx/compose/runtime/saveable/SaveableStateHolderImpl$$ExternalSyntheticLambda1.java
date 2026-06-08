package androidx.compose.runtime.saveable;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SaveableStateHolderImpl$$ExternalSyntheticLambda1 implements Function2 {
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r14, java.lang.Object r15) {
        /*
            r13 = this;
            androidx.compose.runtime.saveable.SaveableHolder r14 = (androidx.compose.runtime.saveable.SaveableHolder) r14
            androidx.compose.runtime.saveable.SaveableStateHolderImpl r15 = (androidx.compose.runtime.saveable.SaveableStateHolderImpl) r15
            java.util.Map r13 = r15.savedStates
            androidx.collection.MutableScatterMap r14 = r15.registries
            java.lang.Object[] r15 = r14.keys
            java.lang.Object[] r0 = r14.values
            long[] r14 = r14.metadata
            int r1 = r14.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L5f
            r2 = 0
            r3 = r2
        L15:
            r4 = r14[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L5a
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L2f:
            if (r8 >= r6) goto L58
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L54
            int r9 = r3 << 3
            int r9 = r9 + r8
            r10 = r15[r9]
            r9 = r0[r9]
            androidx.compose.runtime.saveable.SaveableStateRegistry r9 = (androidx.compose.runtime.saveable.SaveableStateRegistry) r9
            java.util.Map r9 = r9.performSave()
            boolean r11 = r9.isEmpty()
            if (r11 == 0) goto L51
            r13.remove(r10)
            goto L54
        L51:
            r13.put(r10, r9)
        L54:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L2f
        L58:
            if (r6 != r7) goto L5f
        L5a:
            if (r3 == r1) goto L5f
            int r3 = r3 + 1
            goto L15
        L5f:
            boolean r14 = r13.isEmpty()
            if (r14 == 0) goto L66
            r13 = 0
        L66:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.saveable.SaveableStateHolderImpl$$ExternalSyntheticLambda1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
