package com.android.systemui.statusbar.pipeline.shared.ui.binder;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$areaTint$1$1;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.StatusBarOperatorNameViewModel;
import com.android.systemui.util.view.ViewUtilKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class StatusBarOperatorNameViewBinder$bind$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Flow $areaTint;
    final /* synthetic */ View $operatorFrameView;
    final /* synthetic */ StatusBarOperatorNameViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.StatusBarOperatorNameViewBinder$bind$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $areaTint;
        final /* synthetic */ View $operatorFrameView;
        final /* synthetic */ StatusBarOperatorNameViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.StatusBarOperatorNameViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C04321 extends SuspendLambda implements Function2 {
            final /* synthetic */ TextView $operatorNameText;
            final /* synthetic */ StatusBarOperatorNameViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.StatusBarOperatorNameViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C04331 implements FlowCollector {
                public /* synthetic */ TextView $operatorNameText;
                public final /* synthetic */ int $r8$classId;

                public /* synthetic */ C04331(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            this.$operatorNameText.setText((String) obj);
                            break;
                        default:
                            HomeStatusBarViewModelImpl$areaTint$1$1 homeStatusBarViewModelImpl$areaTint$1$1 = (HomeStatusBarViewModelImpl$areaTint$1$1) obj;
                            TextView textView = this.$operatorNameText;
                            Rect rect = new Rect();
                            ViewUtilKt.viewBoundsOnScreen(rect, textView);
                            textView.setTextColor(DarkIconDispatcher.isInAreas(homeStatusBarViewModelImpl$areaTint$1$1.$areas, rect) ? homeStatusBarViewModelImpl$areaTint$1$1.$tint : -1);
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04321(StatusBarOperatorNameViewModel statusBarOperatorNameViewModel, TextView textView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = statusBarOperatorNameViewModel;
                this.$operatorNameText = textView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04321(this.$viewModel, this.$operatorNameText, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04321) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ChannelFlowTransformLatest channelFlowTransformLatest = this.$viewModel.operatorName;
                    TextView textView = this.$operatorNameText;
                    C04331 c04331 = new C04331(0);
                    c04331.$operatorNameText = textView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (channelFlowTransformLatest.collect(c04331, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.StatusBarOperatorNameViewBinder$bind$1$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ Flow $areaTint;
            final /* synthetic */ TextView $operatorNameText;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Flow flow, TextView textView, Continuation continuation) {
                super(2, continuation);
                this.$areaTint = flow;
                this.$operatorNameText = textView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$areaTint, this.$operatorNameText, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.$areaTint;
                    TextView textView = this.$operatorNameText;
                    C04321.C04331 c04331 = new C04321.C04331(i2);
                    c04331.$operatorNameText = textView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c04331, this) == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, StatusBarOperatorNameViewModel statusBarOperatorNameViewModel, Flow flow, Continuation continuation) {
            super(2, continuation);
            this.$operatorFrameView = view;
            this.$viewModel = statusBarOperatorNameViewModel;
            this.$areaTint = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$operatorFrameView, this.$viewModel, this.$areaTint, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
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
            TextView textView = (TextView) this.$operatorFrameView.requireViewById(R.id.operator_name);
            BuildersKt.launch$default(coroutineScope, null, null, new C04321(this.$viewModel, textView, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$areaTint, textView, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusBarOperatorNameViewBinder$bind$1(View view, StatusBarOperatorNameViewModel statusBarOperatorNameViewModel, Flow flow, Continuation continuation) {
        super(3, continuation);
        this.$operatorFrameView = view;
        this.$viewModel = statusBarOperatorNameViewModel;
        this.$areaTint = flow;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        StatusBarOperatorNameViewBinder$bind$1 statusBarOperatorNameViewBinder$bind$1 = new StatusBarOperatorNameViewBinder$bind$1(this.$operatorFrameView, this.$viewModel, this.$areaTint, (Continuation) obj3);
        statusBarOperatorNameViewBinder$bind$1.L$0 = (LifecycleOwner) obj;
        return statusBarOperatorNameViewBinder$bind$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$operatorFrameView, this.$viewModel, this.$areaTint, null);
            this.L$0 = null;
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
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
