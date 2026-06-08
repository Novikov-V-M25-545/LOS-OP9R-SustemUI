package com.android.systemui.qs.pipeline.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.data.repository.AutoAddSettingRepository;
import com.android.systemui.qs.pipeline.data.repository.QSSettingsRestoredBroadcastRepository;
import com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RestoreReconciliationInteractor {
    public final CoroutineScope applicationScope;
    public final AutoAddSettingRepository autoAddRepository;
    public final CoroutineDispatcher backgroundDispatcher;
    public final QSPipelineLogger qsPipelineLogger;
    public final QSSettingsRestoredBroadcastRepository qsSettingsRestoredRepository;
    public final Set restoreProcessors;
    public final TileSpecSettingsRepository tileSpecRepository;

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.interactor.RestoreReconciliationInteractor$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.interactor.RestoreReconciliationInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02771 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ RestoreReconciliationInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02771(RestoreReconciliationInteractor restoreReconciliationInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = restoreReconciliationInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C02771 c02771 = new C02771(this.this$0, continuation);
                c02771.L$0 = obj;
                return c02771;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02771) create((RestoreData) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                RestoreData restoreData = (RestoreData) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AutoAddSettingRepository autoAddSettingRepository = this.this$0.autoAddRepository;
                    int i2 = restoreData.userId;
                    this.L$0 = restoreData;
                    this.label = 1;
                    obj = autoAddSettingRepository.autoAddedTiles(i2, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                FlowKt__LimitKt$take$$inlined$unsafeFlow$1 flowKt__LimitKt$take$$inlined$unsafeFlow$1Take = FlowKt.take((Flow) obj, 1);
                RestoreReconciliationInteractor$start$1$1$invokeSuspend$$inlined$map$1 restoreReconciliationInteractor$start$1$1$invokeSuspend$$inlined$map$1 = new RestoreReconciliationInteractor$start$1$1$invokeSuspend$$inlined$map$1();
                restoreReconciliationInteractor$start$1$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__LimitKt$take$$inlined$unsafeFlow$1Take;
                restoreReconciliationInteractor$start$1$1$invokeSuspend$$inlined$map$1.$data$inlined = restoreData;
                VarHandle.storeStoreFence();
                return restoreReconciliationInteractor$start$1$1$invokeSuspend$$inlined$map$1;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.interactor.RestoreReconciliationInteractor$start$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ RestoreReconciliationInteractor this$0;

            /* JADX WARN: Code restructure failed: missing block: B:24:0x00d4, code lost:
            
                if (kotlin.Unit.INSTANCE == r3) goto L59;
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x013b, code lost:
            
                if (r6 != r3) goto L41;
             */
            /* JADX WARN: Code restructure failed: missing block: B:58:0x01a5, code lost:
            
                if (r1 == r3) goto L59;
             */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00b4  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00ed  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0122  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x0152  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x01bc  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00d4 -> B:26:0x00d8). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x01a5 -> B:60:0x01a8). Please report as a decompilation issue!!! */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(kotlin.Pair r17, kotlin.coroutines.Continuation r18) {
                /*
                    Method dump skipped, instruction units count: 447
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.interactor.RestoreReconciliationInteractor.AnonymousClass1.AnonymousClass2.emit(kotlin.Pair, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RestoreReconciliationInteractor.this.new AnonymousClass1(continuation);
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
                RestoreReconciliationInteractor restoreReconciliationInteractor = RestoreReconciliationInteractor.this;
                FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1 flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1FlatMapConcat = FlowKt.flatMapConcat(restoreReconciliationInteractor.qsSettingsRestoredRepository.restoreData, new C02771(restoreReconciliationInteractor, null));
                RestoreReconciliationInteractor restoreReconciliationInteractor2 = RestoreReconciliationInteractor.this;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = restoreReconciliationInteractor2;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1FlatMapConcat.collect(anonymousClass2, this) == coroutineSingletons) {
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

    public RestoreReconciliationInteractor(TileSpecSettingsRepository tileSpecSettingsRepository, AutoAddSettingRepository autoAddSettingRepository, QSSettingsRestoredBroadcastRepository qSSettingsRestoredBroadcastRepository, Set set, QSPipelineLogger qSPipelineLogger, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.tileSpecRepository = tileSpecSettingsRepository;
        this.autoAddRepository = autoAddSettingRepository;
        this.qsSettingsRestoredRepository = qSSettingsRestoredBroadcastRepository;
        this.restoreProcessors = set;
        this.qsPipelineLogger = qSPipelineLogger;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
    }

    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.backgroundDispatcher, null, new AnonymousClass1(null), 5);
    }
}
