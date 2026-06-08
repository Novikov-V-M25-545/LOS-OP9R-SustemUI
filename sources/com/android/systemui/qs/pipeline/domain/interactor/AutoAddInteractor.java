package com.android.systemui.qs.pipeline.domain.interactor;

import android.util.IndentingPrintWriter;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.qs.pipeline.data.repository.AutoAddSettingRepository;
import com.android.systemui.qs.pipeline.domain.model.AutoAddTracking;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AutoAddInteractor implements Dumpable {
    public final Set autoAddables;
    public CurrentTilesInteractor currentTilesInteractor;
    public final DumpManager dumpManager;
    public final AtomicBoolean initialized = new AtomicBoolean(false);
    public final QSPipelineLogger qsPipelineLogger;
    public final AutoAddSettingRepository repository;
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$init$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CurrentTilesInteractor $currentTilesInteractor;
        int label;
        final /* synthetic */ AutoAddInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$init$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02731 extends SuspendLambda implements Function2 {
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ AutoAddInteractor this$0;

            /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$init$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C02741 extends SuspendLambda implements Function2 {
                final /* synthetic */ int $userId;
                private /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ AutoAddInteractor this$0;

                /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$init$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C02751 extends SuspendLambda implements Function2 {
                    final /* synthetic */ int $userId;
                    private /* synthetic */ Object L$0;
                    int label;
                    final /* synthetic */ AutoAddInteractor this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C02751(AutoAddInteractor autoAddInteractor, int i, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = autoAddInteractor;
                        this.$userId = i;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        C02751 c02751 = new C02751(this.this$0, this.$userId, continuation);
                        c02751.L$0 = obj;
                        return c02751;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C02751) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            AutoAddInteractor autoAddInteractor = this.this$0;
                            int i2 = this.$userId;
                            this.L$0 = null;
                            this.label = 1;
                            if (AutoAddInteractor.access$collectAutoAddSignalsForUser(autoAddInteractor, coroutineScope, i2, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$init$1$1$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass2 extends SuspendLambda implements Function2 {
                    final /* synthetic */ int $userId;
                    int label;
                    final /* synthetic */ AutoAddInteractor this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(AutoAddInteractor autoAddInteractor, int i, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = autoAddInteractor;
                        this.$userId = i;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass2(this.this$0, this.$userId, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        Unit unit = Unit.INSTANCE;
                        if (i != 0) {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return unit;
                        }
                        ResultKt.throwOnFailure(obj);
                        AutoAddInteractor autoAddInteractor = this.this$0;
                        int i2 = this.$userId;
                        this.label = 1;
                        Set set = autoAddInteractor.autoAddables;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((AutoAddable) it.next()).getAutoAddTracking());
                        }
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i3 = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj2 = arrayList.get(i4);
                            i4++;
                            if (obj2 instanceof AutoAddTracking.IfNotAdded) {
                                arrayList2.add(obj2);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        int size2 = arrayList2.size();
                        while (i3 < size2) {
                            Object obj3 = arrayList2.get(i3);
                            i3++;
                            arrayList3.add(((AutoAddTracking.IfNotAdded) obj3).spec);
                        }
                        CurrentTilesInteractor currentTilesInteractor = autoAddInteractor.currentTilesInteractor;
                        if (currentTilesInteractor == null) {
                            currentTilesInteractor = null;
                        }
                        ReadonlyStateFlow readonlyStateFlow = ((CurrentTilesInteractorImpl) currentTilesInteractor).currentTiles;
                        AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3 autoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3 = new AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3();
                        autoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3.$trackIfNotAddedSpecs = arrayList3;
                        autoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3.this$0 = autoAddInteractor;
                        autoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3.$userId = i2;
                        VarHandle.storeStoreFence();
                        AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$$inlined$map$1$2 autoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$$inlined$map$1$2 = new AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$$inlined$map$1$2();
                        autoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$$inlined$map$1$2.$this_unsafeFlow = autoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3;
                        VarHandle.storeStoreFence();
                        Object objCollect = readonlyStateFlow.$$delegate_0.collect(autoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$$inlined$map$1$2, this);
                        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (objCollect != coroutineSingletons2) {
                            objCollect = unit;
                        }
                        if (objCollect != coroutineSingletons2) {
                            objCollect = unit;
                        }
                        return objCollect == coroutineSingletons ? coroutineSingletons : unit;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02741(AutoAddInteractor autoAddInteractor, int i, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = autoAddInteractor;
                    this.$userId = i;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C02741 c02741 = new C02741(this.this$0, this.$userId, continuation);
                    c02741.L$0 = obj;
                    return c02741;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    C02741 c02741 = (C02741) create((CoroutineScope) obj, (Continuation) obj2);
                    Unit unit = Unit.INSTANCE;
                    c02741.invokeSuspend(unit);
                    return unit;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02751(this.this$0, this.$userId, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.this$0, this.$userId, null), 7);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02731(AutoAddInteractor autoAddInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = autoAddInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C02731 c02731 = new C02731(this.this$0, continuation);
                c02731.I$0 = ((Number) obj).intValue();
                return c02731;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02731) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.I$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    C02741 c02741 = new C02741(this.this$0, i, null);
                    this.I$0 = i;
                    this.label = 1;
                    if (CoroutineScopeKt.coroutineScope(this, c02741) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CurrentTilesInteractor currentTilesInteractor, AutoAddInteractor autoAddInteractor, Continuation continuation) {
            super(2, continuation);
            this.$currentTilesInteractor = currentTilesInteractor;
            this.this$0 = autoAddInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$currentTilesInteractor, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ReadonlyStateFlow readonlyStateFlow = ((CurrentTilesInteractorImpl) this.$currentTilesInteractor).userId;
                C02731 c02731 = new C02731(this.this$0, null);
                this.label = 1;
                if (FlowKt.collectLatest(readonlyStateFlow, c02731, this) == coroutineSingletons) {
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

    public AutoAddInteractor(Set set, AutoAddSettingRepository autoAddSettingRepository, DumpManager dumpManager, QSPipelineLogger qSPipelineLogger, CoroutineScope coroutineScope) {
        this.autoAddables = set;
        this.repository = autoAddSettingRepository;
        this.dumpManager = dumpManager;
        this.qsPipelineLogger = qSPipelineLogger;
        this.scope = coroutineScope;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fa, code lost:
    
        if (r12.collect(r2, r0) != r1) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$collectAutoAddSignalsForUser(com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor r10, kotlinx.coroutines.CoroutineScope r11, int r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor.access$collectAutoAddSignalsForUser(com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor, kotlinx.coroutines.CoroutineScope, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("AutoAddables:");
        indentingPrintWriterAsIndenting.increaseIndent();
        Iterator it = this.autoAddables.iterator();
        while (it.hasNext()) {
            indentingPrintWriterAsIndenting.println(((AutoAddable) it.next()).getDescription());
        }
        indentingPrintWriterAsIndenting.decreaseIndent();
    }

    public final void init(CurrentTilesInteractor currentTilesInteractor) {
        if (this.initialized.compareAndSet(false, true)) {
            this.currentTilesInteractor = currentTilesInteractor;
            this.dumpManager.registerNormalDumpable("AutoAddInteractor", this);
            CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(currentTilesInteractor, this, null), 7);
        }
    }
}
