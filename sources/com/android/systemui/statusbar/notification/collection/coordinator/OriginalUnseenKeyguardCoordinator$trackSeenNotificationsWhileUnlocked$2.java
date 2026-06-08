package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.statusbar.StatusBarStateControllerExtKt;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerExtKt;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import java.lang.invoke.VarHandle;
import java.util.stream.Stream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class OriginalUnseenKeyguardCoordinator$trackSeenNotificationsWhileUnlocked$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OriginalUnseenKeyguardCoordinator this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$trackSeenNotificationsWhileUnlocked$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ OriginalUnseenKeyguardCoordinator this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator, Continuation continuation) {
            super(2, continuation);
            this.this$0 = originalUnseenKeyguardCoordinator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
            OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator = this.this$0;
            this.label = 1;
            Object objCollectLatest = FlowKt.collectLatest(StatusBarStateControllerExtKt.getExpansionChanges(originalUnseenKeyguardCoordinator.statusBarStateController), new OriginalUnseenKeyguardCoordinator$clearUnseenNotificationsWhenShadeIsExpanded$2(originalUnseenKeyguardCoordinator, null), this);
            if (objCollectLatest != coroutineSingletons) {
                objCollectLatest = unit;
            }
            return objCollectLatest == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.OriginalUnseenKeyguardCoordinator$trackSeenNotificationsWhileUnlocked$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ OriginalUnseenKeyguardCoordinator this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator, Continuation continuation) {
            super(2, continuation);
            this.this$0 = originalUnseenKeyguardCoordinator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator = this.this$0;
            this.label = 1;
            HeadsUpManager headsUpManager = originalUnseenKeyguardCoordinator.headsUpManager;
            Stream streamFilter = ((HeadsUpManagerImpl) headsUpManager).getAllEntries().filter(OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$2.INSTANCE);
            OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$3 originalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$3 = new OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$3();
            originalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$3.this$0 = originalUnseenKeyguardCoordinator;
            VarHandle.storeStoreFence();
            streamFilter.forEach(originalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$3);
            Flow headsUpEvents = HeadsUpManagerExtKt.getHeadsUpEvents(headsUpManager);
            OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$4 originalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$4 = new OriginalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$4();
            originalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$4.this$0 = originalUnseenKeyguardCoordinator;
            VarHandle.storeStoreFence();
            Object objCollect = headsUpEvents.collect(originalUnseenKeyguardCoordinator$markHeadsUpNotificationsAsSeen$4, this);
            if (objCollect != coroutineSingletons) {
                objCollect = unit;
            }
            return objCollect == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OriginalUnseenKeyguardCoordinator$trackSeenNotificationsWhileUnlocked$2(OriginalUnseenKeyguardCoordinator originalUnseenKeyguardCoordinator, Continuation continuation) {
        super(2, continuation);
        this.this$0 = originalUnseenKeyguardCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OriginalUnseenKeyguardCoordinator$trackSeenNotificationsWhileUnlocked$2 originalUnseenKeyguardCoordinator$trackSeenNotificationsWhileUnlocked$2 = new OriginalUnseenKeyguardCoordinator$trackSeenNotificationsWhileUnlocked$2(this.this$0, continuation);
        originalUnseenKeyguardCoordinator$trackSeenNotificationsWhileUnlocked$2.L$0 = obj;
        return originalUnseenKeyguardCoordinator$trackSeenNotificationsWhileUnlocked$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OriginalUnseenKeyguardCoordinator$trackSeenNotificationsWhileUnlocked$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.this$0, null), 7);
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.this$0, null), 7);
    }
}
