package com.android.systemui.keyguard.ui.binder;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.AuthKeyguardMessageArea;
import com.android.settingslib.mobile.MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerDependencies;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerMessageAreaViewModel;
import com.android.systemui.keyguard.ui.viewmodel.AlternateBouncerWindowViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.scrim.ScrimView;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlternateBouncerViewBinder implements CoreStartable {
    public final Lazy alternateBouncerDependencies;
    public ConstraintLayout alternateBouncerView;
    public final Lazy alternateBouncerWindowViewModel;
    public final CoroutineScope applicationScope;
    public final Lazy layoutInflater;
    public final AlternateBouncerViewBinder$onAttachAddBackGestureHandler$1 onAttachAddBackGestureHandler;
    public final Lazy windowManager;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.AlternateBouncerViewBinder$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01671 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ Object this$0;

            public /* synthetic */ C01671(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                int i = this.$r8$classId;
                Unit unit = Unit.INSTANCE;
                switch (i) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        AlternateBouncerViewBinder alternateBouncerViewBinder = (AlternateBouncerViewBinder) this.this$0;
                        MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0.m("alternateBouncerWindowRequired=", "AlternateBouncerViewBinder", zBooleanValue);
                        if (!zBooleanValue) {
                            ConstraintLayout constraintLayout = alternateBouncerViewBinder.alternateBouncerView;
                            if (constraintLayout != null) {
                                alternateBouncerViewBinder.alternateBouncerView = null;
                                if (constraintLayout.isAttachedToWindow()) {
                                    constraintLayout.removeOnAttachStateChangeListener(alternateBouncerViewBinder.onAttachAddBackGestureHandler);
                                    Log.d("AlternateBouncerViewBinder", "Removing alternate bouncer view immediately");
                                    ((WindowManager) alternateBouncerViewBinder.windowManager.get()).removeView(constraintLayout);
                                } else {
                                    AlternateBouncerViewBinder$removeViewFromWindowManager$1$1 alternateBouncerViewBinder$removeViewFromWindowManager$1$1 = new AlternateBouncerViewBinder$removeViewFromWindowManager$1$1();
                                    alternateBouncerViewBinder$removeViewFromWindowManager$1$1.$it = constraintLayout;
                                    alternateBouncerViewBinder$removeViewFromWindowManager$1$1.this$0 = alternateBouncerViewBinder;
                                    VarHandle.storeStoreFence();
                                    constraintLayout.addOnAttachStateChangeListener(alternateBouncerViewBinder$removeViewFromWindowManager$1$1);
                                }
                            }
                            ((AlternateBouncerDependencies) alternateBouncerViewBinder.alternateBouncerDependencies.get()).viewModel.statusBarKeyguardViewManager.hideAlternateBouncer(false);
                        } else {
                            if (alternateBouncerViewBinder.alternateBouncerView == null) {
                                alternateBouncerViewBinder.alternateBouncerView = (ConstraintLayout) ((LayoutInflater) alternateBouncerViewBinder.layoutInflater.get()).inflate(R.layout.alternate_bouncer, (ViewGroup) null, false);
                                Log.d("AlternateBouncerViewBinder", "Adding alternate bouncer view");
                                WindowManager windowManager = (WindowManager) alternateBouncerViewBinder.windowManager.get();
                                ConstraintLayout constraintLayout2 = alternateBouncerViewBinder.alternateBouncerView;
                                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2009, 16777472, -3);
                                layoutParams.setTitle("AlternateBouncerView");
                                layoutParams.setFitInsetsTypes(0);
                                layoutParams.gravity = 51;
                                layoutParams.layoutInDisplayCutoutMode = 3;
                                layoutParams.privateFlags = 536870976;
                                layoutParams.accessibilityTitle = " ";
                                windowManager.addView(constraintLayout2, layoutParams);
                                ConstraintLayout constraintLayout3 = alternateBouncerViewBinder.alternateBouncerView;
                                constraintLayout3.getClass();
                                constraintLayout3.addOnAttachStateChangeListener(alternateBouncerViewBinder.onAttachAddBackGestureHandler);
                            }
                            ConstraintLayout constraintLayout4 = alternateBouncerViewBinder.alternateBouncerView;
                            constraintLayout4.getClass();
                            ((ScrimView) constraintLayout4.requireViewById(R.id.alternate_bouncer_scrim)).setViewAlpha(0.0f);
                            ConstraintLayout constraintLayout5 = alternateBouncerViewBinder.alternateBouncerView;
                            constraintLayout5.getClass();
                            AlternateBouncerDependencies alternateBouncerDependencies = (AlternateBouncerDependencies) alternateBouncerViewBinder.alternateBouncerDependencies.get();
                            RepeatWhenAttachedKt.repeatWhenAttached$default(constraintLayout5, null, new AlternateBouncerViewBinder$optionallyAddUdfpsViews$1(alternateBouncerDependencies.udfpsIconViewModel, constraintLayout5, alternateBouncerDependencies.udfpsAccessibilityOverlayViewModel, alternateBouncerDependencies.logger, null), 3);
                            AuthKeyguardMessageArea authKeyguardMessageArea = (AuthKeyguardMessageArea) constraintLayout5.requireViewById(R.id.alternate_bouncer_message_area);
                            AlternateBouncerMessageAreaViewModel alternateBouncerMessageAreaViewModel = alternateBouncerDependencies.messageAreaViewModel;
                            if (!authKeyguardMessageArea.mIsVisible) {
                                authKeyguardMessageArea.mIsVisible = true;
                                authKeyguardMessageArea.update();
                            }
                            RepeatWhenAttachedKt.repeatWhenAttached$default(authKeyguardMessageArea, null, new AlternateBouncerMessageAreaViewBinder$bind$1(alternateBouncerMessageAreaViewModel, authKeyguardMessageArea, null), 3);
                            RepeatWhenAttachedKt.repeatWhenAttached$default(constraintLayout5, null, new AlternateBouncerViewBinder$bind$1(alternateBouncerDependencies.viewModel, alternateBouncerDependencies.swipeUpAnywhereGestureHandler, alternateBouncerDependencies.tapGestureDetector, alternateBouncerDependencies, (ScrimView) constraintLayout5.requireViewById(R.id.alternate_bouncer_scrim), null), 3);
                            RepeatWhenAttachedKt.repeatWhenAttached$default(constraintLayout5, null, new AlternateBouncerViewBinder$bind$2(constraintLayout5, alternateBouncerDependencies, null), 3);
                        }
                        break;
                    default:
                        ((ScrimView) this.this$0).setViewAlpha(((Number) obj).floatValue());
                        break;
                }
                return unit;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AlternateBouncerViewBinder.this.new AnonymousClass1(continuation);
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
                ChannelFlowTransformLatest channelFlowTransformLatest = ((AlternateBouncerWindowViewModel) AlternateBouncerViewBinder.this.alternateBouncerWindowViewModel.get()).alternateBouncerWindowRequired;
                AlternateBouncerViewBinder alternateBouncerViewBinder = AlternateBouncerViewBinder.this;
                C01671 c01671 = new C01671(0);
                c01671.this$0 = alternateBouncerViewBinder;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (channelFlowTransformLatest.collect(c01671, this) == coroutineSingletons) {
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

    public AlternateBouncerViewBinder(CoroutineScope coroutineScope, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4) {
        this.applicationScope = coroutineScope;
        this.alternateBouncerWindowViewModel = lazy;
        this.alternateBouncerDependencies = lazy2;
        this.windowManager = lazy3;
        this.layoutInflater = lazy4;
        AlternateBouncerViewBinder$onAttachAddBackGestureHandler$1 alternateBouncerViewBinder$onAttachAddBackGestureHandler$1 = new AlternateBouncerViewBinder$onAttachAddBackGestureHandler$1();
        AlternateBouncerViewBinder$onAttachAddBackGestureHandler$1$onBackInvokedCallback$1 alternateBouncerViewBinder$onAttachAddBackGestureHandler$1$onBackInvokedCallback$1 = new AlternateBouncerViewBinder$onAttachAddBackGestureHandler$1$onBackInvokedCallback$1();
        alternateBouncerViewBinder$onAttachAddBackGestureHandler$1$onBackInvokedCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        alternateBouncerViewBinder$onAttachAddBackGestureHandler$1.onBackInvokedCallback = alternateBouncerViewBinder$onAttachAddBackGestureHandler$1$onBackInvokedCallback$1;
        VarHandle.storeStoreFence();
        this.onAttachAddBackGestureHandler = alternateBouncerViewBinder$onAttachAddBackGestureHandler$1;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, "AlternateBouncerViewBinder#alternateBouncerWindowViewModel", null, null, new AnonymousClass1(null), 6);
    }
}
