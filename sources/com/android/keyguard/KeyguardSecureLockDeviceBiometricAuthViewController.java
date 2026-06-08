package com.android.keyguard;

import android.content.res.ColorStateList;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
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

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSecureLockDeviceBiometricAuthViewController extends KeyguardInputViewController {
    public SecureLockDeviceInteractor secureLockDeviceInteractor;
    public DaggerReferenceGlobalRootComponent.KeyguardBouncerComponentImpl.SwitchingProvider.AnonymousClass1 secureLockDeviceViewModelFactory;
    public KeyguardSecureLockDeviceBiometricAuthView view;

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardSecureLockDeviceBiometricAuthViewController$onInit$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ ComposeView $composeView;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.keyguard.KeyguardSecureLockDeviceBiometricAuthViewController$onInit$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C00361 extends SuspendLambda implements Function2 {
            final /* synthetic */ ComposeView $composeView;
            int label;
            final /* synthetic */ KeyguardSecureLockDeviceBiometricAuthViewController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00361(KeyguardSecureLockDeviceBiometricAuthViewController keyguardSecureLockDeviceBiometricAuthViewController, ComposeView composeView, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyguardSecureLockDeviceBiometricAuthViewController;
                this.$composeView = composeView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00361(this.this$0, this.$composeView, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C00361 c00361 = (C00361) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c00361.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.view.addView(this.$composeView);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ComposeView composeView, Continuation continuation) {
            super(3, continuation);
            this.$composeView = composeView;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = KeyguardSecureLockDeviceBiometricAuthViewController.this.new AnonymousClass1(this.$composeView, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new C00361(KeyguardSecureLockDeviceBiometricAuthViewController.this, this.$composeView, null), 3);
            return Unit.INSTANCE;
        }
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final int getInitialMessageResId() {
        return 0;
    }

    @Override // com.android.keyguard.KeyguardSecurityView
    public final boolean needsInput() {
        return false;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        this.mEmergencyButtonController.init();
        ComposeView composeView = new ComposeView(this.mView.getContext(), null, 0, 6, null);
        composeView.setId(R.id.secure_lock_device_biometric_auth_content);
        KeyguardSecureLockDeviceBiometricAuthViewController$$ExternalSyntheticLambda0 keyguardSecureLockDeviceBiometricAuthViewController$$ExternalSyntheticLambda0 = new KeyguardSecureLockDeviceBiometricAuthViewController$$ExternalSyntheticLambda0();
        keyguardSecureLockDeviceBiometricAuthViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(1013548265, true, keyguardSecureLockDeviceBiometricAuthViewController$$ExternalSyntheticLambda0));
        RepeatWhenAttachedKt.repeatWhenAttached$default(this.view, null, new AnonymousClass1(composeView, null), 3);
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final boolean startDisappearAnimation(Runnable runnable) {
        this.secureLockDeviceInteractor.disappearAnimationFinishedRunnable = runnable;
        return true;
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final void updateMessageAreaVisibility() {
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final void showMessage(CharSequence charSequence, ColorStateList colorStateList, boolean z) {
    }
}
