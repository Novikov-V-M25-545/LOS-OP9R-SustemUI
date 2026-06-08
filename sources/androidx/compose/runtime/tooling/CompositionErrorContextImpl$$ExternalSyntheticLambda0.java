package androidx.compose.runtime.tooling;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CompositionErrorContextImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CompositionErrorContextImpl f$0;
    public /* synthetic */ Object f$1;

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
    
        r9 = new androidx.compose.runtime.tooling.ObjectLocation(r3.element, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:
    
        r2.close();
        r6 = r9;
     */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke() {
        /*
            r9 = this;
            androidx.compose.runtime.tooling.CompositionErrorContextImpl r0 = r9.f$0
            java.lang.Object r9 = r9.f$1
            androidx.compose.runtime.ComposerImpl r0 = r0.composer
            androidx.compose.runtime.SlotTable r1 = r0.slotTable
            boolean r2 = r0.sourceMarkersEnabled
            if (r2 != 0) goto L10
            kotlin.collections.EmptyList r9 = kotlin.collections.EmptyList.INSTANCE
            goto Lc3
        L10:
            androidx.compose.runtime.SlotReader r2 = r1.openReader()
            kotlin.jvm.internal.Ref$IntRef r3 = new kotlin.jvm.internal.Ref$IntRef     // Catch: java.lang.Throwable -> L4a
            r3.<init>()     // Catch: java.lang.Throwable -> L4a
        L19:
            int r4 = r3.element     // Catch: java.lang.Throwable -> L4a
            int r5 = r1.groupsSize     // Catch: java.lang.Throwable -> L4a
            r6 = 0
            if (r4 >= r5) goto L8f
            boolean r4 = r2.isNode(r4)     // Catch: java.lang.Throwable -> L4a
            if (r4 == 0) goto L4d
            int r4 = r3.element     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r4 = r2.node(r4)     // Catch: java.lang.Throwable -> L4a
            if (r4 == r9) goto L3e
            boolean r5 = r4 instanceof androidx.compose.runtime.RememberObserverHolder     // Catch: java.lang.Throwable -> L4a
            if (r5 == 0) goto L35
            androidx.compose.runtime.RememberObserverHolder r4 = (androidx.compose.runtime.RememberObserverHolder) r4     // Catch: java.lang.Throwable -> L4a
            goto L36
        L35:
            r4 = r6
        L36:
            if (r4 == 0) goto L3b
            androidx.compose.runtime.RememberObserver r4 = r4.wrapped     // Catch: java.lang.Throwable -> L4a
            goto L3c
        L3b:
            r4 = r6
        L3c:
            if (r4 != r9) goto L4d
        L3e:
            androidx.compose.runtime.tooling.ObjectLocation r9 = new androidx.compose.runtime.tooling.ObjectLocation     // Catch: java.lang.Throwable -> L4a
            int r3 = r3.element     // Catch: java.lang.Throwable -> L4a
            r9.<init>(r3, r6)     // Catch: java.lang.Throwable -> L4a
            r2.close()
            r6 = r9
            goto L9b
        L4a:
            r9 = move-exception
            goto Lc4
        L4d:
            int r4 = r3.element     // Catch: java.lang.Throwable -> L4a
            int[] r5 = r2.groups     // Catch: java.lang.Throwable -> L4a
            int r7 = androidx.compose.runtime.SlotTableKt.access$slotAnchor(r4, r5)     // Catch: java.lang.Throwable -> L4a
            int r4 = r4 + 1
            int r8 = r2.groupsSize     // Catch: java.lang.Throwable -> L4a
            if (r4 >= r8) goto L62
            int r4 = r4 * 5
            int r4 = r4 + 4
            r4 = r5[r4]     // Catch: java.lang.Throwable -> L4a
            goto L64
        L62:
            int r4 = r2.slotsSize     // Catch: java.lang.Throwable -> L4a
        L64:
            int r4 = r4 - r7
            r5 = 0
        L66:
            if (r5 >= r4) goto L93
            int r7 = r3.element     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r7 = r2.groupGet(r7, r5)     // Catch: java.lang.Throwable -> L4a
            if (r7 == r9) goto L84
            boolean r8 = r7 instanceof androidx.compose.runtime.RememberObserverHolder     // Catch: java.lang.Throwable -> L4a
            if (r8 == 0) goto L77
            androidx.compose.runtime.RememberObserverHolder r7 = (androidx.compose.runtime.RememberObserverHolder) r7     // Catch: java.lang.Throwable -> L4a
            goto L78
        L77:
            r7 = r6
        L78:
            if (r7 == 0) goto L7d
            androidx.compose.runtime.RememberObserver r7 = r7.wrapped     // Catch: java.lang.Throwable -> L4a
            goto L7e
        L7d:
            r7 = r6
        L7e:
            if (r7 != r9) goto L81
            goto L84
        L81:
            int r5 = r5 + 1
            goto L66
        L84:
            androidx.compose.runtime.tooling.ObjectLocation r6 = new androidx.compose.runtime.tooling.ObjectLocation     // Catch: java.lang.Throwable -> L4a
            int r9 = r3.element     // Catch: java.lang.Throwable -> L4a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L4a
            r6.<init>(r9, r3)     // Catch: java.lang.Throwable -> L4a
        L8f:
            r2.close()
            goto L9b
        L93:
            int r4 = r3.element     // Catch: java.lang.Throwable -> L4a
            int r4 = r4 + 1
            r3.element = r4     // Catch: java.lang.Throwable -> L4a
            goto L19
        L9b:
            if (r6 == 0) goto Lc1
            int r9 = r6.group
            java.lang.Integer r2 = r6.dataOffset
            boolean r3 = r0.sourceMarkersEnabled
            if (r3 != 0) goto La8
            kotlin.collections.EmptyList r9 = kotlin.collections.EmptyList.INSTANCE
            goto Lb3
        La8:
            androidx.compose.runtime.SlotReader r1 = r1.openReader()
            java.util.List r9 = androidx.compose.runtime.tooling.ComposeStackTraceBuilderKt.traceForGroup(r1, r9, r2)     // Catch: java.lang.Throwable -> Lbc
            r1.close()
        Lb3:
            java.util.List r0 = r0.parentStackTrace()
            java.util.List r9 = kotlin.collections.CollectionsKt.plus(r0, r9)
            goto Lc3
        Lbc:
            r9 = move-exception
            r1.close()
            throw r9
        Lc1:
            kotlin.collections.EmptyList r9 = kotlin.collections.EmptyList.INSTANCE
        Lc3:
            return r9
        Lc4:
            r2.close()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.tooling.CompositionErrorContextImpl$$ExternalSyntheticLambda0.invoke():java.lang.Object");
    }
}
