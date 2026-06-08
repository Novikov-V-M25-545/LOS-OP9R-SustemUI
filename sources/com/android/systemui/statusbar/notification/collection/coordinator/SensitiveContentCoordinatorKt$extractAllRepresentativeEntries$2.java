package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceBuilderIterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ PipelineEntry $pipelineEntry;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2(PipelineEntry pipelineEntry, Continuation continuation) {
        super(continuation);
        this.$pipelineEntry = pipelineEntry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2 sensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2 = new SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2(this.$pipelineEntry, continuation);
        sensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2.L$0 = obj;
        return sensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2) create((SequenceBuilderIterator) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009d A[RETURN] */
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
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L2c
            if (r2 == r6) goto L27
            if (r2 == r5) goto L1f
            if (r2 != r4) goto L17
            goto L27
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1f:
            java.lang.Object r2 = r8.L$1
            com.android.systemui.statusbar.notification.collection.NotificationEntry r2 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L72
        L27:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9e
        L2c:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.statusbar.notification.collection.PipelineEntry r9 = r8.$pipelineEntry
            boolean r2 = r9 instanceof com.android.systemui.statusbar.notification.collection.BundleEntry
            if (r2 == 0) goto L59
            com.android.systemui.statusbar.notification.collection.BundleEntry r9 = (com.android.systemui.statusbar.notification.collection.BundleEntry) r9
            java.util.List r9 = r9.children
            kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 r9 = kotlin.collections.CollectionsKt.asSequence(r9)
            com.android.systemui.statusbar.notification.collection.coordinator.SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$1 r2 = com.android.systemui.statusbar.notification.collection.coordinator.SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$1.INSTANCE
            kotlin.sequences.FlatteningSequence r9 = kotlin.sequences.SequencesKt.flatMap(r9, r2)
            r8.L$0 = r7
            r8.label = r6
            r0.getClass()
            java.util.Iterator r9 = r9.iterator()
            java.lang.Object r8 = r0.yieldAll(r9, r8)
            if (r8 != r1) goto L55
            goto L56
        L55:
            r8 = r3
        L56:
            if (r8 != r1) goto L9e
            goto L9d
        L59:
            boolean r2 = r9 instanceof com.android.systemui.statusbar.notification.collection.ListEntry
            if (r2 == 0) goto L9f
            com.android.systemui.statusbar.notification.collection.ListEntry r9 = (com.android.systemui.statusbar.notification.collection.ListEntry) r9
            com.android.systemui.statusbar.notification.collection.NotificationEntry r9 = r9.getRepresentativeEntry()
            if (r9 == 0) goto L72
            r8.L$0 = r0
            r8.L$1 = r7
            r2 = 0
            r8.I$0 = r2
            r8.label = r5
            r0.yield(r9, r8)
            return r1
        L72:
            com.android.systemui.statusbar.notification.collection.PipelineEntry r9 = r8.$pipelineEntry
            boolean r2 = r9 instanceof com.android.systemui.statusbar.notification.collection.GroupEntry
            if (r2 == 0) goto L9e
            com.android.systemui.statusbar.notification.collection.GroupEntry r9 = (com.android.systemui.statusbar.notification.collection.GroupEntry) r9
            java.util.List r9 = r9.mUnmodifiableChildren
            kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 r9 = kotlin.collections.CollectionsKt.asSequence(r9)
            com.android.systemui.statusbar.notification.collection.coordinator.SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$1 r2 = com.android.systemui.statusbar.notification.collection.coordinator.SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$1.INSTANCE
            kotlin.sequences.FlatteningSequence r9 = kotlin.sequences.SequencesKt.flatMap(r9, r2)
            r8.L$0 = r7
            r8.L$1 = r7
            r8.label = r4
            r0.getClass()
            java.util.Iterator r9 = r9.iterator()
            java.lang.Object r8 = r0.yieldAll(r9, r8)
            if (r8 != r1) goto L9a
            goto L9b
        L9a:
            r8 = r3
        L9b:
            if (r8 != r1) goto L9e
        L9d:
            return r1
        L9e:
            return r3
        L9f:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.coordinator.SensitiveContentCoordinatorKt$extractAllRepresentativeEntries$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
