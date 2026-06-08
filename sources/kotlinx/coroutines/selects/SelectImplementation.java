package kotlinx.coroutines.selects;

import androidx.constraintlayout.widget.ConstraintSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.CancelHandler;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.channels.BufferedChannel$$ExternalSyntheticLambda0;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SelectImplementation implements CancelHandler, Waiter {
    public final CoroutineContext context;
    public Object disposableHandleOrSegment;
    public final AtomicRef state = AtomicFU.atomic(SelectKt.STATE_REG);
    public List clauses = new ArrayList(2);
    public int indexInSegment = -1;
    public Object internalResult = SelectKt.NO_RESULT;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ClauseData {
        public final SuspendLambda block;
        public final Object clauseObject;
        public Object disposableHandleOrSegment;
        public int indexInSegment = -1;
        public final Function3 onCancellationConstructor;
        public final Object param;
        public final Function3 processResFunc;
        public final Function3 regFunc;

        public ClauseData(Object obj, Function3 function3, Function3 function32, Symbol symbol, SuspendLambda suspendLambda, BufferedChannel$$ExternalSyntheticLambda0 bufferedChannel$$ExternalSyntheticLambda0) {
            this.clauseObject = obj;
            this.regFunc = function3;
            this.processResFunc = function32;
            this.param = symbol;
            this.block = suspendLambda;
            this.onCancellationConstructor = bufferedChannel$$ExternalSyntheticLambda0;
        }

        public final void dispose() {
            Object obj = this.disposableHandleOrSegment;
            if (obj instanceof Segment) {
                ((Segment) obj).onCancellation(this.indexInSegment, SelectImplementation.this.context);
                return;
            }
            DisposableHandle disposableHandle = obj instanceof DisposableHandle ? (DisposableHandle) obj : null;
            if (disposableHandle != null) {
                disposableHandle.dispose();
            }
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return SelectImplementation.this.doSelectSuspend(this);
        }
    }

    public SelectImplementation(CoroutineContext coroutineContext) {
        this.context = coroutineContext;
    }

    public final Object complete(ContinuationImpl continuationImpl) {
        ClauseData clauseData = (ClauseData) this.state.value;
        Object obj = this.internalResult;
        List<ClauseData> list = this.clauses;
        if (list != null) {
            for (ClauseData clauseData2 : list) {
                if (clauseData2 != clauseData) {
                    clauseData2.dispose();
                }
            }
            this.state.value = SelectKt.STATE_COMPLETED;
            this.internalResult = SelectKt.NO_RESULT;
            this.clauses = null;
        }
        Object objInvoke = clauseData.processResFunc.invoke(clauseData.clauseObject, clauseData.param, obj);
        Continuation continuation = clauseData.block;
        return clauseData.param == SelectKt.PARAM_CLAUSE_0 ? ((Function1) continuation).invoke(continuationImpl) : ((Function2) continuation).invoke(objInvoke, continuationImpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object doSelectSuspend(kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.selects.SelectImplementation.doSelectSuspend(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final ClauseData findClause(Object obj) {
        List list = this.clauses;
        Object obj2 = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((ClauseData) next).clauseObject == obj) {
                obj2 = next;
                break;
            }
        }
        ClauseData clauseData = (ClauseData) obj2;
        if (clauseData != null) {
            return clauseData;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    @Override // kotlinx.coroutines.CancelHandler
    public final void invoke(Throwable th) {
        Object obj;
        AtomicRef atomicRef = this.state;
        do {
            obj = atomicRef.value;
            if (obj == SelectKt.STATE_COMPLETED) {
                return;
            }
        } while (!AtomicRef.FU.compareAndSet(atomicRef, obj, SelectKt.STATE_CANCELLED));
        List list = this.clauses;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ClauseData) it.next()).dispose();
        }
        this.internalResult = SelectKt.NO_RESULT;
        this.clauses = null;
    }

    @Override // kotlinx.coroutines.Waiter
    public final void invokeOnCancellation(Segment segment, int i) {
        this.disposableHandleOrSegment = segment;
        this.indexInSegment = i;
    }

    public final void register(ClauseData clauseData, boolean z) {
        if (this.state.value instanceof ClauseData) {
            return;
        }
        if (!z) {
            Object obj = clauseData.clauseObject;
            List list = this.clauses;
            list.getClass();
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((ClauseData) it.next()).clauseObject == obj) {
                        throw new IllegalStateException(("Cannot use select clauses on the same object: " + obj).toString());
                    }
                }
            }
        }
        clauseData.regFunc.invoke(clauseData.clauseObject, this, clauseData.param);
        if (this.internalResult != SelectKt.NO_RESULT) {
            this.state.value = clauseData;
            return;
        }
        if (!z) {
            List list2 = this.clauses;
            list2.getClass();
            list2.add(clauseData);
        }
        clauseData.disposableHandleOrSegment = this.disposableHandleOrSegment;
        clauseData.indexInSegment = this.indexInSegment;
        this.disposableHandleOrSegment = null;
        this.indexInSegment = -1;
    }

    public final int trySelectInternal(Object obj, Object obj2) {
        while (true) {
            Object obj3 = this.state.value;
            if (obj3 instanceof CancellableContinuation) {
                ClauseData clauseDataFindClause = findClause(obj);
                if (clauseDataFindClause != null) {
                    Function3 function3 = clauseDataFindClause.onCancellationConstructor;
                    Function3 function32 = function3 != null ? (Function3) function3.invoke(this, clauseDataFindClause.param, obj2) : null;
                    AtomicRef atomicRef = this.state;
                    atomicRef.getClass();
                    if (AtomicRef.FU.compareAndSet(atomicRef, obj3, clauseDataFindClause)) {
                        CancellableContinuation cancellableContinuation = (CancellableContinuation) obj3;
                        this.internalResult = obj2;
                        Symbol symbolTryResume = cancellableContinuation.tryResume(Unit.INSTANCE, function32);
                        if (symbolTryResume == null) {
                            this.internalResult = SelectKt.NO_RESULT;
                            return 2;
                        }
                        cancellableContinuation.completeResume(symbolTryResume);
                        return 0;
                    }
                } else {
                    continue;
                }
            } else {
                if (Intrinsics.areEqual(obj3, SelectKt.STATE_COMPLETED) || (obj3 instanceof ClauseData)) {
                    return 3;
                }
                if (Intrinsics.areEqual(obj3, SelectKt.STATE_CANCELLED)) {
                    return 2;
                }
                if (Intrinsics.areEqual(obj3, SelectKt.STATE_REG)) {
                    AtomicRef atomicRef2 = this.state;
                    List listSingletonList = Collections.singletonList(obj);
                    atomicRef2.getClass();
                    if (AtomicRef.FU.compareAndSet(atomicRef2, obj3, listSingletonList)) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                    }
                    AtomicRef atomicRef3 = this.state;
                    List listPlus = CollectionsKt.plus((Collection) obj3, obj);
                    atomicRef3.getClass();
                    if (AtomicRef.FU.compareAndSet(atomicRef3, obj3, listPlus)) {
                        return 1;
                    }
                }
            }
        }
    }
}
