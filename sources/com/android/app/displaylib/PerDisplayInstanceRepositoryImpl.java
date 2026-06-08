package com.android.app.displaylib;

import android.os.Trace;
import android.util.Log;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.display.data.repository.DisplayComponentInstanceProvider;
import com.android.systemui.display.data.repository.PerDisplayRepoDumpHelper;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.DumpableFromToString;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PerDisplayInstanceRepositoryImpl implements PerDisplayRepository {
    public final StateFlow allowedDisplays;
    public final boolean createInstanceEagerly;
    public final String debugName;
    public final DisplayRepository displayRepository;
    public final PerDisplayRepoDumpHelper initCallback;
    public final PerDisplayInstanceProvider instanceProvider;
    public final ConcurrentHashMap perDisplayInstances = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PerDisplayInstanceRepositoryImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            PerDisplayInstanceRepositoryImpl perDisplayInstanceRepositoryImpl = PerDisplayInstanceRepositoryImpl.this;
            this.label = 1;
            PerDisplayRepoDumpHelper perDisplayRepoDumpHelper = perDisplayInstanceRepositoryImpl.initCallback;
            String str = perDisplayInstanceRepositoryImpl.debugName;
            DumpManager dumpManager = perDisplayRepoDumpHelper.dumpManager;
            String strM = AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("PerDisplayRepository-", str);
            DumpableFromToString dumpableFromToString = new DumpableFromToString();
            dumpableFromToString.instance = perDisplayInstanceRepositoryImpl;
            VarHandle.storeStoreFence();
            dumpManager.registerNormalDumpable(strM, dumpableFromToString);
            Object objCollectLatest = FlowKt.collectLatest(perDisplayInstanceRepositoryImpl.allowedDisplays, new PerDisplayInstanceRepositoryImpl$start$2(perDisplayInstanceRepositoryImpl, null), this);
            if (objCollectLatest != coroutineSingletons) {
                objCollectLatest = unit;
            }
            return objCollectLatest == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        PerDisplayInstanceRepositoryImpl create(String str, PerDisplayInstanceProvider perDisplayInstanceProvider, DisplayInstanceLifecycleManager displayInstanceLifecycleManager, boolean z);
    }

    public PerDisplayInstanceRepositoryImpl(String str, PerDisplayInstanceProvider perDisplayInstanceProvider, CoroutineScope coroutineScope, DisplayRepository displayRepository, PerDisplayRepoDumpHelper perDisplayRepoDumpHelper, boolean z) {
        this.debugName = str;
        this.instanceProvider = perDisplayInstanceProvider;
        this.displayRepository = displayRepository;
        this.initCallback = perDisplayRepoDumpHelper;
        this.createInstanceEagerly = z;
        this.allowedDisplays = FlowExtKt.stateInTraced(displayRepository.getDisplayIds(), AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("allowed displays for ", str), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Collections.singleton(0));
        CoroutineTracingKt.launchTraced$default(coroutineScope, TextUndoManager$$ExternalSyntheticOutline0.m(str, "#start"), null, null, new AnonymousClass1(null), 6);
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.android.app.displaylib.PerDisplayRepository
    public final Object get(int i) {
        Object objComputeIfAbsent;
        String str = null;
        if (!this.displayRepository.containsDisplay(i) || this.displayRepository.getDisplay(i) == null) {
            Log.e("PerDisplayInstanceRepo", ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(i, "<", this.debugName, ": Display with id ", " doesn't exist."));
            return null;
        }
        if (!((Set) this.allowedDisplays.getValue()).contains(Integer.valueOf(i))) {
            Log.e("PerDisplayInstanceRepo", ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(i, "<", this.debugName, ": Display with id ", " exists but it's not allowed by lifecycle manager."));
            return null;
        }
        synchronized (this) {
            try {
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                ConcurrentHashMap concurrentHashMap = this.perDisplayInstances;
                Integer numValueOf = Integer.valueOf(i);
                PerDisplayInstanceRepositoryImpl$get$1$instance$1 perDisplayInstanceRepositoryImpl$get$1$instance$1 = new PerDisplayInstanceRepositoryImpl$get$1$instance$1();
                perDisplayInstanceRepositoryImpl$get$1$instance$1.this$0 = this;
                perDisplayInstanceRepositoryImpl$get$1$instance$1.$newlyCreated = ref$BooleanRef;
                VarHandle.storeStoreFence();
                objComputeIfAbsent = concurrentHashMap.computeIfAbsent(numValueOf, perDisplayInstanceRepositoryImpl$get$1$instance$1);
                if (ref$BooleanRef.element && objComputeIfAbsent != null && (this.instanceProvider instanceof DisplayComponentInstanceProvider)) {
                    if (Trace.isTagEnabled(4096L)) {
                        str = "setting up instance of " + this.debugName + " for displayId=" + i;
                    }
                    boolean z = str != null;
                    if (z) {
                        str.getClass();
                        Trace.traceBegin(4096L, str);
                    }
                    try {
                        ((DisplayComponentInstanceProvider) this.instanceProvider).getClass();
                        DisplayComponentInstanceProvider.setupInstance(objComputeIfAbsent);
                        if (z) {
                            Trace.traceEnd(4096L);
                        }
                    } catch (Throwable th) {
                        if (z) {
                            Trace.traceEnd(4096L);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objComputeIfAbsent;
    }

    @Override // com.android.app.displaylib.PerDisplayRepository
    public final String getDebugName() {
        return this.debugName;
    }

    public final String toString() {
        return "PerDisplayInstanceRepositoryImpl(debugName='" + this.debugName + "', instances=" + this.perDisplayInstances + ")";
    }
}
