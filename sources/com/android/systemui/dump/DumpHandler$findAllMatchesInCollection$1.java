package com.android.systemui.dump;

import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceBuilderIterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DumpHandler$findAllMatchesInCollection$1 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ Collection $dumpables;
    final /* synthetic */ Collection $logBuffers;
    final /* synthetic */ Collection $tableBuffers;
    final /* synthetic */ List $targets;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DumpHandler$findAllMatchesInCollection$1(Collection collection, Collection collection2, Collection collection3, List list, Continuation continuation) {
        super(continuation);
        this.$dumpables = collection;
        this.$logBuffers = collection2;
        this.$tableBuffers = collection3;
        this.$targets = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DumpHandler$findAllMatchesInCollection$1 dumpHandler$findAllMatchesInCollection$1 = new DumpHandler$findAllMatchesInCollection$1(this.$dumpables, this.$logBuffers, this.$tableBuffers, this.$targets, continuation);
        dumpHandler$findAllMatchesInCollection$1.L$0 = obj;
        return dumpHandler$findAllMatchesInCollection$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DumpHandler$findAllMatchesInCollection$1) create((SequenceBuilderIterator) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00bc, code lost:
    
        if (r0.yieldAll(r4, r9) != r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            kotlin.sequences.SequenceBuilderIterator r0 = (kotlin.sequences.SequenceBuilderIterator) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r9.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L28
            if (r2 == r5) goto L24
            if (r2 == r4) goto L20
            if (r2 != r3) goto L18
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lbf
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L20:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L8d
        L24:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5c
        L28:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.Collection r10 = r9.$dumpables
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.List r2 = r9.$targets
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r10 = r10.iterator()
        L3a:
            boolean r7 = r10.hasNext()
            if (r7 == 0) goto L51
            java.lang.Object r7 = r10.next()
            r8 = r7
            com.android.systemui.dump.DumpsysEntry$DumpableEntry r8 = (com.android.systemui.dump.DumpsysEntry.DumpableEntry) r8
            boolean r8 = com.android.systemui.dump.DumpHandler.Companion.access$matchesAny(r8, r2)
            if (r8 == 0) goto L3a
            r6.add(r7)
            goto L3a
        L51:
            r9.L$0 = r0
            r9.label = r5
            java.lang.Object r10 = r0.yieldAll(r6, r9)
            if (r10 != r1) goto L5c
            goto Lbe
        L5c:
            java.util.Collection r10 = r9.$logBuffers
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.List r2 = r9.$targets
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r10 = r10.iterator()
        L6b:
            boolean r6 = r10.hasNext()
            if (r6 == 0) goto L82
            java.lang.Object r6 = r10.next()
            r7 = r6
            com.android.systemui.dump.DumpsysEntry$LogBufferEntry r7 = (com.android.systemui.dump.DumpsysEntry.LogBufferEntry) r7
            boolean r7 = com.android.systemui.dump.DumpHandler.Companion.access$matchesAny(r7, r2)
            if (r7 == 0) goto L6b
            r5.add(r6)
            goto L6b
        L82:
            r9.L$0 = r0
            r9.label = r4
            java.lang.Object r10 = r0.yieldAll(r5, r9)
            if (r10 != r1) goto L8d
            goto Lbe
        L8d:
            java.util.Collection r10 = r9.$tableBuffers
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.List r2 = r9.$targets
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r10 = r10.iterator()
        L9c:
            boolean r5 = r10.hasNext()
            if (r5 == 0) goto Lb3
            java.lang.Object r5 = r10.next()
            r6 = r5
            com.android.systemui.dump.DumpsysEntry$TableLogBufferEntry r6 = (com.android.systemui.dump.DumpsysEntry.TableLogBufferEntry) r6
            boolean r6 = com.android.systemui.dump.DumpHandler.Companion.access$matchesAny(r6, r2)
            if (r6 == 0) goto L9c
            r4.add(r5)
            goto L9c
        Lb3:
            r10 = 0
            r9.L$0 = r10
            r9.label = r3
            java.lang.Object r9 = r0.yieldAll(r4, r9)
            if (r9 != r1) goto Lbf
        Lbe:
            return r1
        Lbf:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dump.DumpHandler$findAllMatchesInCollection$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
