package com.android.app.displaylib;

import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplaysWithDecorationsRepositoryCompat {
    public CoroutineScope bgApplicationScope;
    public StandaloneCoroutine collectorJob;
    public ConcurrentHashMap displayDecorationListenersWithDispatcher;
    public DisplaysWithDecorationsRepository displayRepository;
    public MutexImpl mutex;

    /* JADX INFO: renamed from: com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat$registerDisplayDecorationListener$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineDispatcher $dispatcher;
        final /* synthetic */ Ref$ObjectRef $initialDisplayIdsForListener;
        final /* synthetic */ DisplayDecorationListener $listener;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$ObjectRef ref$ObjectRef, DisplayDecorationListener displayDecorationListener, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
            super(2, continuation);
            this.$initialDisplayIdsForListener = ref$ObjectRef;
            this.$listener = displayDecorationListener;
            this.$dispatcher = coroutineDispatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DisplaysWithDecorationsRepositoryCompat.this.new AnonymousClass1(this.$initialDisplayIdsForListener, this.$listener, this.$dispatcher, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0064, code lost:
        
            if (r9.lock(r10) == r0) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00b6  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 230
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void registerDisplayDecorationListener(NavigationBarControllerImpl.AnonymousClass2 anonymousClass2, CoroutineDispatcher coroutineDispatcher) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = EmptySet.INSTANCE;
        BuildersKt.launch$default(this.bgApplicationScope, null, null, new AnonymousClass1(ref$ObjectRef, anonymousClass2, coroutineDispatcher, null), 3);
    }
}
