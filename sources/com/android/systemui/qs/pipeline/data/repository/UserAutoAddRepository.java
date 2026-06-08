package com.android.systemui.qs.pipeline.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger$$ExternalSyntheticLambda0;
import com.android.systemui.util.settings.SecureSettings;
import java.util.ArrayList;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserAutoAddRepository {
    public StateFlow _autoAdded;
    public CoroutineScope applicationScope;
    public CoroutineDispatcher bgDispatcher;
    public SharedFlowImpl changeEvents;
    public QSPipelineLogger logger;
    public SecureSettings secureSettings;
    public int userId;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface ChangeAction {
        Set apply(Set set);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MarkTile implements ChangeAction {
        public TileSpec tileSpec;

        @Override // com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository.ChangeAction
        public final Set apply(Set set) {
            Set mutableSet = CollectionsKt.toMutableSet(set);
            mutableSet.add(this.tileSpec);
            return mutableSet;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MarkTile) && Intrinsics.areEqual(this.tileSpec, ((MarkTile) obj).tileSpec);
        }

        public final int hashCode() {
            return this.tileSpec.hashCode();
        }

        public final String toString() {
            return "MarkTile(tileSpec=" + this.tileSpec + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RestoreTiles implements ChangeAction {
        public RestoreData restoredData;

        @Override // com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository.ChangeAction
        public final Set apply(Set set) {
            return SetsKt.plus(set, (Iterable) this.restoredData.restoredAutoAddedTiles);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RestoreTiles) && Intrinsics.areEqual(this.restoredData, ((RestoreTiles) obj).restoredData);
        }

        public final int hashCode() {
            return this.restoredData.hashCode();
        }

        public final String toString() {
            return "RestoreTiles(restoredData=" + this.restoredData + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UnmarkTile implements ChangeAction {
        public TileSpec tileSpec;

        @Override // com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository.ChangeAction
        public final Set apply(Set set) {
            Set mutableSet = CollectionsKt.toMutableSet(set);
            mutableSet.remove(this.tileSpec);
            return mutableSet;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof UnmarkTile) && Intrinsics.areEqual(this.tileSpec, ((UnmarkTile) obj).tileSpec);
        }

        public final int hashCode() {
            return this.tileSpec.hashCode();
        }

        public final String toString() {
            return "UnmarkTile(tileSpec=" + this.tileSpec + ")";
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$autoAdded$1, reason: invalid class name */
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
            return UserAutoAddRepository.this.autoAdded(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$autoAdded$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = UserAutoAddRepository.this.new AnonymousClass3((Continuation) obj3);
            anonymousClass3.L$0 = (Set) obj;
            anonymousClass3.L$1 = (ChangeAction) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Set set = (Set) this.L$0;
            ChangeAction changeAction = (ChangeAction) this.L$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Set setApply = changeAction.apply(set);
            UserAutoAddRepository userAutoAddRepository = UserAutoAddRepository.this;
            if (changeAction instanceof RestoreTiles) {
                QSPipelineLogger qSPipelineLogger = userAutoAddRepository.logger;
                int i = userAutoAddRepository.userId;
                LogBuffer logBuffer = qSPipelineLogger.tileAutoAddLogBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("QSAutoAddableLog", LogLevel.DEBUG, new QSPipelineLogger$$ExternalSyntheticLambda0(4), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = setApply.toString();
                logMessageImpl.int1 = i;
                logBuffer.commit(logMessageObtain);
            }
            return setApply;
        }
    }

    public static final Object access$store(UserAutoAddRepository userAutoAddRepository, Set set, Continuation continuation) throws Throwable {
        userAutoAddRepository.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (!(((TileSpec) obj) instanceof TileSpec.Invalid)) {
                arrayList.add(obj);
            }
        }
        Object objWithContext = BuildersKt.withContext(userAutoAddRepository.bgDispatcher, new UserAutoAddRepository$store$2(userAutoAddRepository, CollectionsKt.joinToString$default(arrayList, ",", null, null, new PropertyReference1Impl() { // from class: com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$store$toStore$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj2) {
                return ((TileSpec) obj2).getSpec();
            }
        }, 30), null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00bc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object autoAdded(kotlin.coroutines.jvm.internal.ContinuationImpl r14) throws java.lang.Throwable {
        /*
            r13 = this;
            kotlinx.coroutines.CoroutineDispatcher r0 = r13.bgDispatcher
            boolean r1 = r14 instanceof com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r14
            com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$autoAdded$1 r1 = (com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$autoAdded$1 r1 = new com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$autoAdded$1
            r1.<init>(r14)
        L1a:
            java.lang.Object r14 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L46
            if (r3 == r5) goto L3a
            if (r3 != r4) goto L32
            java.lang.Object r0 = r1.L$0
            com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository r0 = (com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto La5
        L32:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3a:
            java.lang.Object r3 = r1.L$1
            kotlinx.coroutines.flow.Flow r3 = (kotlinx.coroutines.flow.Flow) r3
            java.lang.Object r5 = r1.L$0
            com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository r5 = (com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository) r5
            kotlin.ResultKt.throwOnFailure(r14)
            goto L62
        L46:
            kotlin.ResultKt.throwOnFailure(r14)
            kotlinx.coroutines.flow.StateFlow r14 = r13._autoAdded
            if (r14 != 0) goto Lb8
            kotlinx.coroutines.flow.SharedFlowImpl r3 = r13.changeEvents
            r1.L$0 = r13
            r1.L$1 = r3
            r1.label = r5
            com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$load$2 r14 = new com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$load$2
            r14.<init>(r13, r6)
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r0, r14, r1)
            if (r14 != r2) goto L61
            goto La3
        L61:
            r5 = r13
        L62:
            r7 = r14
            java.util.Set r7 = (java.util.Set) r7
            com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger r8 = r13.logger
            int r9 = r13.userId
            com.android.systemui.log.LogBuffer r8 = r8.tileAutoAddLogBuffer
            com.android.systemui.log.core.LogLevel r10 = com.android.systemui.log.core.LogLevel.DEBUG
            com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger$$ExternalSyntheticLambda0 r11 = new com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger$$ExternalSyntheticLambda0
            r12 = 12
            r11.<init>(r12)
            java.lang.String r12 = "QSAutoAddableLog"
            com.android.systemui.log.core.LogMessage r10 = r8.obtain(r12, r10, r11, r6)
            java.lang.String r7 = r7.toString()
            r11 = r10
            com.android.systemui.log.LogMessageImpl r11 = (com.android.systemui.log.LogMessageImpl) r11
            r11.str1 = r7
            r11.int1 = r9
            r8.commit(r10)
            com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$autoAdded$3 r7 = new com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$autoAdded$3
            r7.<init>(r6)
            kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 r14 = kotlinx.coroutines.flow.FlowKt.runningFold(r3, r14, r7)
            kotlinx.coroutines.flow.Flow r14 = kotlinx.coroutines.flow.FlowKt.flowOn(r14, r0)
            kotlinx.coroutines.CoroutineScope r0 = r13.applicationScope
            r1.L$0 = r5
            r1.L$1 = r6
            r1.label = r4
            java.lang.Object r14 = kotlinx.coroutines.flow.FlowKt.stateIn(r14, r0, r1)
            if (r14 != r2) goto La4
        La3:
            return r2
        La4:
            r0 = r5
        La5:
            kotlinx.coroutines.flow.StateFlow r14 = (kotlinx.coroutines.flow.StateFlow) r14
            kotlinx.coroutines.CoroutineScope r7 = r13.applicationScope
            kotlinx.coroutines.CoroutineDispatcher r9 = r13.bgDispatcher
            com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$startFlowCollections$1 r11 = new com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository$startFlowCollections$1
            r11.<init>(r13, r6, r14)
            r12 = 5
            r8 = 0
            r10 = 0
            com.android.app.tracing.coroutines.CoroutineTracingKt.launchTraced$default(r7, r8, r9, r10, r11, r12)
            r0._autoAdded = r14
        Lb8:
            kotlinx.coroutines.flow.StateFlow r13 = r13._autoAdded
            if (r13 != 0) goto Lbd
            return r6
        Lbd:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.UserAutoAddRepository.autoAdded(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
