package com.android.systemui.dump;

import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceBuilderIterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DumpHandler$findTargetInCollection$1 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ Collection $dumpables;
    final /* synthetic */ Collection $logBuffers;
    final /* synthetic */ Collection $tableBuffers;
    final /* synthetic */ String $target;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DumpHandler$findTargetInCollection$1(Collection collection, String str, Collection collection2, Collection collection3, Continuation continuation) {
        super(continuation);
        this.$dumpables = collection;
        this.$target = str;
        this.$logBuffers = collection2;
        this.$tableBuffers = collection3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DumpHandler$findTargetInCollection$1 dumpHandler$findTargetInCollection$1 = new DumpHandler$findTargetInCollection$1(this.$dumpables, this.$target, this.$logBuffers, this.$tableBuffers, continuation);
        dumpHandler$findTargetInCollection$1.L$0 = obj;
        return dumpHandler$findTargetInCollection$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DumpHandler$findTargetInCollection$1) create((SequenceBuilderIterator) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            kotlin.sequences.SequenceBuilderIterator r0 = (kotlin.sequences.SequenceBuilderIterator) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r8.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            r7 = 0
            if (r2 == 0) goto L35
            if (r2 == r5) goto L2d
            if (r2 == r4) goto L25
            if (r2 != r3) goto L1d
            java.lang.Object r8 = r8.L$1
            com.android.systemui.dump.DumpsysEntry r8 = (com.android.systemui.dump.DumpsysEntry) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7a
        L1d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L25:
            java.lang.Object r2 = r8.L$1
            com.android.systemui.dump.DumpsysEntry r2 = (com.android.systemui.dump.DumpsysEntry) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L64
        L2d:
            java.lang.Object r2 = r8.L$1
            com.android.systemui.dump.DumpsysEntry r2 = (com.android.systemui.dump.DumpsysEntry) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4e
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
            java.util.Collection r9 = r8.$dumpables
            java.lang.String r2 = r8.$target
            com.android.systemui.dump.DumpsysEntry r9 = com.android.systemui.dump.DumpHandler.Companion.access$findBestTargetMatch(r9, r2)
            if (r9 == 0) goto L4e
            r8.L$0 = r0
            r8.L$1 = r7
            r8.I$0 = r6
            r8.label = r5
            r0.yield(r9, r8)
            return r1
        L4e:
            java.util.Collection r9 = r8.$logBuffers
            java.lang.String r2 = r8.$target
            com.android.systemui.dump.DumpsysEntry r9 = com.android.systemui.dump.DumpHandler.Companion.access$findBestTargetMatch(r9, r2)
            if (r9 == 0) goto L64
            r8.L$0 = r0
            r8.L$1 = r7
            r8.I$0 = r6
            r8.label = r4
            r0.yield(r9, r8)
            return r1
        L64:
            java.util.Collection r9 = r8.$tableBuffers
            java.lang.String r2 = r8.$target
            com.android.systemui.dump.DumpsysEntry r9 = com.android.systemui.dump.DumpHandler.Companion.access$findBestTargetMatch(r9, r2)
            if (r9 == 0) goto L7a
            r8.L$0 = r7
            r8.L$1 = r7
            r8.I$0 = r6
            r8.label = r3
            r0.yield(r9, r8)
            return r1
        L7a:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dump.DumpHandler$findTargetInCollection$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
