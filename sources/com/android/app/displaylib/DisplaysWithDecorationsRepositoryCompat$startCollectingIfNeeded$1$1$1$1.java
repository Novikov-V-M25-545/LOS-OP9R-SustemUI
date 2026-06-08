package com.android.app.displaylib;

import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ DisplayDecorationListener $listener;
    final /* synthetic */ Set $newDisplaysWithDecorations;
    final /* synthetic */ Set $removedDisplays;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$1$1(Set set, Set set2, DisplayDecorationListener displayDecorationListener, Continuation continuation) {
        super(2, continuation);
        this.$newDisplaysWithDecorations = set;
        this.$removedDisplays = set2;
        this.$listener = displayDecorationListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$1$1(this.$newDisplaysWithDecorations, this.$removedDisplays, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$1$1 displaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$1$1 = (DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        displaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Set set = this.$newDisplaysWithDecorations;
        DisplayDecorationListener displayDecorationListener = this.$listener;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((NavigationBarControllerImpl.AnonymousClass2) displayDecorationListener).onDisplayAddSystemDecorations(((Number) it.next()).intValue());
        }
        Set set2 = this.$removedDisplays;
        DisplayDecorationListener displayDecorationListener2 = this.$listener;
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Number) it2.next()).intValue();
            NavigationBarControllerImpl navigationBarControllerImpl = ((NavigationBarControllerImpl.AnonymousClass2) displayDecorationListener2).this$0;
            navigationBarControllerImpl.removeNavigationBar(iIntValue);
            navigationBarControllerImpl.mHasNavBarOrTaskbar.delete(iIntValue);
        }
        return Unit.INSTANCE;
    }
}
