package com.android.systemui.statusbar.notification.shelf.ui.viewbinder;

import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.notification.shelf.ui.viewmodel.NotificationShelfViewModel;
import com.android.systemui.statusbar.notification.shelf.ui.viewmodel.NotificationShelfViewModel$special$$inlined$map$1$2;
import java.lang.invoke.VarHandle;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationShelfViewBinder$bind$2$1$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ NotificationShelf $this_apply;
    final /* synthetic */ NotificationShelfViewModel $viewModel;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder$bind$2$1$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements FlowCollector, FunctionAdapter {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ NotificationShelf $tmp0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            int i = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (i) {
                case 0:
                    this.$tmp0.mCanModifyColorOfNotifications = ((Boolean) obj).booleanValue();
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    break;
                case 1:
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    NotificationShelf notificationShelf = this.$tmp0;
                    notificationShelf.mCanInteract = zBooleanValue;
                    notificationShelf.updateInteractiveness();
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    break;
                default:
                    boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                    NotificationShelf notificationShelf2 = this.$tmp0;
                    boolean zUsesTransparentBackground = notificationShelf2.usesTransparentBackground();
                    notificationShelf2.mIsBlurSupported = zBooleanValue2;
                    if (zUsesTransparentBackground != notificationShelf2.usesTransparentBackground()) {
                        notificationShelf2.updateBackgroundTint();
                    }
                    CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    break;
            }
            return unit;
        }

        public final boolean equals(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                        break;
                    }
                    break;
                case 1:
                    if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                        break;
                    }
                    break;
                default:
                    if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                        break;
                    }
                    break;
            }
            return getFunctionDelegate().equals(((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            switch (this.$r8$classId) {
                case 0:
                    return new AdaptedFunctionReference(2, this.$tmp0, NotificationShelf.class, "setCanModifyColorOfNotifications", "setCanModifyColorOfNotifications(Z)V", 4);
                case 1:
                    return new AdaptedFunctionReference(2, this.$tmp0, NotificationShelf.class, "setCanInteract", "setCanInteract(Z)V", 4);
                default:
                    return new AdaptedFunctionReference(2, this.$tmp0, NotificationShelf.class, "setIsBlurSupported", "setIsBlurSupported(Z)V", 4);
            }
        }

        public final int hashCode() {
            switch (this.$r8$classId) {
            }
            return getFunctionDelegate().hashCode();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationShelfViewBinder$bind$2$1$2(NotificationShelfViewModel notificationShelfViewModel, NotificationShelf notificationShelf, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = notificationShelfViewModel;
        this.$this_apply = notificationShelf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationShelfViewBinder$bind$2$1$2(this.$viewModel, this.$this_apply, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationShelfViewBinder$bind$2$1$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1IsShelfStatic = this.$viewModel.interactor.isShelfStatic();
        NotificationShelf notificationShelf = this.$this_apply;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$tmp0 = notificationShelf;
        VarHandle.storeStoreFence();
        this.label = 1;
        NotificationShelfViewModel$special$$inlined$map$1$2 notificationShelfViewModel$special$$inlined$map$1$2 = new NotificationShelfViewModel$special$$inlined$map$1$2();
        notificationShelfViewModel$special$$inlined$map$1$2.$this_unsafeFlow = anonymousClass1;
        VarHandle.storeStoreFence();
        Object objCollect = flowKt__ZipKt$combine$$inlined$unsafeFlow$1IsShelfStatic.collect(notificationShelfViewModel$special$$inlined$map$1$2, this);
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        return objCollect == coroutineSingletons ? coroutineSingletons : unit;
    }
}
