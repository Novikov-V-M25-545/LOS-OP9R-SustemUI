package com.android.systemui.lifecycle;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.DebugSysProps;
import com.android.app.tracing.coroutines.TraceContextElementKt;
import com.android.app.tracing.coroutines.TraceStorage;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Hydrator extends ExclusiveActivatable {
    public final List children = new ArrayList();
    public final TableLogBuffer tableLogBuffer;
    public final String traceName;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NamedActivatable {
        public AnonymousClass3 activatable;
        public String traceName;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NamedActivatable)) {
                return false;
            }
            NamedActivatable namedActivatable = (NamedActivatable) obj;
            return Intrinsics.areEqual(this.traceName, namedActivatable.traceName) && this.activatable.equals(namedActivatable.activatable);
        }

        public final int hashCode() {
            String str = this.traceName;
            return this.activatable.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public final String toString() {
            return "NamedActivatable(traceName=" + this.traceName + ", activatable=" + this.activatable + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StateDelegateProvider {
        public final Object initialValue;
        public final Flow sourceFlow;

        public StateDelegateProvider(Object obj, Flow flow) {
            this.initialValue = obj;
            this.sourceFlow = flow;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Hydrator$StateDelegateProvider$provideDelegate$1 provideDelegate(KProperty kProperty) {
            ParcelableSnapshotMutableState parcelableSnapshotMutableStateHydratedStateOf = Hydrator.this.hydratedStateOf(((CallableReference) kProperty).getName(), this.initialValue, this.sourceFlow);
            Hydrator$StateDelegateProvider$provideDelegate$1 hydrator$StateDelegateProvider$provideDelegate$1 = new Hydrator$StateDelegateProvider$provideDelegate$1();
            hydrator$StateDelegateProvider$provideDelegate$1.$internalState = parcelableSnapshotMutableStateHydratedStateOf;
            VarHandle.storeStoreFence();
            return hydrator$StateDelegateProvider$provideDelegate$1;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.lifecycle.Hydrator$hydratedStateOf$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends ExclusiveActivatable {
        public final /* synthetic */ ParcelableSnapshotMutableState $mutableState;
        public final /* synthetic */ Flow $source;
        public final /* synthetic */ String $traceName;
        public final /* synthetic */ Hydrator this$0;

        public AnonymousClass3(Flow flow, String str, ParcelableSnapshotMutableState parcelableSnapshotMutableState, Hydrator hydrator) {
            this.$source = flow;
            this.$traceName = str;
            this.$mutableState = parcelableSnapshotMutableState;
            this.this$0 = hydrator;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // com.android.systemui.lifecycle.ExclusiveActivatable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
            /*
                r5 = this;
                boolean r0 = r6 instanceof com.android.systemui.lifecycle.Hydrator$hydratedStateOf$3$onActivated$1
                if (r0 == 0) goto L13
                r0 = r6
                com.android.systemui.lifecycle.Hydrator$hydratedStateOf$3$onActivated$1 r0 = (com.android.systemui.lifecycle.Hydrator$hydratedStateOf$3$onActivated$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L1a
            L13:
                com.android.systemui.lifecycle.Hydrator$hydratedStateOf$3$onActivated$1 r0 = new com.android.systemui.lifecycle.Hydrator$hydratedStateOf$3$onActivated$1
                kotlin.coroutines.jvm.internal.ContinuationImpl r6 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r6
                r0.<init>(r5, r6)
            L1a:
                java.lang.Object r6 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L39
                if (r2 == r4) goto L35
                if (r2 == r3) goto L30
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L30:
                kotlin.KotlinNothingValueException r5 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r6)
                throw r5
            L35:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L5b
            L39:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.lifecycle.Hydrator$hydratedStateOf$3$onActivated$2 r6 = new com.android.systemui.lifecycle.Hydrator$hydratedStateOf$3$onActivated$2
                r6.<init>()
                java.lang.String r2 = r5.$traceName
                r6.$traceName = r2
                androidx.compose.runtime.ParcelableSnapshotMutableState r2 = r5.$mutableState
                r6.$mutableState = r2
                com.android.systemui.lifecycle.Hydrator r2 = r5.this$0
                r6.this$0 = r2
                java.lang.invoke.VarHandle.storeStoreFence()
                r0.label = r4
                kotlinx.coroutines.flow.Flow r5 = r5.$source
                java.lang.Object r5 = r5.collect(r6, r0)
                if (r5 != r1) goto L5b
                return r1
            L5b:
                r0.label = r3
                kotlinx.coroutines.DelayKt.awaitCancellation(r0)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.Hydrator.AnonymousClass3.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.lifecycle.Hydrator$onActivated$1, reason: invalid class name */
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
            Hydrator.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.lifecycle.Hydrator$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int I$0;
        int I$1;
        int I$2;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = Hydrator.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TraceStorage traceStorage;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    throw new KotlinNothingValueException();
                }
                ResultKt.throwOnFailure(obj);
                Hydrator hydrator = Hydrator.this;
                String str = hydrator.traceName;
                if (DebugSysProps.coroutineTracingEnabled && (traceStorage = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                    traceStorage.beginCoroutineTrace(str);
                }
                for (NamedActivatable namedActivatable : hydrator.children) {
                    String str2 = namedActivatable.traceName;
                    if (str2 != null) {
                        CoroutineTracingKt.launchTraced$default(coroutineScope, str2, null, null, new Hydrator$onActivated$2$1$1$1(namedActivatable, null), 6);
                    } else {
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new Hydrator$onActivated$2$1$1$2(namedActivatable, null), 7);
                    }
                }
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.label = 1;
                DelayKt.awaitCancellation(this);
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                return coroutineSingletons;
            } finally {
            }
        }
    }

    public Hydrator(String str, TableLogBuffer tableLogBuffer) {
        this.traceName = str;
        this.tableLogBuffer = tableLogBuffer;
    }

    public final ParcelableSnapshotMutableState hydratedStateOf(String str, Object obj, Flow flow) {
        TableLogBuffer tableLogBuffer;
        if (this._isActive.get()) {
            throw new IllegalStateException("Cannot call hydratedStateOf after Hydrator is already active.");
        }
        ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(obj);
        if (str != null && (tableLogBuffer = this.tableLogBuffer) != null) {
            ((TableLogBufferImpl) tableLogBuffer).logChange(this.traceName, str, obj != null ? obj.toString() : null, true);
        }
        List list = this.children;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(flow, str, parcelableSnapshotMutableStateMutableStateOf$default, this);
        NamedActivatable namedActivatable = new NamedActivatable();
        namedActivatable.traceName = str;
        namedActivatable.activatable = anonymousClass3;
        VarHandle.storeStoreFence();
        list.add(namedActivatable);
        return parcelableSnapshotMutableStateMutableStateOf$default;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.lifecycle.Hydrator.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.lifecycle.Hydrator$onActivated$1 r0 = (com.android.systemui.lifecycle.Hydrator.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.lifecycle.Hydrator$onActivated$1 r0 = new com.android.systemui.lifecycle.Hydrator$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L43
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.lifecycle.Hydrator$onActivated$2 r5 = new com.android.systemui.lifecycle.Hydrator$onActivated$2
            r2 = 0
            r5.<init>(r2)
            r0.label = r3
            java.lang.Object r4 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)
            if (r4 != r1) goto L43
            return r1
        L43:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.Hydrator.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ParcelableSnapshotMutableState hydratedStateOf(String str, StateFlow stateFlow) {
        return hydratedStateOf(str, stateFlow.getValue(), stateFlow);
    }
}
