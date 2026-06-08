package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationIconContainerViewBinder$bindIcons$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function3 $bindIcon;
    final /* synthetic */ ConfigurationState $configuration;
    final /* synthetic */ String $logTag;
    final /* synthetic */ Function1 $notifyBindingFailures;
    final /* synthetic */ SystemBarUtilsState $systemBarUtilsState;
    final /* synthetic */ Flow $this_bindIcons;
    final /* synthetic */ NotificationIconContainer $view;
    final /* synthetic */ NotificationIconContainerViewBinder.IconViewStore $viewStore;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationIconContainerViewBinder$bindIcons$3(ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, Flow flow, String str, NotificationIconContainer notificationIconContainer, Function1 function1, NotificationIconContainerViewBinder.IconViewStore iconViewStore, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.$configuration = configurationState;
        this.$systemBarUtilsState = systemBarUtilsState;
        this.$this_bindIcons = flow;
        this.$logTag = str;
        this.$view = notificationIconContainer;
        this.$notifyBindingFailures = function1;
        this.$viewStore = iconViewStore;
        this.$bindIcon = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationIconContainerViewBinder$bindIcons$3 notificationIconContainerViewBinder$bindIcons$3 = new NotificationIconContainerViewBinder$bindIcons$3(this.$configuration, this.$systemBarUtilsState, this.$this_bindIcons, this.$logTag, this.$view, this.$notifyBindingFailures, this.$viewStore, this.$bindIcon, continuation);
        notificationIconContainerViewBinder$bindIcons$3.L$0 = obj;
        return notificationIconContainerViewBinder$bindIcons$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationIconContainerViewBinder$bindIcons$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a0, code lost:
    
        if (r0 == r2) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bindIcons$3, kotlin.coroutines.Continuation, kotlin.coroutines.jvm.internal.ContinuationImpl] */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Throwable {
        /*
            r18 = this;
            r1 = r18
            java.lang.Object r0 = r1.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 0
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            r6 = 2
            r7 = 1
            r8 = 0
            if (r3 == 0) goto L40
            if (r3 == r7) goto L32
            if (r3 != r6) goto L2a
            java.lang.Object r0 = r1.L$3
            kotlinx.coroutines.flow.StateFlow r0 = (kotlinx.coroutines.flow.StateFlow) r0
            java.lang.Object r0 = r1.L$2
            kotlinx.coroutines.flow.Flow r0 = (kotlinx.coroutines.flow.Flow) r0
            java.lang.Object r0 = r1.L$1
            kotlinx.coroutines.flow.Flow r0 = (kotlinx.coroutines.flow.Flow) r0
            kotlin.ResultKt.throwOnFailure(r19)     // Catch: java.lang.Throwable -> L27
            goto La3
        L27:
            r0 = move-exception
            goto Lb5
        L2a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L32:
            java.lang.Object r0 = r1.L$2
            kotlinx.coroutines.flow.Flow r0 = (kotlinx.coroutines.flow.Flow) r0
            java.lang.Object r0 = r1.L$1
            kotlinx.coroutines.flow.Flow r0 = (kotlinx.coroutines.flow.Flow) r0
            kotlin.ResultKt.throwOnFailure(r19)
            r0 = r19
            goto L76
        L40:
            kotlin.ResultKt.throwOnFailure(r19)
            com.android.systemui.common.ui.ConfigurationState r3 = r1.$configuration
            r9 = 17105797(0x1050385, float:2.4430767E-38)
            com.android.systemui.common.ui.ConfigurationStateImpl r3 = (com.android.systemui.common.ui.ConfigurationStateImpl) r3
            com.android.systemui.common.ui.ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1 r3 = r3.getDimensionPixelSize(r9)
            com.android.systemui.common.ui.ConfigurationState r9 = r1.$configuration
            r10 = 2131168207(0x7f070bcf, float:1.795071E38)
            com.android.systemui.common.ui.ConfigurationStateImpl r9 = (com.android.systemui.common.ui.ConfigurationStateImpl) r9
            com.android.systemui.common.ui.ConfigurationStateImpl$getDimensionPixelSize$$inlined$map$1 r9 = r9.getDimensionPixelSize(r10)
            com.android.systemui.statusbar.ui.SystemBarUtilsState r10 = r1.$systemBarUtilsState
            kotlinx.coroutines.flow.Flow r10 = r10.statusBarHeight
            com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bindIcons$3$layoutParams$1 r11 = new com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bindIcons$3$layoutParams$1
            r12 = 4
            r11.<init>(r12, r8)
            kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 r3 = kotlinx.coroutines.flow.FlowKt.combine(r3, r9, r10, r11)
            r1.L$0 = r8
            r1.L$1 = r8
            r1.L$2 = r8
            r1.label = r7
            java.lang.Object r0 = kotlinx.coroutines.flow.FlowKt.stateIn(r3, r0, r1)
            if (r0 != r2) goto L76
            goto La2
        L76:
            r15 = r0
            kotlinx.coroutines.flow.StateFlow r15 = (kotlinx.coroutines.flow.StateFlow) r15
            kotlinx.coroutines.flow.Flow r10 = r1.$this_bindIcons     // Catch: java.lang.Throwable -> L27
            java.lang.String r11 = r1.$logTag     // Catch: java.lang.Throwable -> L27
            com.android.systemui.statusbar.phone.NotificationIconContainer r12 = r1.$view     // Catch: java.lang.Throwable -> L27
            kotlin.jvm.functions.Function1 r14 = r1.$notifyBindingFailures     // Catch: java.lang.Throwable -> L27
            com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$IconViewStore r13 = r1.$viewStore     // Catch: java.lang.Throwable -> L27
            kotlin.jvm.functions.Function3 r0 = r1.$bindIcon     // Catch: java.lang.Throwable -> L27
            r1.L$0 = r8     // Catch: java.lang.Throwable -> L27
            r1.L$1 = r8     // Catch: java.lang.Throwable -> L27
            r1.L$2 = r8     // Catch: java.lang.Throwable -> L27
            r1.L$3 = r8     // Catch: java.lang.Throwable -> L27
            r1.label = r6     // Catch: java.lang.Throwable -> L27
            com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bindIcons$5 r9 = new com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bindIcons$5     // Catch: java.lang.Throwable -> L27
            r17 = 0
            r16 = r0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L27
            java.lang.Object r0 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r1, r9)     // Catch: java.lang.Throwable -> L27
            if (r0 != r2) goto L9f
            goto La0
        L9f:
            r0 = r5
        La0:
            if (r0 != r2) goto La3
        La2:
            return r2
        La3:
            com.android.systemui.statusbar.phone.NotificationIconContainer r0 = r1.$view
            boolean r1 = r0.mAnimationsEnabled
            boolean r2 = r0.mChangingViewPositions
            r0.mAnimationsEnabled = r4
            r0.mChangingViewPositions = r7
            r0.removeAllViews()
            r0.mChangingViewPositions = r2
            r0.mAnimationsEnabled = r1
            return r5
        Lb5:
            com.android.systemui.statusbar.phone.NotificationIconContainer r1 = r1.$view
            boolean r2 = r1.mAnimationsEnabled
            boolean r3 = r1.mChangingViewPositions
            r1.mAnimationsEnabled = r4
            r1.mChangingViewPositions = r7
            r1.removeAllViews()
            r1.mChangingViewPositions = r3
            r1.mAnimationsEnabled = r2
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bindIcons$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
