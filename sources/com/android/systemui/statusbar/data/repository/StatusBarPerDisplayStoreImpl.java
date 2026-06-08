package com.android.systemui.statusbar.data.repository;

import android.util.Log;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.display.data.repository.PerDisplayStore;
import com.android.systemui.util.kotlin.FlowKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarPerDisplayStoreImpl implements PerDisplayStore, CoreStartable {
    public final CoroutineScope backgroundApplicationScope;
    public final DisplayRepositoryImpl displayRepository;
    public DisplayRepositoryImpl displayRepository$1;
    public ConcurrentHashMap perDisplayInstances = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03501 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                C03501 c03501 = new C03501(3, (Continuation) obj3);
                c03501.L$0 = (Set) obj;
                c03501.L$1 = (Set) obj2;
                return c03501.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Set set = (Set) this.L$0;
                Set set2 = (Set) this.L$1;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return SetsKt.minus(set, (Iterable) set2);
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl$start$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ StatusBarPerDisplayStoreImpl this$0;

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(java.util.Set r11, kotlin.coroutines.Continuation r12) {
                /*
                    r10 = this;
                    boolean r0 = r12 instanceof com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl$start$1$2$emit$1
                    if (r0 == 0) goto L13
                    r0 = r12
                    com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl$start$1$2$emit$1 r0 = (com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl$start$1$2$emit$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl$start$1$2$emit$1 r0 = new com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl$start$1$2$emit$1
                    r0.<init>(r10, r12)
                L18:
                    java.lang.Object r12 = r0.result
                    kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r2 = r0.label
                    r3 = 1
                    r4 = 0
                    if (r2 == 0) goto L42
                    if (r2 != r3) goto L3a
                    int r10 = r0.I$0
                    java.lang.Object r11 = r0.L$3
                    java.util.Iterator r11 = (java.util.Iterator) r11
                    java.lang.Object r2 = r0.L$2
                    com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl r2 = (com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl) r2
                    java.lang.Object r5 = r0.L$1
                    java.lang.Iterable r5 = (java.lang.Iterable) r5
                    java.lang.Object r5 = r0.L$0
                    java.util.Set r5 = (java.util.Set) r5
                    kotlin.ResultKt.throwOnFailure(r12)
                    goto L4f
                L3a:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L42:
                    kotlin.ResultKt.throwOnFailure(r12)
                    java.lang.Iterable r11 = (java.lang.Iterable) r11
                    com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl r10 = r10.this$0
                    java.util.Iterator r11 = r11.iterator()
                    r2 = r10
                    r10 = r4
                L4f:
                    boolean r12 = r11.hasNext()
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    if (r12 == 0) goto Lb0
                    java.lang.Object r12 = r11.next()
                    java.lang.Number r12 = (java.lang.Number) r12
                    int r12 = r12.intValue()
                    java.util.concurrent.ConcurrentHashMap r6 = r2.perDisplayInstances
                    java.lang.Integer r7 = new java.lang.Integer
                    r7.<init>(r12)
                    java.lang.Object r6 = r6.remove(r7)
                    if (r6 == 0) goto L4f
                    java.lang.Class r7 = r2.getInstanceClass()
                    java.lang.String r7 = r7.getSimpleName()
                    java.lang.StringBuilder r8 = new java.lang.StringBuilder
                    java.lang.String r9 = "<"
                    r8.<init>(r9)
                    r8.append(r7)
                    java.lang.String r7 = "> removing instance created for displayId="
                    r8.append(r7)
                    r8.append(r12)
                    java.lang.String r7 = r8.toString()
                    java.lang.String r8 = "PerDisplayStore"
                    android.util.Log.d(r8, r7)
                    r7 = 0
                    r0.L$0 = r7
                    r0.L$1 = r7
                    r0.L$2 = r2
                    r0.L$3 = r11
                    r0.L$4 = r7
                    r0.L$5 = r7
                    r0.L$6 = r7
                    r0.I$0 = r10
                    r0.I$1 = r12
                    r0.I$2 = r4
                    r0.I$3 = r4
                    r0.label = r3
                    r2.onDisplayRemovalAction(r6)
                    if (r5 != r1) goto L4f
                    return r1
                Lb0:
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl.AnonymousClass1.AnonymousClass2.emit(java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StatusBarPerDisplayStoreImpl.this.new AnonymousClass1(continuation);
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
                SafeFlow safeFlowPairwiseBy = FlowKt.pairwiseBy(StatusBarPerDisplayStoreImpl.this.displayRepository.$$delegate_1.getDisplayIdsWithSystemDecorations(), new C03501(3, null));
                StatusBarPerDisplayStoreImpl statusBarPerDisplayStoreImpl = StatusBarPerDisplayStoreImpl.this;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = statusBarPerDisplayStoreImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (safeFlowPairwiseBy.collect(anonymousClass2, this) == coroutineSingletons) {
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

    public StatusBarPerDisplayStoreImpl(CoroutineScope coroutineScope, DisplayRepositoryImpl displayRepositoryImpl) {
        this.displayRepository$1 = displayRepositoryImpl;
        this.backgroundApplicationScope = coroutineScope;
        this.displayRepository = displayRepositoryImpl;
    }

    public abstract Object createInstanceForDisplay(int i);

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(this.perDisplayInstances);
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStore
    public final Object forDisplay(int i) {
        if (!this.displayRepository$1.displayRepositoryFromLib.containsDisplay(i)) {
            Log.e("PerDisplayStore", ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(i, "<", getInstanceClass().getSimpleName(), ">: Display with id ", " doesn't exist."));
            return null;
        }
        synchronized (this.perDisplayInstances) {
            try {
                Object obj = this.perDisplayInstances.get(Integer.valueOf(i));
                if (obj != null) {
                    return obj;
                }
                Object objCreateInstanceForDisplay = createInstanceForDisplay(i);
                if (objCreateInstanceForDisplay == null) {
                    Log.e("PerDisplayStore", "<" + getInstanceClass().getSimpleName() + "> returning null because createInstanceForDisplay(" + i + ") returned null.");
                } else {
                    Log.d("PerDisplayStore", "<" + getInstanceClass().getSimpleName() + "> new instance created for displayId=" + i);
                    this.perDisplayInstances.put(Integer.valueOf(i), objCreateInstanceForDisplay);
                }
                return objCreateInstanceForDisplay;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStore
    public final Object getDefaultDisplay() {
        Object objForDisplay = forDisplay(0);
        objForDisplay.getClass();
        return objForDisplay;
    }

    public abstract Class getInstanceClass();

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.backgroundApplicationScope, ContentInViewNode$Request$$ExternalSyntheticOutline0.m("StatusBarPerDisplayStore#<", getInstanceClass().getSimpleName(), ">start"), null, null, new AnonymousClass1(null), 6);
    }

    public void onDisplayRemovalAction(Object obj) {
    }
}
