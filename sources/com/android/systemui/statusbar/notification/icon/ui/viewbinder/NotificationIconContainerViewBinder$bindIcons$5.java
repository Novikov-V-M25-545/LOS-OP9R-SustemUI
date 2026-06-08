package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import androidx.collection.ArrayMap;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconsViewData;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationIconContainerViewBinder$bindIcons$5 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function3 $bindIcon;
    final /* synthetic */ StateFlow $layoutParams;
    final /* synthetic */ String $logTag;
    final /* synthetic */ Function1 $notifyBindingFailures;
    final /* synthetic */ Flow $this_bindIcons;
    final /* synthetic */ NotificationIconContainer $view;
    final /* synthetic */ NotificationIconContainerViewBinder.IconViewStore $viewStore;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationIconContainerViewBinder$bindIcons$5(Flow flow, String str, NotificationIconContainer notificationIconContainer, NotificationIconContainerViewBinder.IconViewStore iconViewStore, Function1 function1, StateFlow stateFlow, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.$this_bindIcons = flow;
        this.$logTag = str;
        this.$view = notificationIconContainer;
        this.$viewStore = iconViewStore;
        this.$notifyBindingFailures = function1;
        this.$layoutParams = stateFlow;
        this.$bindIcon = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationIconContainerViewBinder$bindIcons$5 notificationIconContainerViewBinder$bindIcons$5 = new NotificationIconContainerViewBinder$bindIcons$5(this.$this_bindIcons, this.$logTag, this.$view, this.$viewStore, this.$notifyBindingFailures, this.$layoutParams, this.$bindIcon, continuation);
        notificationIconContainerViewBinder$bindIcons$5.L$0 = obj;
        return notificationIconContainerViewBinder$bindIcons$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationIconContainerViewBinder$bindIcons$5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayMap arrayMap = new ArrayMap(null);
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = new NotificationIconsViewData((List) null, 0, 7);
            Flow flow = this.$this_bindIcons;
            String str = this.$logTag;
            NotificationIconContainerViewBinder$bindIcons$5$$ExternalSyntheticLambda0 notificationIconContainerViewBinder$bindIcons$5$$ExternalSyntheticLambda0 = new NotificationIconContainerViewBinder$bindIcons$5$$ExternalSyntheticLambda0();
            notificationIconContainerViewBinder$bindIcons$5$$ExternalSyntheticLambda0.f$0 = str;
            VarHandle.storeStoreFence();
            NotificationIconContainer notificationIconContainer = this.$view;
            NotificationIconContainerViewBinder.IconViewStore iconViewStore = this.$viewStore;
            Function1 function1 = this.$notifyBindingFailures;
            StateFlow stateFlow = this.$layoutParams;
            Function3 function3 = this.$bindIcon;
            Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, notificationIconContainerViewBinder$bindIcons$5$$ExternalSyntheticLambda0);
            NotificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1 notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1 = new NotificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1();
            notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$lazyTag = lazy;
            notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$prevIcons$inlined = ref$ObjectRef;
            notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$view$inlined = notificationIconContainer;
            notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$boundViewsByNotifKey$inlined = arrayMap;
            notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$failedBindings$inlined = linkedHashSet;
            notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$viewStore$inlined = iconViewStore;
            notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$notifyBindingFailures$inlined = function1;
            notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$layoutParams$inlined = stateFlow;
            notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$$this$coroutineScope$inlined = coroutineScope;
            notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$logTag$inlined = str;
            notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1.$bindIcon$inlined = function3;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.L$6 = null;
            this.I$0 = 0;
            this.label = 1;
            if (flow.collect(notificationIconContainerViewBinder$bindIcons$5$invokeSuspend$$inlined$collectTracingEach$1, this) == coroutineSingletons) {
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
