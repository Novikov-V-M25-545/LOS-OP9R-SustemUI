package com.android.systemui;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.kairos.CoalescingPolicy;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.kairos.KairosNetworkKt;
import com.android.systemui.kairos.RootKairosNetwork;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import java.util.Set;
import javax.inject.Provider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KairosCoreStartable implements CoreStartable, KairosNetwork {
    public final Provider activatables;
    public final CoroutineScope appScope;
    public final CompletableDeferredImpl started;
    public final RootKairosNetwork unwrappedNetwork;

    /* JADX INFO: renamed from: com.android.systemui.KairosCoreStartable$activateSpec$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return KairosCoreStartable.this.activateSpec(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.KairosCoreStartable$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05701 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public C05701(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KairosCoreStartable.this.new C05701(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05701) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Set set = (Set) KairosCoreStartable.this.activatables.get();
                RootKairosNetwork rootKairosNetwork = KairosCoreStartable.this.unwrappedNetwork;
                PartialNameTag partialNameTagNameTag = TaggingKt.nameTag("KairosCoreStartable");
                KairosCoreStartable kairosCoreStartable = KairosCoreStartable.this;
                KairosCoreStartable$start$1$$ExternalSyntheticLambda0 kairosCoreStartable$start$1$$ExternalSyntheticLambda0 = new KairosCoreStartable$start$1$$ExternalSyntheticLambda0();
                kairosCoreStartable$start$1$$ExternalSyntheticLambda0.f$0 = set;
                kairosCoreStartable$start$1$$ExternalSyntheticLambda0.f$1 = kairosCoreStartable;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.label = 1;
                if (rootKairosNetwork.$$delegate_1.activateSpec(partialNameTagNameTag, kairosCoreStartable$start$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.KairosCoreStartable$transact$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05711 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05711(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return KairosCoreStartable.this.transact(this, null);
        }
    }

    public KairosCoreStartable(CoroutineScope coroutineScope, dagger.internal.Provider provider, CoroutineDispatcher coroutineDispatcher) {
        CoalescingPolicy coalescingPolicy = CoalescingPolicy.Eager;
        RootKairosNetwork rootKairosNetworkLaunchKairosNetwork = KairosNetworkKt.launchKairosNetwork(coroutineScope, coroutineDispatcher);
        this.appScope = coroutineScope;
        this.activatables = provider;
        this.unwrappedNetwork = rootKairosNetworkLaunchKairosNetwork;
        this.started = CompletableDeferredKt.CompletableDeferred$default();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (r5.unwrappedNetwork.$$delegate_1.activateSpec(r6, r7, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.kairos.KairosNetwork
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object activateSpec(com.android.systemui.kairos.util.NameTag r6, kotlin.jvm.functions.Function1 r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.KairosCoreStartable.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.KairosCoreStartable$activateSpec$1 r0 = (com.android.systemui.KairosCoreStartable.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.KairosCoreStartable$activateSpec$1 r0 = new com.android.systemui.KairosCoreStartable$activateSpec$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r8 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r8
            r0.<init>(r8)
        L1a:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L49
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r5 = r0.L$1
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r5 = r0.L$0
            com.android.systemui.kairos.util.NameTag r5 = (com.android.systemui.kairos.util.NameTag) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6d
        L34:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3c:
            java.lang.Object r6 = r0.L$1
            r7 = r6
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r6 = r0.L$0
            com.android.systemui.kairos.util.NameTag r6 = (com.android.systemui.kairos.util.NameTag) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L49:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            kotlinx.coroutines.CompletableDeferredImpl r8 = r5.started
            java.lang.Object r8 = r8.awaitInternal(r0)
            if (r8 != r1) goto L5b
            goto L6c
        L5b:
            r8 = 0
            r0.L$0 = r8
            r0.L$1 = r8
            r0.label = r3
            com.android.systemui.kairos.RootKairosNetwork r5 = r5.unwrappedNetwork
            com.android.systemui.kairos.LocalNetwork r5 = r5.$$delegate_1
            java.lang.Object r5 = r5.activateSpec(r6, r7, r0)
            if (r5 != r1) goto L6d
        L6c:
            return r1
        L6d:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.KairosCoreStartable.activateSpec(com.android.systemui.kairos.util.NameTag, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.appScope, null, null, new C05701(null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.kairos.KairosNetwork
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object transact(kotlin.coroutines.Continuation r6, kotlin.jvm.functions.Function1 r7) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.KairosCoreStartable.C05711
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.KairosCoreStartable$transact$1 r0 = (com.android.systemui.KairosCoreStartable.C05711) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.KairosCoreStartable$transact$1 r0 = new com.android.systemui.KairosCoreStartable$transact$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r6 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r6
            r0.<init>(r6)
        L1a:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.L$0
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.ResultKt.throwOnFailure(r6)
            return r6
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            java.lang.Object r7 = r0.L$0
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            kotlin.ResultKt.throwOnFailure(r6)
            goto L50
        L40:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r7
            r0.label = r4
            kotlinx.coroutines.CompletableDeferredImpl r6 = r5.started
            java.lang.Object r6 = r6.awaitInternal(r0)
            if (r6 != r1) goto L50
            goto L5f
        L50:
            r6 = 0
            r0.L$0 = r6
            r0.label = r3
            com.android.systemui.kairos.RootKairosNetwork r5 = r5.unwrappedNetwork
            com.android.systemui.kairos.LocalNetwork r5 = r5.$$delegate_1
            java.lang.Object r5 = r5.transact(r0, r7)
            if (r5 != r1) goto L60
        L5f:
            return r1
        L60:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.KairosCoreStartable.transact(kotlin.coroutines.Continuation, kotlin.jvm.functions.Function1):java.lang.Object");
    }
}
