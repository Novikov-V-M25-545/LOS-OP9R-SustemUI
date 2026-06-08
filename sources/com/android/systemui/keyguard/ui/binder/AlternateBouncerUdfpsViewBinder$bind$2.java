package com.android.systemui.keyguard.ui.binder;

import android.content.res.ColorStateList;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerUdfpsIconViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryForegroundViewModel;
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
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AlternateBouncerUdfpsViewBinder$bind$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ ImageView $fgIconView;
    final /* synthetic */ DeviceEntryIconView $view;
    final /* synthetic */ AlternateBouncerUdfpsIconViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerUdfpsViewBinder$bind$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ImageView $fgIconView;
        final /* synthetic */ DeviceEntryIconView $view;
        final /* synthetic */ AlternateBouncerUdfpsIconViewModel $viewModel;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerUdfpsViewBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01621 implements FlowCollector {
            public /* synthetic */ Object $fgIconView;
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ DeviceEntryIconView $view;

            public /* synthetic */ C01621(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                int i = this.$r8$classId;
                Unit unit = Unit.INSTANCE;
                switch (i) {
                    case 0:
                        DeviceEntryForegroundViewModel.ForegroundIconViewModel foregroundIconViewModel = (DeviceEntryForegroundViewModel.ForegroundIconViewModel) obj;
                        ImageView imageView = (ImageView) this.$fgIconView;
                        DeviceEntryIconView deviceEntryIconView = this.$view;
                        DeviceEntryIconView.IconType iconType = foregroundIconViewModel.type;
                        boolean z = foregroundIconViewModel.useAodVariant;
                        deviceEntryIconView.getClass();
                        imageView.setImageState(DeviceEntryIconView.getIconState(iconType, z), false);
                        ((ImageView) this.$fgIconView).setImageTintList(ColorStateList.valueOf(foregroundIconViewModel.tint));
                        ImageView imageView2 = (ImageView) this.$fgIconView;
                        int i2 = foregroundIconViewModel.padding;
                        imageView2.setPadding(i2, i2, i2, i2);
                        break;
                    default:
                        DeviceEntryIconView.AccessibilityHintType accessibilityHintType = (DeviceEntryIconView.AccessibilityHintType) obj;
                        DeviceEntryIconView deviceEntryIconView2 = this.$view;
                        deviceEntryIconView2.accessibilityHintType = accessibilityHintType;
                        if (accessibilityHintType == DeviceEntryIconView.AccessibilityHintType.NONE) {
                            deviceEntryIconView2.setOnClickListener(null);
                        } else {
                            AlternateBouncerUdfpsIconViewModel alternateBouncerUdfpsIconViewModel = (AlternateBouncerUdfpsIconViewModel) this.$fgIconView;
                            AlternateBouncerUdfpsViewBinder$bind$1$1$1$1$1 alternateBouncerUdfpsViewBinder$bind$1$1$1$1$1 = new AlternateBouncerUdfpsViewBinder$bind$1$1$1$1$1();
                            alternateBouncerUdfpsViewBinder$bind$1$1$1$1$1.$viewModel = alternateBouncerUdfpsIconViewModel;
                            VarHandle.storeStoreFence();
                            deviceEntryIconView2.setOnClickListener(alternateBouncerUdfpsViewBinder$bind$1$1$1$1$1);
                        }
                        break;
                }
                return unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AlternateBouncerUdfpsIconViewModel alternateBouncerUdfpsIconViewModel, ImageView imageView, DeviceEntryIconView deviceEntryIconView, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = alternateBouncerUdfpsIconViewModel;
            this.$fgIconView = imageView;
            this.$view = deviceEntryIconView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$viewModel, this.$fgIconView, this.$view, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = this.$viewModel.fgViewModel;
                ImageView imageView = this.$fgIconView;
                DeviceEntryIconView deviceEntryIconView = this.$view;
                C01621 c01621 = new C01621(0);
                c01621.$fgIconView = imageView;
                c01621.$view = deviceEntryIconView;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(c01621, this) == coroutineSingletons) {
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
    public AlternateBouncerUdfpsViewBinder$bind$2(AlternateBouncerUdfpsIconViewModel alternateBouncerUdfpsIconViewModel, ImageView imageView, DeviceEntryIconView deviceEntryIconView, Continuation continuation) {
        super(3, continuation);
        this.$viewModel = alternateBouncerUdfpsIconViewModel;
        this.$fgIconView = imageView;
        this.$view = deviceEntryIconView;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AlternateBouncerUdfpsViewBinder$bind$2 alternateBouncerUdfpsViewBinder$bind$2 = new AlternateBouncerUdfpsViewBinder$bind$2(this.$viewModel, this.$fgIconView, this.$view, (Continuation) obj3);
        alternateBouncerUdfpsViewBinder$bind$2.L$0 = (LifecycleOwner) obj;
        return alternateBouncerUdfpsViewBinder$bind$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$fgIconView, this.$view, null);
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
