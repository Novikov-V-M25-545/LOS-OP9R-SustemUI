package com.android.wm.shell.desktopmode;

import com.android.wm.shell.desktopmode.DesktopModeVisualIndicator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VisualIndicatorUpdateScheduler$schedule$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ DesktopModeVisualIndicator.IndicatorType $indicatorType;
    final /* synthetic */ DesktopModeVisualIndicator $visualIndicator;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VisualIndicatorUpdateScheduler this$0;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.VisualIndicatorUpdateScheduler$schedule$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ DesktopModeVisualIndicator.IndicatorType $indicatorType;
        final /* synthetic */ DesktopModeVisualIndicator $visualIndicator;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DesktopModeVisualIndicator desktopModeVisualIndicator, DesktopModeVisualIndicator.IndicatorType indicatorType, Continuation continuation) {
            super(2, continuation);
            this.$visualIndicator = desktopModeVisualIndicator;
            this.$indicatorType = indicatorType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$visualIndicator, this.$indicatorType, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DesktopModeVisualIndicator desktopModeVisualIndicator;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean zIsActive = CoroutineScopeKt.isActive(coroutineScope);
            Unit unit = Unit.INSTANCE;
            if (zIsActive && (desktopModeVisualIndicator = this.$visualIndicator) != null) {
                desktopModeVisualIndicator.updateIndicatorWithType(this.$indicatorType);
            }
            return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualIndicatorUpdateScheduler$schedule$1(VisualIndicatorUpdateScheduler visualIndicatorUpdateScheduler, DesktopModeVisualIndicator desktopModeVisualIndicator, DesktopModeVisualIndicator.IndicatorType indicatorType, Continuation continuation) {
        super(2, continuation);
        this.this$0 = visualIndicatorUpdateScheduler;
        this.$visualIndicator = desktopModeVisualIndicator;
        this.$indicatorType = indicatorType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VisualIndicatorUpdateScheduler$schedule$1 visualIndicatorUpdateScheduler$schedule$1 = new VisualIndicatorUpdateScheduler$schedule$1(this.this$0, this.$visualIndicator, this.$indicatorType, continuation);
        visualIndicatorUpdateScheduler$schedule$1.L$0 = obj;
        return visualIndicatorUpdateScheduler$schedule$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VisualIndicatorUpdateScheduler$schedule$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                this.L$0 = null;
                this.label = 1;
                if (DelayKt.delay(800L, this) != coroutineSingletons) {
                }
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        HandlerContext handlerContext = this.this$0.mainDispatcher;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$visualIndicator, this.$indicatorType, null);
        this.L$0 = null;
        this.label = 2;
        return BuildersKt.withContext(handlerContext, anonymousClass1, this) == coroutineSingletons ? coroutineSingletons : unit;
    }
}
