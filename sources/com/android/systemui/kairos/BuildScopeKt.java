package com.android.systemui.kairos;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.kairos.BuildScopeKt$toState$1;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.internal.BuildScopeImpl$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.internal.BuildScopeImpl$$ExternalSyntheticLambda11;
import com.android.systemui.kairos.internal.BuildScopeImpl$$ExternalSyntheticLambda6;
import com.android.systemui.kairos.internal.BuildScopeImpl$events$1$1;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.util.CoroutinesKt;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import kotlin.InitializedLazyImpl;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BuildScopeKt {

    /* JADX INFO: renamed from: com.android.systemui.kairos.BuildScopeKt$asyncEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ BuildScope $this_asyncEvent;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function2 function2, BuildScope buildScope, Continuation continuation) {
            super(2, continuation);
            this.$block = function2;
            this.$this_asyncEvent = buildScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, this.$this_asyncEvent, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((BuildScopeImpl$events$1$1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
        
            if (r0.emit(r7, r6) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                com.android.systemui.kairos.internal.BuildScopeImpl$events$1$1 r0 = (com.android.systemui.kairos.internal.BuildScopeImpl$events$1$1) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r6.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L25
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L15
                kotlin.ResultKt.throwOnFailure(r7)
                goto L46
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                java.lang.Object r0 = r6.L$1
                com.android.systemui.kairos.internal.BuildScopeImpl$events$1$1 r0 = (com.android.systemui.kairos.internal.BuildScopeImpl$events$1$1) r0
                kotlin.ResultKt.throwOnFailure(r7)
                goto L39
            L25:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlin.jvm.functions.Function2 r7 = r6.$block
                com.android.systemui.kairos.BuildScope r2 = r6.$this_asyncEvent
                r6.L$0 = r5
                r6.L$1 = r0
                r6.label = r4
                java.lang.Object r7 = r7.invoke(r2, r6)
                if (r7 != r1) goto L39
                goto L45
            L39:
                r6.L$0 = r5
                r6.L$1 = r5
                r6.label = r3
                java.lang.Object r6 = r0.emit(r7, r6)
                if (r6 != r1) goto L46
            L45:
                return r1
            L46:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.BuildScopeKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.kairos.BuildScopeKt$awaitClose$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06651 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            BuildScopeKt.awaitClose(null, this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.kairos.BuildScopeKt$toEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06661 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $flow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06661(Continuation continuation, Flow flow) {
            super(2, continuation);
            this.$flow = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06661 c06661 = new C06661(continuation, this.$flow);
            c06661.L$0 = obj;
            return c06661;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06661) create((BuildScopeImpl$events$1$1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BuildScopeImpl$events$1$1 buildScopeImpl$events$1$1 = (BuildScopeImpl$events$1$1) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = this.$flow;
                BuildScopeKt$toState$1.AnonymousClass2 anonymousClass2 = new BuildScopeKt$toState$1.AnonymousClass2(i2);
                anonymousClass2.$$this$events = buildScopeImpl$events$1$1;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.label = 1;
                if (flow.collect(anonymousClass2, this) == coroutineSingletons) {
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

    public static final Pair applyLatestSpec(BuildScope buildScope, NameData nameData, EventsInit eventsInit, Function1 function1) {
        NameData fullNameTag;
        String[] strArr = {"applyLatestSpecForKey"};
        boolean z = TaggingKt.TaggingEnabled;
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = nameTaggingDisabled;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        EventsInit eventsInitMapCheap = EventsKt.mapCheap(eventsInit, new BuildScopeKt$$ExternalSyntheticLambda1(1));
        Pair pair = new Pair(Unit.INSTANCE, function1);
        BuildScopeImpl buildScopeImpl = (BuildScopeImpl) buildScope;
        Pair pairApplyLatestSpecForKey = buildScopeImpl.applyLatestSpecForKey(eventsInitMapCheap, new DeferredValue(new InitializedLazyImpl(Collections.singletonMap(pair.getFirst(), pair.getSecond()))), 1, fullNameTag);
        Events events = (Events) pairApplyLatestSpecForKey.component1();
        DeferredValue deferredValue = (DeferredValue) pairApplyLatestSpecForKey.component2();
        String[] strArr2 = {"outEvents"};
        if (!z) {
            nameData = nameTaggingDisabled;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2)), ((FullNameTag) nameData).operatorName);
        }
        EventsInit eventsInitMapMaybe = EventsKt.mapMaybe(events, nameData, new BuildScopeKt$$ExternalSyntheticLambda1(2));
        BuildScopeKt$$ExternalSyntheticLambda0 buildScopeKt$$ExternalSyntheticLambda0 = new BuildScopeKt$$ExternalSyntheticLambda0(1);
        buildScopeKt$$ExternalSyntheticLambda0.f$0 = deferredValue;
        VarHandle.storeStoreFence();
        BuildScopeImpl$$ExternalSyntheticLambda0 buildScopeImpl$$ExternalSyntheticLambda0 = new BuildScopeImpl$$ExternalSyntheticLambda0(0);
        buildScopeImpl$$ExternalSyntheticLambda0.f$0 = buildScopeKt$$ExternalSyntheticLambda0;
        buildScopeImpl$$ExternalSyntheticLambda0.f$1 = buildScopeImpl;
        VarHandle.storeStoreFence();
        return new Pair(eventsInitMapMaybe, new DeferredValue(buildScopeImpl.deferAsync(buildScopeImpl$$ExternalSyntheticLambda0)));
    }

    public static final Events asyncEvent(BuildScope buildScope, NameData nameData, Function2 function2) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(function2, buildScope, null);
        BuildScopeImpl buildScopeImpl = (BuildScopeImpl) buildScope;
        Events events = buildScopeImpl.events(nameData, anonymousClass1);
        String[] strArr = {"observeNoop"};
        if (!TaggingKt.TaggingEnabled) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        BuildScope.observeSync$default(buildScopeImpl, events, nameData, 2);
        return events;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void awaitClose(kotlin.jvm.functions.Function0 r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r0 = r5 instanceof com.android.systemui.kairos.BuildScopeKt.C06651
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.kairos.BuildScopeKt$awaitClose$1 r0 = (com.android.systemui.kairos.BuildScopeKt.C06651) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.kairos.BuildScopeKt$awaitClose$1 r0 = new com.android.systemui.kairos.BuildScopeKt$awaitClose$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L3a
            if (r1 == r2) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            java.lang.Object r4 = r0.L$0
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L38
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L38
            r5.<init>()     // Catch: java.lang.Throwable -> L38
            throw r5     // Catch: java.lang.Throwable -> L38
        L38:
            r5 = move-exception
            goto L45
        L3a:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L38
            r0.label = r2     // Catch: java.lang.Throwable -> L38
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)     // Catch: java.lang.Throwable -> L38
            return
        L45:
            r4.invoke()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.BuildScopeKt.awaitClose(kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):void");
    }

    public static final Events coalescingEvents(BuildScope buildScope, NameData nameData, Object obj, Function2 function2, Function2 function22) {
        BuildScopeKt$$ExternalSyntheticLambda0 buildScopeKt$$ExternalSyntheticLambda0 = new BuildScopeKt$$ExternalSyntheticLambda0(0);
        buildScopeKt$$ExternalSyntheticLambda0.f$0 = obj;
        VarHandle.storeStoreFence();
        BuildScopeImpl buildScopeImpl = (BuildScopeImpl) buildScope;
        buildScopeImpl.getClass();
        NameData nameData2 = TaggingKt.toNameData(nameData, "BuildScope.coalescingEvents");
        BuildScopeImpl$$ExternalSyntheticLambda6 buildScopeImpl$$ExternalSyntheticLambda6 = new BuildScopeImpl$$ExternalSyntheticLambda6();
        buildScopeImpl$$ExternalSyntheticLambda6.f$0 = nameData2;
        buildScopeImpl$$ExternalSyntheticLambda6.f$1 = buildScopeImpl;
        buildScopeImpl$$ExternalSyntheticLambda6.f$2 = function2;
        buildScopeImpl$$ExternalSyntheticLambda6.f$3 = buildScopeKt$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        return buildScopeImpl.buildEvents(nameData2, buildScopeImpl$$ExternalSyntheticLambda6, function22);
    }

    public static final EventsInit conflatedEvents(BuildScope buildScope, Function2 function2) {
        NameData nameData = TaggingKt.toNameData(TaggingKt.nameTag("BuildScope.conflatedEvents"), "BuildScope.conflatedEvents");
        Events eventsCoalescingEvents = coalescingEvents(buildScope, nameData, new Object(), new BuildScopeKt$$ExternalSyntheticLambda1(0), function2);
        String[] strArr = {"castFromAny"};
        if (!TaggingKt.TaggingEnabled) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        return EventsKt.mapCheap(eventsCoalescingEvents, nameData, new BuildScopeKt$$ExternalSyntheticLambda1(4));
    }

    public static final Job effect(BuildScope buildScope, NameData nameData, CoroutineContext coroutineContext, Function1 function1) {
        NameData fullNameTag;
        String[] strArr = {"launchScope"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        BuildScopeKt$$ExternalSyntheticLambda8 buildScopeKt$$ExternalSyntheticLambda8 = new BuildScopeKt$$ExternalSyntheticLambda8(2);
        buildScopeKt$$ExternalSyntheticLambda8.f$0 = nameData;
        buildScopeKt$$ExternalSyntheticLambda8.f$1 = function1;
        VarHandle.storeStoreFence();
        return launchScope(buildScope, fullNameTag, coroutineContext, buildScopeKt$$ExternalSyntheticLambda8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final CompletableDeferredImpl launchEffect(BuildScope buildScope, NameData nameData, CoroutineContext coroutineContext, Function2 function2) {
        CompletableDeferredImpl completableDeferredImplCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default();
        BuildScopeKt$$ExternalSyntheticLambda6 buildScopeKt$$ExternalSyntheticLambda6 = new BuildScopeKt$$ExternalSyntheticLambda6();
        buildScopeKt$$ExternalSyntheticLambda6.f$0 = nameData;
        buildScopeKt$$ExternalSyntheticLambda6.f$1 = completableDeferredImplCompletableDeferred$default;
        buildScopeKt$$ExternalSyntheticLambda6.f$2 = (SuspendLambda) function2;
        VarHandle.storeStoreFence();
        Job jobEffect = effect(buildScope, nameData, coroutineContext, buildScopeKt$$ExternalSyntheticLambda6);
        BuildScopeKt$$ExternalSyntheticLambda0 buildScopeKt$$ExternalSyntheticLambda0 = new BuildScopeKt$$ExternalSyntheticLambda0(3);
        buildScopeKt$$ExternalSyntheticLambda0.f$0 = completableDeferredImplCompletableDeferred$default;
        VarHandle.storeStoreFence();
        DisposableHandle disposableHandleInvokeOnCompletion = jobEffect.invokeOnCompletion(buildScopeKt$$ExternalSyntheticLambda0);
        BuildScopeKt$$ExternalSyntheticLambda8 buildScopeKt$$ExternalSyntheticLambda8 = new BuildScopeKt$$ExternalSyntheticLambda8(0);
        buildScopeKt$$ExternalSyntheticLambda8.f$0 = disposableHandleInvokeOnCompletion;
        buildScopeKt$$ExternalSyntheticLambda8.f$1 = jobEffect;
        VarHandle.storeStoreFence();
        completableDeferredImplCompletableDeferred$default.invokeOnCompletion(buildScopeKt$$ExternalSyntheticLambda8);
        return completableDeferredImplCompletableDeferred$default;
    }

    public static final Job launchScope(BuildScope buildScope, NameData nameData, CoroutineContext coroutineContext, Function1 function1) {
        NameData fullNameTag;
        BuildScopeImpl buildScopeImpl = (BuildScopeImpl) buildScope;
        buildScopeImpl.getClass();
        NameData nameData2 = TaggingKt.toNameData(nameData, "BuildScope.asyncScope");
        String[] strArr = {"stopEmitter"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData2 instanceof NameTaggingDisabled) {
            fullNameTag = nameData2;
        } else {
            if (!(nameData2 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr)), ((FullNameTag) nameData2).operatorName);
        }
        CoalescingMutableEvents coalescingMutableEventsNewStopEmitter = buildScopeImpl.newStopEmitter(fullNameTag);
        ContextScope contextScopeChildScope = CoroutinesKt.childScope(buildScopeImpl.coroutineScope, coroutineContext);
        Job job = JobKt.getJob(contextScopeChildScope.coroutineContext);
        BuildScopeImpl$$ExternalSyntheticLambda11 buildScopeImpl$$ExternalSyntheticLambda11 = new BuildScopeImpl$$ExternalSyntheticLambda11(0);
        buildScopeImpl$$ExternalSyntheticLambda11.f$0 = coalescingMutableEventsNewStopEmitter;
        VarHandle.storeStoreFence();
        job.invokeOnCompletion(buildScopeImpl$$ExternalSyntheticLambda11);
        BuildScopeImpl buildScopeImplNewChildBuildScope = buildScopeImpl.newChildBuildScope(contextScopeChildScope, coalescingMutableEventsNewStopEmitter, nameData2);
        BuildScopeImpl$$ExternalSyntheticLambda0 buildScopeImpl$$ExternalSyntheticLambda0 = new BuildScopeImpl$$ExternalSyntheticLambda0(3);
        buildScopeImpl$$ExternalSyntheticLambda0.f$0 = function1;
        buildScopeImpl$$ExternalSyntheticLambda0.f$1 = buildScopeImplNewChildBuildScope;
        VarHandle.storeStoreFence();
        return (Job) new Pair(new DeferredValue(buildScopeImpl.deferAsync(buildScopeImpl$$ExternalSyntheticLambda0)), JobKt.getJob(buildScopeImplNewChildBuildScope.coroutineScope.getCoroutineContext())).getSecond();
    }

    public static final StateInit mapLatestBuild(BuildScopeImpl buildScopeImpl, NameData nameData, State state, Function2 function2) {
        NameData fullNameTag;
        NameData fullNameTag2;
        String[] strArr = {"makeSpec"};
        boolean z = TaggingKt.TaggingEnabled;
        NameData fullNameTag3 = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = fullNameTag3;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        BuildScopeKt$$ExternalSyntheticLambda14 buildScopeKt$$ExternalSyntheticLambda14 = new BuildScopeKt$$ExternalSyntheticLambda14(1);
        buildScopeKt$$ExternalSyntheticLambda14.f$0 = function2;
        VarHandle.storeStoreFence();
        StateKt$$ExternalSyntheticLambda0 stateKt$$ExternalSyntheticLambda0 = new StateKt$$ExternalSyntheticLambda0(2);
        stateKt$$ExternalSyntheticLambda0.f$1 = state;
        stateKt$$ExternalSyntheticLambda0.f$0 = fullNameTag;
        stateKt$$ExternalSyntheticLambda0.f$2 = buildScopeKt$$ExternalSyntheticLambda14;
        VarHandle.storeStoreFence();
        StateInit stateInit = new StateInit(new Init(fullNameTag, stateKt$$ExternalSyntheticLambda0));
        String[] strArr2 = {"applyLatestSpec"};
        if (!z) {
            fullNameTag2 = fullNameTag3;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2)), ((FullNameTag) nameData).operatorName);
        }
        String[] strArr3 = {"changes"};
        if (z) {
            if (nameData instanceof NameTaggingDisabled) {
                fullNameTag3 = nameData;
            } else {
                if (!(nameData instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3)), ((FullNameTag) nameData).operatorName);
            }
        }
        EventsInit eventsInitChanges = StateKt.changes(stateInit, fullNameTag3);
        BuildScopeKt$$ExternalSyntheticLambda0 buildScopeKt$$ExternalSyntheticLambda0 = new BuildScopeKt$$ExternalSyntheticLambda0(2);
        buildScopeKt$$ExternalSyntheticLambda0.f$0 = stateInit;
        VarHandle.storeStoreFence();
        Pair pairApplyLatestSpec = applyLatestSpec(buildScopeImpl, fullNameTag2, eventsInitChanges, buildScopeKt$$ExternalSyntheticLambda0);
        return buildScopeImpl.stateScope.holdStateDeferred((Events) pairApplyLatestSpec.component1(), (DeferredValue) pairApplyLatestSpec.component2(), nameData);
    }

    public static final StateInit rebuildOn(BuildScope buildScope, Events events, PartialNameTag partialNameTag, Function1 function1) {
        NameData fullNameTag;
        NameData nameData = TaggingKt.toNameData(partialNameTag, "BuildScope.rebuildOn");
        String[] strArr = {"makeSpec"};
        boolean z = TaggingKt.TaggingEnabled;
        NameData fullNameTag2 = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = fullNameTag2;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        BuildScopeKt$$ExternalSyntheticLambda5 buildScopeKt$$ExternalSyntheticLambda5 = new BuildScopeKt$$ExternalSyntheticLambda5(0);
        buildScopeKt$$ExternalSyntheticLambda5.f$0 = function1;
        VarHandle.storeStoreFence();
        EventsInit eventsInitMapCheap = EventsKt.mapCheap(events, fullNameTag, buildScopeKt$$ExternalSyntheticLambda5);
        String[] strArr2 = {"applyLatestSpec"};
        if (z) {
            if (nameData instanceof NameTaggingDisabled) {
                fullNameTag2 = nameData;
            } else {
                if (!(nameData instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2)), ((FullNameTag) nameData).operatorName);
            }
        }
        Pair pairApplyLatestSpec = applyLatestSpec(buildScope, fullNameTag2, eventsInitMapCheap, function1);
        return ((BuildScopeImpl) buildScope).stateScope.holdStateDeferred((Events) pairApplyLatestSpec.component1(), (DeferredValue) pairApplyLatestSpec.component2(), nameData);
    }

    public static final Events toEvents(BuildScope buildScope, NameData nameData, Flow flow) {
        return ((BuildScopeImpl) buildScope).events(nameData, new C06661(null, flow));
    }

    public static final Events mapLatestBuild(BuildScope buildScope, NameData nameData, EventsInit eventsInit, Function2 function2) {
        NameData fullNameTag;
        String[] strArr = {"makeSpec"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        BuildScopeKt$$ExternalSyntheticLambda14 buildScopeKt$$ExternalSyntheticLambda14 = new BuildScopeKt$$ExternalSyntheticLambda14(0);
        buildScopeKt$$ExternalSyntheticLambda14.f$0 = function2;
        VarHandle.storeStoreFence();
        return (Events) applyLatestSpec(buildScope, nameData, EventsKt.mapCheap(eventsInit, fullNameTag, buildScopeKt$$ExternalSyntheticLambda14), new BuildScopeKt$$ExternalSyntheticLambda21()).getFirst();
    }
}
