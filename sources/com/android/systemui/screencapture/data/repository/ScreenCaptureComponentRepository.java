package com.android.systemui.screencapture.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractList;
import kotlin.collections.AbstractList.IteratorImpl;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureComponentRepository {
    public final Map components;

    /* JADX INFO: renamed from: com.android.systemui.screencapture.data.repository.ScreenCaptureComponentRepository$update$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ScreenCaptureComponentRepository.this.update(null, null, this);
        }
    }

    public ScreenCaptureComponentRepository() {
        List list = ScreenCaptureType.$ENTRIES;
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity < 16 ? 16 : iMapCapacity);
        AbstractList abstractList = (AbstractList) list;
        abstractList.getClass();
        AbstractList.IteratorImpl iteratorImpl = abstractList.new IteratorImpl();
        while (iteratorImpl.hasNext()) {
            Object next = iteratorImpl.next();
            MutexImpl mutexImplMutex = MutexKt.Mutex(false);
            StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
            ComponentContext componentContext = new ComponentContext();
            componentContext.mutex = mutexImplMutex;
            componentContext.state = stateFlowImplMutableStateFlow;
            VarHandle.storeStoreFence();
            linkedHashMap.put(next, componentContext);
        }
        this.components = linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object update(com.android.systemui.screencapture.common.shared.model.ScreenCaptureType r6, kotlin.jvm.functions.Function1 r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.screencapture.data.repository.ScreenCaptureComponentRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.screencapture.data.repository.ScreenCaptureComponentRepository$update$1 r0 = (com.android.systemui.screencapture.data.repository.ScreenCaptureComponentRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.data.repository.ScreenCaptureComponentRepository$update$1 r0 = new com.android.systemui.screencapture.data.repository.ScreenCaptureComponentRepository$update$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r5 = r0.L$4
            com.android.systemui.screencapture.data.repository.ScreenCaptureComponentRepository$update$1 r5 = (com.android.systemui.screencapture.data.repository.ScreenCaptureComponentRepository.AnonymousClass1) r5
            java.lang.Object r5 = r0.L$3
            kotlinx.coroutines.sync.Mutex r5 = (kotlinx.coroutines.sync.Mutex) r5
            java.lang.Object r6 = r0.L$2
            com.android.systemui.screencapture.data.repository.ComponentContext r6 = (com.android.systemui.screencapture.data.repository.ComponentContext) r6
            java.lang.Object r7 = r0.L$1
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r0 = r0.L$0
            com.android.systemui.screencapture.common.shared.model.ScreenCaptureType r0 = (com.android.systemui.screencapture.common.shared.model.ScreenCaptureType) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6a
        L3c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L44:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.Map r5 = r5.components
            java.lang.Object r5 = kotlin.collections.MapsKt.getValue(r5, r6)
            r6 = r5
            com.android.systemui.screencapture.data.repository.ComponentContext r6 = (com.android.systemui.screencapture.data.repository.ComponentContext) r6
            kotlinx.coroutines.sync.MutexImpl r5 = r6.mutex
            r0.L$0 = r4
            r0.L$1 = r7
            r0.L$2 = r6
            r0.L$3 = r5
            r0.L$4 = r4
            r8 = 0
            r0.I$0 = r8
            r0.I$1 = r8
            r0.label = r3
            java.lang.Object r8 = r5.lock(r0)
            if (r8 != r1) goto L6a
            return r1
        L6a:
            kotlinx.coroutines.flow.StateFlowImpl r6 = r6.state     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r8 = r6.getValue()     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r7 = r7.invoke(r8)     // Catch: java.lang.Throwable -> L7d
            r6.setValue(r7)     // Catch: java.lang.Throwable -> L7d
            r5.unlock(r4)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L7d:
            r6 = move-exception
            r5.unlock(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.data.repository.ScreenCaptureComponentRepository.update(com.android.systemui.screencapture.common.shared.model.ScreenCaptureType, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
