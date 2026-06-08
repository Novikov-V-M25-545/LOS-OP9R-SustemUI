package com.android.systemui.statusbar.notification.footer.ui.viewbinder;

import android.content.Intent;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.footer.ui.view.FooterView;
import com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder$bind$2;
import com.android.systemui.statusbar.notification.footer.ui.viewmodel.FooterViewModel;
import com.android.systemui.statusbar.notification.footer.ui.viewmodel.FooterViewModel$special$$inlined$map$1;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class FooterViewBinder$bindHistoryButton$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ FooterView $footer;
    final /* synthetic */ NotificationActivityStarter $notificationActivityStarter;
    final /* synthetic */ FooterViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder$bindHistoryButton$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ FooterView $footer;
        final /* synthetic */ FooterViewModel $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FooterView footerView, FooterViewModel footerViewModel, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = footerViewModel;
            this.$footer = footerView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$footer, this.$viewModel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            FooterViewModel$special$$inlined$map$1 footerViewModel$special$$inlined$map$1 = this.$viewModel.historyButtonVisible;
            FooterView footerView = this.$footer;
            FooterViewBinder$bind$2.AnonymousClass6.AnonymousClass1 anonymousClass1 = new FooterViewBinder$bind$2.AnonymousClass6.AnonymousClass1(3);
            anonymousClass1.$footer = footerView;
            VarHandle.storeStoreFence();
            this.label = 1;
            footerViewModel$special$$inlined$map$1.collect(anonymousClass1, this);
            return coroutineSingletons;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FooterViewBinder$bindHistoryButton$2(NotificationActivityStarter notificationActivityStarter, FooterView footerView, FooterViewModel footerViewModel, Continuation continuation) {
        super(2, continuation);
        this.$footer = footerView;
        this.$notificationActivityStarter = notificationActivityStarter;
        this.$viewModel = footerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FooterViewBinder$bindHistoryButton$2 footerViewBinder$bindHistoryButton$2 = new FooterViewBinder$bindHistoryButton$2(this.$notificationActivityStarter, this.$footer, this.$viewModel, continuation);
        footerViewBinder$bindHistoryButton$2.L$0 = obj;
        return footerViewBinder$bindHistoryButton$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FooterViewBinder$bindHistoryButton$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        NotificationActivityStarter.SettingsIntent settingsIntent = new NotificationActivityStarter.SettingsIntent(new Intent("android.settings.NOTIFICATION_HISTORY"), Collections.singletonList(new Intent("android.settings.NOTIFICATION_SETTINGS")), new Integer(30));
        NotificationActivityStarter notificationActivityStarter = this.$notificationActivityStarter;
        FooterViewBinder$bindHistoryButton$2$$ExternalSyntheticLambda0 footerViewBinder$bindHistoryButton$2$$ExternalSyntheticLambda0 = new FooterViewBinder$bindHistoryButton$2$$ExternalSyntheticLambda0(0);
        footerViewBinder$bindHistoryButton$2$$ExternalSyntheticLambda0.f$0 = notificationActivityStarter;
        footerViewBinder$bindHistoryButton$2$$ExternalSyntheticLambda0.f$1 = settingsIntent;
        VarHandle.storeStoreFence();
        FooterView footerView = this.$footer;
        footerView.mHistoryButton.setOnClickListener(new FooterViewBinder$sam$android_view_View_OnClickListener$0(footerViewBinder$bindHistoryButton$2$$ExternalSyntheticLambda0));
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$footer, this.$viewModel, null), 7);
    }
}
