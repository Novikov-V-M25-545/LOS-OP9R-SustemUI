package com.android.systemui.bouncer.ui.binder;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor;
import com.android.systemui.bouncer.shared.model.BouncerMessageModel;
import com.android.systemui.bouncer.shared.model.Message;
import com.android.systemui.bouncer.ui.BouncerMessageView;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.BouncerLogger;
import com.android.systemui.log.BouncerLogger$$ExternalSyntheticLambda0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerMessageViewBinder {
    public static final BouncerMessageViewBinder INSTANCE = null;

    /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.BouncerMessageViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ BouncerLogger $bouncerLogger;
        final /* synthetic */ KeyguardMessageAreaController.Factory $factory;
        final /* synthetic */ BouncerMessageInteractor $interactor;
        final /* synthetic */ BouncerMessageView $view;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.BouncerMessageViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C00801 extends SuspendLambda implements Function2 {
            final /* synthetic */ BouncerLogger $bouncerLogger;
            final /* synthetic */ BouncerMessageInteractor $interactor;
            final /* synthetic */ BouncerMessageView $view;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.BouncerMessageViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C00811 extends SuspendLambda implements Function2 {
                final /* synthetic */ BouncerLogger $bouncerLogger;
                final /* synthetic */ BouncerMessageInteractor $interactor;
                final /* synthetic */ BouncerMessageView $view;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.BouncerMessageViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C00821 implements FlowCollector {
                    public /* synthetic */ BouncerLogger $bouncerLogger;
                    public /* synthetic */ BouncerMessageView $view;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        Message message;
                        Message message2;
                        Integer num;
                        Message message3;
                        Message message4;
                        Integer num2;
                        BouncerMessageModel bouncerMessageModel = (BouncerMessageModel) obj;
                        BouncerMessageView bouncerMessageView = this.$view;
                        LogBuffer logBuffer = this.$bouncerLogger.buffer;
                        LogMessage logMessageObtain = logBuffer.obtain("BouncerLog", LogLevel.DEBUG, new BouncerLogger$$ExternalSyntheticLambda0(1), null);
                        int iIntValue = -1;
                        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                        logMessageImpl.int1 = (bouncerMessageModel == null || (message4 = bouncerMessageModel.message) == null || (num2 = message4.messageResId) == null) ? -1 : num2.intValue();
                        logMessageImpl.str1 = (bouncerMessageModel == null || (message3 = bouncerMessageModel.message) == null) ? null : message3.message;
                        if (bouncerMessageModel != null && (message2 = bouncerMessageModel.secondaryMessage) != null && (num = message2.messageResId) != null) {
                            iIntValue = num.intValue();
                        }
                        logMessageImpl.int2 = iIntValue;
                        logMessageImpl.str2 = (bouncerMessageModel == null || (message = bouncerMessageModel.secondaryMessage) == null) ? null : message.message;
                        logBuffer.commit(logMessageObtain);
                        BouncerMessageViewBinder.access$updateView(bouncerMessageView.primaryMessage, bouncerMessageView.primaryMessageView, bouncerMessageModel != null ? bouncerMessageModel.message : null, true);
                        BouncerMessageViewBinder.access$updateView(bouncerMessageView.secondaryMessage, bouncerMessageView.secondaryMessageView, bouncerMessageModel != null ? bouncerMessageModel.secondaryMessage : null, false);
                        bouncerMessageView.requestLayout();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00811(BouncerMessageInteractor bouncerMessageInteractor, BouncerMessageView bouncerMessageView, BouncerLogger bouncerLogger, Continuation continuation) {
                    super(2, continuation);
                    this.$interactor = bouncerMessageInteractor;
                    this.$bouncerLogger = bouncerLogger;
                    this.$view = bouncerMessageView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C00811(this.$interactor, this.$view, this.$bouncerLogger, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C00811) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                    StateFlowImpl stateFlowImpl = this.$interactor.bouncerMessage;
                    BouncerLogger bouncerLogger = this.$bouncerLogger;
                    BouncerMessageView bouncerMessageView = this.$view;
                    C00821 c00821 = new C00821();
                    c00821.$bouncerLogger = bouncerLogger;
                    c00821.$view = bouncerMessageView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    stateFlowImpl.collect(c00821, this);
                    return coroutineSingletons;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00801(BouncerMessageInteractor bouncerMessageInteractor, BouncerMessageView bouncerMessageView, BouncerLogger bouncerLogger, Continuation continuation) {
                super(2, continuation);
                this.$bouncerLogger = bouncerLogger;
                this.$interactor = bouncerMessageInteractor;
                this.$view = bouncerMessageView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00801 c00801 = new C00801(this.$interactor, this.$view, this.$bouncerLogger, continuation);
                c00801.L$0 = obj;
                return c00801;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C00801 c00801 = (C00801) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c00801.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$bouncerLogger.buffer.log("BouncerLog", LogLevel.DEBUG, "Starting BouncerMessageInteractor.bouncerMessage collector", null);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C00811(this.$interactor, this.$view, this.$bouncerLogger, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BouncerMessageView bouncerMessageView, KeyguardMessageAreaController.Factory factory, BouncerLogger bouncerLogger, BouncerMessageInteractor bouncerMessageInteractor, Continuation continuation) {
            super(3, continuation);
            this.$view = bouncerMessageView;
            this.$factory = factory;
            this.$bouncerLogger = bouncerLogger;
            this.$interactor = bouncerMessageInteractor;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$factory, this.$bouncerLogger, this.$interactor, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BouncerMessageView bouncerMessageView = this.$view;
                KeyguardMessageAreaController.Factory factory = this.$factory;
                KeyguardMessageAreaController keyguardMessageAreaControllerCreate = factory.create(bouncerMessageView.primaryMessageView);
                bouncerMessageView.primaryMessage = keyguardMessageAreaControllerCreate;
                keyguardMessageAreaControllerCreate.init();
                KeyguardMessageAreaController keyguardMessageAreaControllerCreate2 = factory.create(bouncerMessageView.secondaryMessageView);
                bouncerMessageView.secondaryMessage = keyguardMessageAreaControllerCreate2;
                keyguardMessageAreaControllerCreate2.init();
                KeyguardMessageAreaController keyguardMessageAreaController = this.$view.primaryMessage;
                if (keyguardMessageAreaController != null) {
                    keyguardMessageAreaController.setIsVisible(true);
                }
                KeyguardMessageAreaController keyguardMessageAreaController2 = this.$view.secondaryMessage;
                if (keyguardMessageAreaController2 != null) {
                    keyguardMessageAreaController2.setIsVisible(true);
                }
                Lifecycle.State state = Lifecycle.State.STARTED;
                C00801 c00801 = new C00801(this.$interactor, this.$view, this.$bouncerLogger, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c00801, this) == coroutineSingletons) {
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

    /* JADX WARN: Removed duplicated region for block: B:16:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void access$updateView(com.android.keyguard.KeyguardMessageAreaController r4, com.android.keyguard.BouncerKeyguardMessageArea r5, com.android.systemui.bouncer.shared.model.Message r6, boolean r7) {
        /*
            if (r5 == 0) goto L5c
            if (r4 != 0) goto L5
            goto L5c
        L5:
            r0 = 0
            if (r6 == 0) goto Lb
            java.lang.String r1 = r6.message
            goto Lc
        Lb:
            r1 = r0
        Lc:
            r2 = 0
            if (r1 != 0) goto L1d
            if (r6 == 0) goto L13
            java.lang.Integer r0 = r6.messageResId
        L13:
            if (r0 == 0) goto L16
            goto L1d
        L16:
            r4.setIsVisible(r2)
            r4.setMessage(r2)
            goto L52
        L1d:
            r0 = 1
            r4.setIsVisible(r0)
            java.lang.String r0 = r6.message
            java.lang.Integer r1 = r6.messageResId
            if (r0 != 0) goto L29
            java.lang.String r0 = ""
        L29:
            if (r1 == 0) goto L4f
            int r3 = r1.intValue()
            if (r3 == 0) goto L4f
            android.content.res.Resources r0 = r5.getResources()
            int r3 = r1.intValue()
            java.lang.String r0 = r0.getString(r3)
            java.util.Map r3 = r6.formatterArgs
            if (r3 == 0) goto L4f
            android.content.res.Resources r0 = r5.getResources()
            java.util.Map r6 = r6.formatterArgs
            int r1 = r1.intValue()
            java.lang.String r0 = android.util.PluralsMessageFormatter.format(r0, r6, r1)
        L4f:
            r4.setMessage(r0, r2)
        L52:
            if (r7 == 0) goto L57
            android.text.TextUtils$TruncateAt r4 = android.text.TextUtils.TruncateAt.END
            goto L59
        L57:
            android.text.TextUtils$TruncateAt r4 = android.text.TextUtils.TruncateAt.MARQUEE
        L59:
            r5.setEllipsize(r4)
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.binder.BouncerMessageViewBinder.access$updateView(com.android.keyguard.KeyguardMessageAreaController, com.android.keyguard.BouncerKeyguardMessageArea, com.android.systemui.bouncer.shared.model.Message, boolean):void");
    }

    public static final void bind(BouncerMessageView bouncerMessageView, BouncerMessageInteractor bouncerMessageInteractor, KeyguardMessageAreaController.Factory factory, BouncerLogger bouncerLogger) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(bouncerMessageView, null, new AnonymousClass1(bouncerMessageView, factory, bouncerLogger, bouncerMessageInteractor, null), 3);
    }
}
