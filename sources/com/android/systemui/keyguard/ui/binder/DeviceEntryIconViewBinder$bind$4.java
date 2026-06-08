package com.android.systemui.keyguard.ui.binder;

import android.content.res.ColorStateList;
import android.util.Log;
import android.util.StateSet;
import android.widget.ImageView;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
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
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DeviceEntryIconViewBinder$bind$4 extends SuspendLambda implements Function3 {
    final /* synthetic */ ImageView $fgIconView;
    final /* synthetic */ DeviceEntryForegroundViewModel $fgViewModel;
    final /* synthetic */ Color $overrideColor;
    final /* synthetic */ DeviceEntryIconView $view;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$4$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ImageView $fgIconView;
        final /* synthetic */ DeviceEntryForegroundViewModel $fgViewModel;
        final /* synthetic */ Color $overrideColor;
        final /* synthetic */ DeviceEntryIconView $view;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$4$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01771 extends SuspendLambda implements Function2 {
            final /* synthetic */ ImageView $fgIconView;
            final /* synthetic */ DeviceEntryForegroundViewModel $fgViewModel;
            final /* synthetic */ Color $overrideColor;
            final /* synthetic */ DeviceEntryIconView $view;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder$bind$4$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C01781 implements FlowCollector {
                public /* synthetic */ ImageView $fgIconView;
                public /* synthetic */ Color $overrideColor;
                public /* synthetic */ DeviceEntryIconView $view;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    DeviceEntryForegroundViewModel.ForegroundIconViewModel foregroundIconViewModel = (DeviceEntryForegroundViewModel.ForegroundIconViewModel) obj;
                    Log.d("DeviceEntryIconViewBinder", "Updating device entry icon image state " + foregroundIconViewModel);
                    DeviceEntryIconView.IconType iconType = foregroundIconViewModel.type;
                    if (iconType.getContentDescriptionResId() != -1) {
                        ImageView imageView = this.$fgIconView;
                        imageView.setContentDescription(imageView.getResources().getString(iconType.getContentDescriptionResId()));
                    }
                    ImageView imageView2 = this.$fgIconView;
                    Color color = this.$overrideColor;
                    imageView2.setImageTintList(ColorStateList.valueOf(color != null ? ColorKt.m445toArgb8_81llA(color.value) : foregroundIconViewModel.tint));
                    ImageView imageView3 = this.$fgIconView;
                    int i = foregroundIconViewModel.padding;
                    imageView3.setPadding(i, i, i, i);
                    ImageView imageView4 = this.$fgIconView;
                    DeviceEntryIconView deviceEntryIconView = this.$view;
                    boolean z = foregroundIconViewModel.useAodVariant;
                    deviceEntryIconView.getClass();
                    imageView4.setImageState(DeviceEntryIconView.getIconState(iconType, z), false);
                    this.$fgIconView.invalidate();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01771(ImageView imageView, Color color, DeviceEntryIconView deviceEntryIconView, DeviceEntryForegroundViewModel deviceEntryForegroundViewModel, Continuation continuation) {
                super(2, continuation);
                this.$fgViewModel = deviceEntryForegroundViewModel;
                this.$fgIconView = imageView;
                this.$overrideColor = color;
                this.$view = deviceEntryIconView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01771(this.$fgIconView, this.$overrideColor, this.$view, this.$fgViewModel, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01771) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = this.$fgViewModel.viewModel;
                    ImageView imageView = this.$fgIconView;
                    Color color = this.$overrideColor;
                    DeviceEntryIconView deviceEntryIconView = this.$view;
                    C01781 c01781 = new C01781();
                    c01781.$fgIconView = imageView;
                    c01781.$overrideColor = color;
                    c01781.$view = deviceEntryIconView;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.collect(c01781, this) == coroutineSingletons) {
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
        public AnonymousClass1(ImageView imageView, Color color, DeviceEntryIconView deviceEntryIconView, DeviceEntryForegroundViewModel deviceEntryForegroundViewModel, Continuation continuation) {
            super(2, continuation);
            this.$fgIconView = imageView;
            this.$fgViewModel = deviceEntryForegroundViewModel;
            this.$overrideColor = color;
            this.$view = deviceEntryIconView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$fgIconView, this.$overrideColor, this.$view, this.$fgViewModel, continuation);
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
            Log.d("DeviceEntryIconViewBinder", "Initializing device entry fgIconView");
            this.$fgIconView.setImageState(StateSet.NOTHING, false);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "DeviceEntryIconViewBinder#fpIconView.viewModel", null, null, new C01771(this.$fgIconView, this.$overrideColor, this.$view, this.$fgViewModel, null), 6);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryIconViewBinder$bind$4(ImageView imageView, Color color, DeviceEntryIconView deviceEntryIconView, DeviceEntryForegroundViewModel deviceEntryForegroundViewModel, Continuation continuation) {
        super(3, continuation);
        this.$fgIconView = imageView;
        this.$fgViewModel = deviceEntryForegroundViewModel;
        this.$overrideColor = color;
        this.$view = deviceEntryIconView;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ImageView imageView = this.$fgIconView;
        DeviceEntryForegroundViewModel deviceEntryForegroundViewModel = this.$fgViewModel;
        DeviceEntryIconViewBinder$bind$4 deviceEntryIconViewBinder$bind$4 = new DeviceEntryIconViewBinder$bind$4(imageView, this.$overrideColor, this.$view, deviceEntryForegroundViewModel, (Continuation) obj3);
        deviceEntryIconViewBinder$bind$4.L$0 = (LifecycleOwner) obj;
        return deviceEntryIconViewBinder$bind$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$fgIconView, this.$overrideColor, this.$view, this.$fgViewModel, null);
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
