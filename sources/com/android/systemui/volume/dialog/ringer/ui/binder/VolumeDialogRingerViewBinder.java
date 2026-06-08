package com.android.systemui.volume.dialog.ringer.ui.binder;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.volume.shared.model.RingerMode;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.android.systemui.volume.dialog.ringer.ui.util.RingerDrawerConstraintsUtilsKt;
import com.android.systemui.volume.dialog.ringer.ui.util.VolumeDialogRingerDrawerTransitionListener;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.RingerButtonUiModel;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.RingerButtonViewModel;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.RingerDrawerState;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.RingerViewModel;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.RingerViewModelState;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.VolumeDialogRingerDrawerViewModel;
import com.android.systemui.volume.dialog.ui.binder.ViewBinder;
import com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequenceBuilderIterator;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogRingerViewBinder implements ViewBinder {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public SpringForce colorSpringForce;
    public VolumeDialogViewModel dialogViewModel;
    public ArgbEvaluator rgbEvaluator;
    public SpringForce roundnessSpringForce;
    public VolumeDialogRingerDrawerViewModel viewModel;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$animateAndBindDrawerButtons$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $count;
        final /* synthetic */ Runnable $onAnimationEnd;
        final /* synthetic */ Function2 $onProgressChanged;
        final /* synthetic */ int $previousIndex;
        final /* synthetic */ ImageButton $selectedButton;
        final /* synthetic */ RingerButtonUiModel $selectedButtonUiModel;
        final /* synthetic */ MotionLayout $this_animateAndBindDrawerButtons;
        final /* synthetic */ RingerViewModel $uiModel;
        final /* synthetic */ ImageButton $unselectedButton;
        final /* synthetic */ RingerButtonUiModel $unselectedButtonUiModel;
        final /* synthetic */ VolumeDialogRingerDrawerViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ VolumeDialogRingerViewBinder this$0;

        /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$animateAndBindDrawerButtons$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ int $count;
            final /* synthetic */ Function2 $onProgressChanged;
            final /* synthetic */ ImageButton $selectedButton;
            final /* synthetic */ RingerButtonUiModel $selectedButtonUiModel;
            final /* synthetic */ RingerViewModel $uiModel;
            int label;
            final /* synthetic */ VolumeDialogRingerViewBinder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, ImageButton imageButton, RingerButtonUiModel ringerButtonUiModel, RingerViewModel ringerViewModel, int i, Function2 function2, Continuation continuation) {
                super(2, continuation);
                this.this$0 = volumeDialogRingerViewBinder;
                this.$selectedButton = imageButton;
                this.$selectedButtonUiModel = ringerButtonUiModel;
                this.$uiModel = ringerViewModel;
                this.$count = i;
                this.$onProgressChanged = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$selectedButton, this.$selectedButtonUiModel, this.$uiModel, this.$count, this.$onProgressChanged, continuation);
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
                    VolumeDialogRingerViewBinder volumeDialogRingerViewBinder = this.this$0;
                    ImageButton imageButton = this.$selectedButton;
                    RingerButtonUiModel ringerButtonUiModel = this.$selectedButtonUiModel;
                    Function2 volumeDialogRingerViewBinder$$ExternalSyntheticLambda1 = this.$uiModel.currentButtonIndex == this.$count - 1 ? this.$onProgressChanged : new VolumeDialogRingerViewBinder$$ExternalSyntheticLambda1(1);
                    this.label = 1;
                    if (VolumeDialogRingerViewBinder.access$animateTo(volumeDialogRingerViewBinder, imageButton, ringerButtonUiModel, volumeDialogRingerViewBinder$$ExternalSyntheticLambda1, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$animateAndBindDrawerButtons$3$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ int $count;
            final /* synthetic */ Function2 $onProgressChanged;
            final /* synthetic */ int $previousIndex;
            final /* synthetic */ ImageButton $unselectedButton;
            final /* synthetic */ RingerButtonUiModel $unselectedButtonUiModel;
            int label;
            final /* synthetic */ VolumeDialogRingerViewBinder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, ImageButton imageButton, RingerButtonUiModel ringerButtonUiModel, int i, int i2, Function2 function2, Continuation continuation) {
                super(2, continuation);
                this.this$0 = volumeDialogRingerViewBinder;
                this.$unselectedButton = imageButton;
                this.$unselectedButtonUiModel = ringerButtonUiModel;
                this.$previousIndex = i;
                this.$count = i2;
                this.$onProgressChanged = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, this.$unselectedButton, this.$unselectedButtonUiModel, this.$previousIndex, this.$count, this.$onProgressChanged, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    VolumeDialogRingerViewBinder volumeDialogRingerViewBinder = this.this$0;
                    ImageButton imageButton = this.$unselectedButton;
                    RingerButtonUiModel ringerButtonUiModel = this.$unselectedButtonUiModel;
                    Function2 volumeDialogRingerViewBinder$$ExternalSyntheticLambda1 = this.$previousIndex == this.$count - 1 ? this.$onProgressChanged : new VolumeDialogRingerViewBinder$$ExternalSyntheticLambda1(1);
                    this.label = 1;
                    if (VolumeDialogRingerViewBinder.access$animateTo(volumeDialogRingerViewBinder, imageButton, ringerButtonUiModel, volumeDialogRingerViewBinder$$ExternalSyntheticLambda1, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$animateAndBindDrawerButtons$3$3, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C04943 extends SuspendLambda implements Function2 {
            final /* synthetic */ Runnable $onAnimationEnd;
            final /* synthetic */ MotionLayout $this_animateAndBindDrawerButtons;
            final /* synthetic */ RingerViewModel $uiModel;
            final /* synthetic */ VolumeDialogRingerDrawerViewModel $viewModel;
            int label;
            final /* synthetic */ VolumeDialogRingerViewBinder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04943(VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, MotionLayout motionLayout, VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel, RingerViewModel ringerViewModel, Runnable runnable, Continuation continuation) {
                super(2, continuation);
                this.this$0 = volumeDialogRingerViewBinder;
                this.$this_animateAndBindDrawerButtons = motionLayout;
                this.$viewModel = volumeDialogRingerDrawerViewModel;
                this.$uiModel = ringerViewModel;
                this.$onAnimationEnd = runnable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04943(this.this$0, this.$this_animateAndBindDrawerButtons, this.$viewModel, this.$uiModel, this.$onAnimationEnd, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04943) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(300L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                VolumeDialogRingerViewBinder volumeDialogRingerViewBinder = this.this$0;
                MotionLayout motionLayout = this.$this_animateAndBindDrawerButtons;
                VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel = this.$viewModel;
                RingerViewModel ringerViewModel = this.$uiModel;
                Runnable runnable = this.$onAnimationEnd;
                KProperty[] kPropertyArr = VolumeDialogRingerViewBinder.$$delegatedProperties;
                volumeDialogRingerViewBinder.getClass();
                VolumeDialogRingerViewBinder.bindButtons(motionLayout, volumeDialogRingerDrawerViewModel, ringerViewModel, runnable, true);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ImageButton imageButton, RingerButtonUiModel ringerButtonUiModel, ImageButton imageButton2, RingerButtonUiModel ringerButtonUiModel2, VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, RingerViewModel ringerViewModel, int i, Function2 function2, int i2, MotionLayout motionLayout, VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel, Runnable runnable, Continuation continuation) {
            super(2, continuation);
            this.$selectedButton = imageButton;
            this.$selectedButtonUiModel = ringerButtonUiModel;
            this.$unselectedButton = imageButton2;
            this.$unselectedButtonUiModel = ringerButtonUiModel2;
            this.this$0 = volumeDialogRingerViewBinder;
            this.$uiModel = ringerViewModel;
            this.$count = i;
            this.$onProgressChanged = function2;
            this.$previousIndex = i2;
            this.$this_animateAndBindDrawerButtons = motionLayout;
            this.$viewModel = volumeDialogRingerDrawerViewModel;
            this.$onAnimationEnd = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$selectedButton, this.$selectedButtonUiModel, this.$unselectedButton, this.$unselectedButtonUiModel, this.this$0, this.$uiModel, this.$count, this.$onProgressChanged, this.$previousIndex, this.$this_animateAndBindDrawerButtons, this.$viewModel, this.$onAnimationEnd, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int cornerRadius = (int) VolumeDialogRingerViewBinderKt.access$backgroundShape(this.$selectedButton).getCornerRadius();
            RingerButtonUiModel ringerButtonUiModel = this.$selectedButtonUiModel;
            if (cornerRadius != ringerButtonUiModel.cornerRadius) {
                CoroutineTracingKt.launchTraced$default(coroutineScope, "VDRVB#selectedButtonAnimation", null, null, new AnonymousClass1(this.this$0, this.$selectedButton, ringerButtonUiModel, this.$uiModel, this.$count, this.$onProgressChanged, null), 6);
            }
            int cornerRadius2 = (int) VolumeDialogRingerViewBinderKt.access$backgroundShape(this.$unselectedButton).getCornerRadius();
            RingerButtonUiModel ringerButtonUiModel2 = this.$unselectedButtonUiModel;
            if (cornerRadius2 != ringerButtonUiModel2.cornerRadius) {
                CoroutineTracingKt.launchTraced$default(coroutineScope, "VDRVB#unselectedButtonAnimation", null, null, new AnonymousClass2(this.this$0, this.$unselectedButton, ringerButtonUiModel2, this.$previousIndex, this.$count, this.$onProgressChanged, null), 6);
            }
            return CoroutineTracingKt.launchTraced$default(coroutineScope, "VDRVB#bindButtons", null, null, new C04943(this.this$0, this.$this_animateAndBindDrawerButtons, this.$viewModel, this.$uiModel, this.$onAnimationEnd, null), 6);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ View $ringerBackgroundView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, Continuation continuation) {
            super(2, continuation);
            this.$ringerBackgroundView = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogRingerViewBinder.this.new AnonymousClass1(this.$ringerBackgroundView, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            VolumeDialogViewModel volumeDialogViewModel = VolumeDialogRingerViewBinder.this.dialogViewModel;
            View[] viewArr = {this.$ringerBackgroundView};
            this.label = 1;
            volumeDialogViewModel.addTouchableBounds(viewArr, this);
            return coroutineSingletons;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReadWriteProperty $backgroundAnimationProgress$delegate;
        final /* synthetic */ float[] $bottomCornerRadii;
        final /* synthetic */ MotionLayout $drawerContainer;
        final /* synthetic */ View $ringerBackgroundView;
        final /* synthetic */ VolumeDialogRingerDrawerTransitionListener $ringerDrawerTransitionListener;
        final /* synthetic */ RingerButtonUiModel $selectedButtonUiModel;
        final /* synthetic */ RingerButtonUiModel $unselectedButtonUiModel;
        final /* synthetic */ View $view;
        final /* synthetic */ View $volumeDialogBackgroundView;
        int I$0;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ VolumeDialogRingerViewBinder this$0;

        /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$bind$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class RunnableC04952 implements Runnable {
            public /* synthetic */ MotionLayout $drawerContainer;
            public /* synthetic */ int $orientation;
            public /* synthetic */ View $ringerBackgroundView;
            public /* synthetic */ VolumeDialogRingerDrawerTransitionListener $ringerDrawerTransitionListener;
            public /* synthetic */ RingerViewModel $uiModel;
            public /* synthetic */ VolumeDialogRingerViewBinder this$0;

            @Override // java.lang.Runnable
            public final void run() {
                RingerViewModel ringerViewModel = this.$uiModel;
                if (ringerViewModel.currentButtonIndex == ringerViewModel.availableButtons.size() - 1) {
                    this.$ringerDrawerTransitionListener.notifyProgressChangeEnabled = false;
                } else {
                    this.$ringerDrawerTransitionListener.notifyProgressChangeEnabled = true;
                }
                VolumeDialogRingerViewBinder.access$closeDrawer(this.this$0, this.$drawerContainer, this.$ringerBackgroundView, this.$uiModel.currentButtonIndex, this.$orientation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(View view, MotionLayout motionLayout, View view2, float[] fArr, VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, RingerButtonUiModel ringerButtonUiModel, RingerButtonUiModel ringerButtonUiModel2, VolumeDialogRingerDrawerTransitionListener volumeDialogRingerDrawerTransitionListener, View view3, ReadWriteProperty readWriteProperty, Continuation continuation) {
            super(2, continuation);
            this.$view = view;
            this.$drawerContainer = motionLayout;
            this.$volumeDialogBackgroundView = view2;
            this.$bottomCornerRadii = fArr;
            this.this$0 = volumeDialogRingerViewBinder;
            this.$selectedButtonUiModel = ringerButtonUiModel;
            this.$unselectedButtonUiModel = ringerButtonUiModel2;
            this.$ringerDrawerTransitionListener = volumeDialogRingerDrawerTransitionListener;
            this.$ringerBackgroundView = view3;
            this.$backgroundAnimationProgress$delegate = readWriteProperty;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$view, this.$drawerContainer, this.$volumeDialogBackgroundView, this.$bottomCornerRadii, this.this$0, this.$selectedButtonUiModel, this.$unselectedButtonUiModel, this.$ringerDrawerTransitionListener, this.$ringerBackgroundView, this.$backgroundAnimationProgress$delegate, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((RingerViewModelState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00f6, code lost:
        
            if (r0.animateAndBindDrawerButtons(r1, r2, r3, r4, r5, r7, r7, r17) == r9) goto L36;
         */
        /* JADX WARN: Removed duplicated region for block: B:40:0x012e  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0133  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0142  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0144  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0168  */
        /* JADX WARN: Type inference failed for: r2v11, types: [kotlin.coroutines.jvm.internal.RestrictedSuspendLambda, kotlin.jvm.functions.Function2] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 705
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$bindDrawerButton$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ViewOnClickListenerC08411 implements View.OnClickListener {
        public /* synthetic */ RingerButtonViewModel $buttonViewModel;
        public /* synthetic */ boolean $isSelected;
        public /* synthetic */ VolumeDialogRingerDrawerViewModel $viewModel;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$viewModel.m2603onRingerButtonClicked28s9KyU(this.$buttonViewModel.ringerMode, this.$isSelected);
        }
    }

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(VolumeDialogRingerViewBinder.class, "backgroundAnimationProgress");
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference0Impl};
    }

    public static final Object access$animateTo(VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, ImageButton imageButton, RingerButtonUiModel ringerButtonUiModel, Function2 function2, SuspendLambda suspendLambda) {
        volumeDialogRingerViewBinder.getClass();
        SpringAnimation springAnimation = new SpringAnimation(new FloatValueHolder(0), 0);
        springAnimation.mSpring = volumeDialogRingerViewBinder.roundnessSpringForce;
        SpringAnimation springAnimation2 = new SpringAnimation(new FloatValueHolder(0), 0);
        springAnimation2.mSpring = volumeDialogRingerViewBinder.colorSpringForce;
        float cornerRadius = VolumeDialogRingerViewBinderKt.access$backgroundShape(imageButton).getCornerRadius();
        float cornerRadius2 = ringerButtonUiModel.cornerRadius - VolumeDialogRingerViewBinderKt.access$backgroundShape(imageButton).getCornerRadius();
        springAnimation.setMinimumVisibleChange(0.05f);
        springAnimation2.setMinimumVisibleChange(0.05f);
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(suspendLambda, new VolumeDialogRingerViewBinder$animateTo$3(springAnimation, springAnimation2, volumeDialogRingerViewBinder, imageButton, ringerButtonUiModel, function2, cornerRadius2, cornerRadius, null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r11v7, types: [kotlin.coroutines.jvm.internal.RestrictedSuspendLambda, kotlin.jvm.functions.Function2] */
    public static final void access$closeDrawer(VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, MotionLayout motionLayout, View view, int i, int i2) {
        ConstraintSet constraintSet;
        volumeDialogRingerViewBinder.getClass();
        motionLayout.setTransition(R.id.close_to_open_transition);
        MotionScene.Transition transition = motionLayout.getTransition(R.id.close_to_open_transition);
        transition.mDefaultInterpolator = -2;
        transition.mDefaultInterpolatorString = null;
        transition.mDefaultInterpolatorID = R.anim.volume_dialog_ringer_close;
        MotionScene motionScene = motionLayout.mScene;
        if (motionScene == null) {
            constraintSet = null;
        } else {
            ConstraintSet constraintSet2 = motionScene.getConstraintSet(R.id.volume_dialog_ringer_drawer_close);
            constraintSet = new ConstraintSet();
            constraintSet.clone(constraintSet2);
        }
        int id = view.getId();
        int i3 = 0;
        constraintSet.setVisibility(id, 0);
        SequenceBuilderIterator it = SequencesKt__SequenceBuilderKt.iterator(ConvenienceExtensionsKt.getChildren(motionLayout).$block$inlined);
        while (it.hasNext()) {
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            View view2 = (View) next;
            constraintSet.clear(view2.getId());
            if (view2.getId() == R.id.ringer_buttons_background) {
                constraintSet.constrainWidth(view2.getId(), motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_width));
                constraintSet.constrainHeight(view2.getId(), motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_width));
                constraintSet.connect(view2.getId(), 4, motionLayout.getId(), 4);
                constraintSet.connect(view2.getId(), 7, motionLayout.getId(), 7);
                constraintSet.setMargin(view2.getId(), 4, motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_background_margin_negative));
            } else if (i2 == 1) {
                RingerDrawerConstraintsUtilsKt.setButtonPositionPortraitConstraints(constraintSet, motionLayout, i3, view2);
                if (i != (motionLayout.getChildCount() - i3) - 1) {
                    constraintSet.setAlpha(view2.getId(), 0.0f);
                    constraintSet.constrainHeight(view2.getId(), (int) TypedValue.applyDimension(1, 1.0f, motionLayout.getContext().getResources().getDisplayMetrics()));
                } else {
                    constraintSet.setAlpha(view2.getId(), 1.0f);
                    constraintSet.constrainHeight(view2.getId(), motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_ringer_drawer_button_size));
                }
                constraintSet.constrainWidth(view2.getId(), motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_ringer_drawer_button_size));
            } else if (i2 == 2) {
                RingerDrawerConstraintsUtilsKt.setButtonPositionLandscapeConstraints(constraintSet, motionLayout, i3, view2);
                if (i != (motionLayout.getChildCount() - i3) - 1) {
                    constraintSet.setAlpha(view2.getId(), 0.0f);
                    constraintSet.constrainWidth(view2.getId(), (int) TypedValue.applyDimension(1, 1.0f, motionLayout.getContext().getResources().getDisplayMetrics()));
                } else {
                    constraintSet.connect(view2.getId(), 7, motionLayout.getId(), 7);
                    constraintSet.setAlpha(view2.getId(), 1.0f);
                    constraintSet.constrainWidth(view2.getId(), motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_ringer_drawer_button_size));
                    constraintSet.setMargin(view2.getId(), 7, motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_background_margin));
                }
                constraintSet.constrainHeight(view2.getId(), motionLayout.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_ringer_drawer_button_size));
            }
            i3 = i4;
        }
        motionLayout.updateState(R.id.volume_dialog_ringer_drawer_close, constraintSet);
        motionLayout.transitionToState(R.id.volume_dialog_ringer_drawer_close);
    }

    public static void bindButtons(MotionLayout motionLayout, VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel, RingerViewModel ringerViewModel, Runnable runnable, boolean z) {
        int size = ((ArrayList) ringerViewModel.availableButtons).size();
        ArrayList arrayList = (ArrayList) ringerViewModel.availableButtons;
        int size2 = arrayList.size();
        for (int i = 0; i < size2; i++) {
            RingerButtonViewModel ringerButtonViewModel = (RingerButtonViewModel) arrayList.get(i);
            ImageButton imageButton = (ImageButton) motionLayout.getChildAt(size - i);
            boolean z2 = ringerViewModel.drawerState instanceof RingerDrawerState.Open;
            if (i == ringerViewModel.currentButtonIndex) {
                if (!z2) {
                    ringerButtonViewModel = ringerViewModel.selectedButton;
                }
                bindDrawerButton(imageButton, ringerButtonViewModel, volumeDialogRingerDrawerViewModel, z2, true, z);
            } else {
                bindDrawerButton(imageButton, ringerButtonViewModel, volumeDialogRingerDrawerViewModel, z2, false, z);
            }
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void bindDrawerButton(ImageButton imageButton, RingerButtonViewModel ringerButtonViewModel, VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel, boolean z, boolean z2, boolean z3) {
        imageButton.setSelected(z2);
        String string = imageButton.getContext().getString(ringerButtonViewModel.contentDescriptionResId);
        imageButton.setImageResource(ringerButtonViewModel.imageResId);
        if (z2 && !z) {
            string = imageButton.getContext().getString(R.string.volume_ringer_drawer_closed_content_description, string);
        }
        imageButton.setContentDescription(string);
        if (z2 && !z3) {
            imageButton.setBackgroundResource(R.drawable.volume_drawer_selection_bg);
            imageButton.setColorFilter(imageButton.getContext().getColor(android.R.color.materialColorOnSecondary));
            imageButton.setBackground(imageButton.getBackground().mutate());
        } else if (!z3) {
            imageButton.setBackgroundResource(R.drawable.volume_ringer_item_bg);
            imageButton.setColorFilter(imageButton.getContext().getColor(android.R.color.materialColorOnTertiaryFixed));
            imageButton.setBackground(imageButton.getBackground().mutate());
        }
        ViewOnClickListenerC08411 viewOnClickListenerC08411 = new ViewOnClickListenerC08411();
        viewOnClickListenerC08411.$viewModel = volumeDialogRingerDrawerViewModel;
        viewOnClickListenerC08411.$buttonViewModel = ringerButtonViewModel;
        viewOnClickListenerC08411.$isSelected = z2;
        VarHandle.storeStoreFence();
        imageButton.setOnClickListener(viewOnClickListenerC08411);
    }

    public final Object animateAndBindDrawerButtons(MotionLayout motionLayout, VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel, RingerViewModel ringerViewModel, RingerButtonUiModel ringerButtonUiModel, RingerButtonUiModel ringerButtonUiModel2, Function2 function2, AnonymousClass2.RunnableC04952 runnableC04952, Continuation continuation) {
        List list = ringerViewModel.availableButtons;
        RingerDrawerState ringerDrawerState = ringerViewModel.drawerState;
        int childCount = (motionLayout.getChildCount() - ((ArrayList) list).size()) - 1;
        int i = 0;
        if (childCount > 0) {
            motionLayout.removeViews(0, childCount);
        } else if (childCount < 0) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(motionLayout.getContext());
            int i2 = -childCount;
            for (int i3 = 0; i3 < i2; i3++) {
                layoutInflaterFrom.inflate(R.layout.volume_ringer_button, (ViewGroup) motionLayout, true);
                motionLayout.getChildAt(motionLayout.getChildCount() - 1).setId(View.generateViewId());
            }
        }
        boolean z = ringerDrawerState instanceof RingerDrawerState.Closed;
        Unit unit = Unit.INSTANCE;
        if (z) {
            RingerDrawerState.Closed closed = (RingerDrawerState.Closed) ringerDrawerState;
            int i4 = closed.previousMode;
            int i5 = closed.currentMode;
            Set set = RingerMode.supportedRingerModes;
            if (i5 != i4) {
                int size = ((ArrayList) ringerViewModel.availableButtons).size();
                ImageButton imageButton = (ImageButton) motionLayout.getChildAt(size - ringerViewModel.currentButtonIndex);
                Iterator it = ringerViewModel.availableButtons.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (((RingerButtonViewModel) it.next()).ringerMode == i4) {
                        break;
                    }
                    i++;
                }
                int i6 = i;
                Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new AnonymousClass3(imageButton, ringerButtonUiModel, (ImageButton) motionLayout.getChildAt(size - i6), ringerButtonUiModel2, this, ringerViewModel, size, function2, i6, motionLayout, volumeDialogRingerDrawerViewModel, runnableC04952, null));
                return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : unit;
            }
        }
        bindButtons(motionLayout, volumeDialogRingerDrawerViewModel, ringerViewModel, runnableC04952, false);
        return unit;
    }

    @Override // com.android.systemui.volume.dialog.ui.binder.ViewBinder
    public final void bind(CoroutineScope coroutineScope, View view) {
        View viewRequireViewById = view.requireViewById(R.id.volume_dialog_background);
        View viewRequireViewById2 = view.requireViewById(R.id.ringer_buttons_background);
        MotionLayout motionLayout = (MotionLayout) view.requireViewById(R.id.volume_ringer_drawer);
        Context context = view.getContext();
        RingerButtonUiModel ringerButtonUiModel = new RingerButtonUiModel(context.getColor(android.R.color.materialColorOnTertiaryFixed), context.getColor(android.R.color.materialColorTertiaryFixed), context.getResources().getDimensionPixelSize(R.dimen.volume_dialog_background_square_corner_radius));
        Context context2 = view.getContext();
        RingerButtonUiModel ringerButtonUiModel2 = new RingerButtonUiModel(context2.getColor(android.R.color.materialColorOnSecondary), context2.getColor(android.R.color.materialColorSecondary), context2.getResources().getDimensionPixelSize(R.dimen.volume_dialog_ringer_selected_button_background_radius));
        int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_background_square_corner_radius);
        int dimensionPixelSize2 = view.getContext().getResources().getDimensionPixelSize(R.dimen.volume_dialog_background_corner_radius);
        float f = dimensionPixelSize2;
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, f, f, f, f};
        VolumeDialogRingerViewBinder$bind$$inlined$observable$1 volumeDialogRingerViewBinder$bind$$inlined$observable$1 = new VolumeDialogRingerViewBinder$bind$$inlined$observable$1(this, viewRequireViewById2, dimensionPixelSize2, dimensionPixelSize);
        VolumeDialogRingerViewBinder$$ExternalSyntheticLambda0 volumeDialogRingerViewBinder$$ExternalSyntheticLambda0 = new VolumeDialogRingerViewBinder$$ExternalSyntheticLambda0();
        volumeDialogRingerViewBinder$$ExternalSyntheticLambda0.f$0 = volumeDialogRingerViewBinder$bind$$inlined$observable$1;
        VarHandle.storeStoreFence();
        VolumeDialogRingerDrawerTransitionListener volumeDialogRingerDrawerTransitionListener = new VolumeDialogRingerDrawerTransitionListener();
        volumeDialogRingerDrawerTransitionListener.onProgressChanged = volumeDialogRingerViewBinder$$ExternalSyntheticLambda0;
        volumeDialogRingerDrawerTransitionListener.notifyProgressChangeEnabled = true;
        VarHandle.storeStoreFence();
        motionLayout.mTransitionListener = volumeDialogRingerDrawerTransitionListener;
        viewRequireViewById.setBackground(viewRequireViewById.getBackground().mutate());
        viewRequireViewById2.setBackground(viewRequireViewById2.getBackground().mutate());
        CoroutineTracingKt.launchTraced$default(coroutineScope, "VDRVB#addTouchableBounds", null, null, new AnonymousClass1(viewRequireViewById2, null), 6);
        CoroutineTracingKt.launchInTraced(FlowKt.mapLatest(this.viewModel.ringerViewModel, new AnonymousClass2(view, motionLayout, viewRequireViewById, fArr, this, ringerButtonUiModel2, ringerButtonUiModel, volumeDialogRingerDrawerTransitionListener, viewRequireViewById2, volumeDialogRingerViewBinder$bind$$inlined$observable$1, null)), "VDRVB#ringerViewModel", coroutineScope);
    }
}
