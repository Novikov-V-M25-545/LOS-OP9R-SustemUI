package com.android.systemui.kairos;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.kairos.internal.Network;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LocalNetwork implements KairosNetwork {
    public final Lazy deathSignalLazy;
    public final NameData nameData;
    public final Network network;
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: com.android.systemui.kairos.LocalNetwork$activateSpec$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ NameTag $name;
        final /* synthetic */ Function1 $spec;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ LocalNetwork this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NameTag nameTag, LocalNetwork localNetwork, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$name = nameTag;
            this.this$0 = localNetwork;
            this.$spec = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$name, this.this$0, this.$spec, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            NameData fullNameTag;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NameData nameData = TaggingKt.toNameData(this.$name, "KairosNetwork.activateSpec");
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            LocalNetwork localNetwork = this.this$0;
            if (!TaggingKt.TaggingEnabled) {
                fullNameTag = NameTaggingDisabled.INSTANCE;
            } else if (nameData instanceof NameTaggingDisabled) {
                fullNameTag = nameData;
            } else {
                if (!(nameData instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
                LocalNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1 localNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1 = new LocalNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1(0);
                FullNameTag fullNameTag2 = (FullNameTag) nameData;
                localNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1.$this_mapName = fullNameTag2;
                VarHandle.storeStoreFence();
                fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, localNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1), fullNameTag2.operatorName);
            }
            localNetwork.getClass();
            CoalescingMutableEvents coalescingMutableEvents = new CoalescingMutableEvents(TaggingKt.toNameData(fullNameTag, "KairosNetwork.conflatedMutableEvents"), new LocalNetwork$$ExternalSyntheticLambda1(), localNetwork.network, new LocalNetwork$$ExternalSyntheticLambda2());
            Job job = JobKt.getJob(coroutineScope.getCoroutineContext());
            LocalNetwork$activateSpec$2$$ExternalSyntheticLambda0 localNetwork$activateSpec$2$$ExternalSyntheticLambda0 = new LocalNetwork$activateSpec$2$$ExternalSyntheticLambda0();
            localNetwork$activateSpec$2$$ExternalSyntheticLambda0.f$0 = ref$ObjectRef;
            localNetwork$activateSpec$2$$ExternalSyntheticLambda0.f$1 = coalescingMutableEvents;
            VarHandle.storeStoreFence();
            job.invokeOnCompletion(localNetwork$activateSpec$2$$ExternalSyntheticLambda0);
            StandaloneCoroutine standaloneCoroutineLaunch$default = BuildersKt.launch$default(coroutineScope, null, CoroutineStart.LAZY, new LocalNetwork$activateSpec$2$job$1(this.this$0, ref$ObjectRef, coroutineScope, coalescingMutableEvents, nameData, this.$spec, null), 1);
            Job job2 = JobKt.getJob(this.this$0.scope.getCoroutineContext());
            LocalNetwork$$ExternalSyntheticLambda0 localNetwork$$ExternalSyntheticLambda0 = new LocalNetwork$$ExternalSyntheticLambda0(2);
            localNetwork$$ExternalSyntheticLambda0.f$0 = standaloneCoroutineLaunch$default;
            VarHandle.storeStoreFence();
            ref$ObjectRef.element = job2.invokeOnCompletion(localNetwork$$ExternalSyntheticLambda0);
            standaloneCoroutineLaunch$default.start();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.kairos.LocalNetwork$awaitOrCancel$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return LocalNetwork.this.awaitOrCancel(null, this);
        }
    }

    public LocalNetwork(NameData nameData, Network network, CoroutineScope coroutineScope, Lazy lazy) {
        this.nameData = nameData;
        this.network = network;
        this.scope = coroutineScope;
        this.deathSignalLazy = lazy;
        TaggingKt.forceInit(nameData);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$joinOrCancel(com.android.systemui.kairos.LocalNetwork r4, kotlinx.coroutines.Job r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof com.android.systemui.kairos.LocalNetwork$joinOrCancel$1
            if (r0 == 0) goto L16
            r0 = r6
            com.android.systemui.kairos.LocalNetwork$joinOrCancel$1 r0 = (com.android.systemui.kairos.LocalNetwork$joinOrCancel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.kairos.LocalNetwork$joinOrCancel$1 r0 = new com.android.systemui.kairos.LocalNetwork$joinOrCancel$1
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r4 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L30
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.Job r5 = (kotlinx.coroutines.Job) r5
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.util.concurrent.CancellationException -> L2e
            goto L46
        L2e:
            r4 = move-exception
            goto L49
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.ResultKt.throwOnFailure(r4)
            r0.L$0 = r5     // Catch: java.util.concurrent.CancellationException -> L2e
            r0.label = r2     // Catch: java.util.concurrent.CancellationException -> L2e
            java.lang.Object r4 = r5.join(r0)     // Catch: java.util.concurrent.CancellationException -> L2e
            if (r4 != r6) goto L46
            return r6
        L46:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L49:
            r5.cancel(r4)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.LocalNetwork.access$joinOrCancel(com.android.systemui.kairos.LocalNetwork, kotlinx.coroutines.Job, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.kairos.KairosNetwork
    public final Object activateSpec(NameTag nameTag, Function1 function1, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new AnonymousClass2(nameTag, this, function1, null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object awaitOrCancel(kotlinx.coroutines.CompletableDeferredImpl r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.kairos.LocalNetwork.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.kairos.LocalNetwork$awaitOrCancel$1 r0 = (com.android.systemui.kairos.LocalNetwork.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.kairos.LocalNetwork$awaitOrCancel$1 r0 = new com.android.systemui.kairos.LocalNetwork$awaitOrCancel$1
            r0.<init>(r6)
        L18:
            java.lang.Object r4 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.Deferred r5 = (kotlinx.coroutines.Deferred) r5
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.util.concurrent.CancellationException -> L2b
            return r4
        L2b:
            r4 = move-exception
            goto L44
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.throwOnFailure(r4)
            r0.L$0 = r5     // Catch: java.util.concurrent.CancellationException -> L2b
            r0.label = r2     // Catch: java.util.concurrent.CancellationException -> L2b
            java.lang.Object r4 = r5.awaitInternal(r0)     // Catch: java.util.concurrent.CancellationException -> L2b
            if (r4 != r6) goto L43
            return r6
        L43:
            return r4
        L44:
            kotlinx.coroutines.JobSupport r5 = (kotlinx.coroutines.JobSupport) r5
            r5.cancelInternal(r4)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.LocalNetwork.awaitOrCancel(kotlinx.coroutines.CompletableDeferredImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final String toString() {
        return super.toString() + "[" + this.nameData + "]";
    }

    @Override // com.android.systemui.kairos.KairosNetwork
    public final Object transact(Continuation continuation, Function1 function1) {
        LocalNetwork$$ExternalSyntheticLambda0 localNetwork$$ExternalSyntheticLambda0 = new LocalNetwork$$ExternalSyntheticLambda0(0);
        localNetwork$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        return awaitOrCancel(this.network.transaction(localNetwork$$ExternalSyntheticLambda0), (ContinuationImpl) continuation);
    }
}
