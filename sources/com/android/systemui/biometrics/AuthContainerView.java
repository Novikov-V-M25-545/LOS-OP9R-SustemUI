package com.android.systemui.biometrics;

import android.animation.Animator;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.hardware.biometrics.IBiometricSysuiReceiver;
import android.hardware.biometrics.PromptInfo;
import android.hardware.face.FaceSensorPropertiesInternal;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.UserManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.window.OnBackInvokedDispatcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.android.app.animation.Interpolators;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.widget.LockPatternUtils;
import com.android.settingslib.bluetooth.BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.FaceSensorInfo;
import com.android.systemui.biometrics.shared.model.FingerprintSensorInfo;
import com.android.systemui.biometrics.shared.model.FingerprintSensorTypeKt;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.biometrics.shared.model.SensorStrength;
import com.android.systemui.biometrics.shared.model.SensorStrengthKt;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.binder.BiometricViewBinder;
import com.android.systemui.biometrics.ui.binder.BiometricViewBinderKt;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import com.android.systemui.compose.ComposeInitializer;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.lifecycle.ViewLifecycleOwner;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import com.android.wm.shell.R;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthContainerView extends LinearLayout implements WakefulnessLifecycle.Observer, CredentialView.Host {
    public final CoroutineScope mApplicationCoroutineScope;
    public final AuthContainerView$$ExternalSyntheticLambda0 mBackCallback;
    public final ImageView mBackgroundView;
    final BiometricCallback mBiometricCallback;
    public final Spaghetti mBiometricView;
    public final Config mConfig;
    int mContainerState;
    public byte[] mCredentialAttestation;
    public final View mCredentialView;
    public final Provider mCredentialViewModelProvider;
    public final Set mFailedModalities;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass151 mFallbackViewModelFactory;
    public final InteractionJankMonitor mInteractionJankMonitor;
    public final ConstraintLayout mLayout;
    public final Interpolator mLinearOutSlowIn;
    public final LockPatternUtils mLockPatternUtils;
    public final MSDLPlayer mMSDLPlayer;
    public final AuthPanelController mPanelController;
    public final View mPanelView;
    public Integer mPendingCallbackReason;
    public final Provider mPromptSelectorInteractorProvider;
    public final PromptViewModel mPromptViewModel;
    public final float mTranslationY;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final WindowManager mWindowManager;
    public final IBinder mWindowToken;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class BiometricCallback implements Spaghetti.Callback {
        public /* synthetic */ AuthContainerView this$0;

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onAuthenticated() {
            this.this$0.animateAway(4, true);
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onAuthenticatedAndConfirmed() {
            this.this$0.animateAway(1, true);
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onButtonNegative() {
            this.this$0.animateAway(2, true);
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onButtonTryAgain() {
            AuthContainerView authContainerView = this.this$0;
            authContainerView.mFailedModalities.clear();
            Config config = authContainerView.mConfig;
            IBiometricSysuiReceiver currentReceiver = config.mCallback.getCurrentReceiver(config.mRequestId);
            if (currentReceiver == null) {
                Log.w("AuthController", "Skip onTryAgainPressed");
                return;
            }
            try {
                currentReceiver.onTryAgainPressed();
            } catch (RemoteException e) {
                Log.e("AuthController", "RemoteException when handling try again", e);
            }
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onContentViewMoreOptionsButtonPressed() {
            this.this$0.animateAway(8, true);
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onError() {
            this.this$0.animateAway(5, true);
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onFallbackOptionPressed(int i) {
            this.this$0.animateAway(i + 20, true);
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onPauseAuthentication() {
            Config config = this.this$0.mConfig;
            IBiometricSysuiReceiver currentReceiver = config.mCallback.getCurrentReceiver(config.mRequestId);
            if (currentReceiver == null) {
                Log.e("AuthController", "onPauseAuthentication: Receiver is null");
                return;
            }
            try {
                currentReceiver.onPauseAuthentication();
            } catch (RemoteException e) {
                Log.e("AuthController", "RemoteException when sending onPauseAuthentication", e);
            }
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onResumeAuthentication() {
            Config config = this.this$0.mConfig;
            IBiometricSysuiReceiver currentReceiver = config.mCallback.getCurrentReceiver(config.mRequestId);
            if (currentReceiver == null) {
                Log.e("AuthController", "onResumeAuthentication: Receiver is null");
                return;
            }
            try {
                currentReceiver.onResumeAuthentication();
            } catch (RemoteException e) {
                Log.e("AuthController", "RemoteException when sending onResumeAuthentication", e);
            }
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onStartDelayedFingerprintSensor() {
            Config config = this.this$0.mConfig;
            IBiometricSysuiReceiver currentReceiver = config.mCallback.getCurrentReceiver(config.mRequestId);
            if (currentReceiver == null) {
                Log.e("AuthController", "onStartUdfpsNow: Receiver is null");
                return;
            }
            try {
                currentReceiver.onStartFingerprintNow();
            } catch (RemoteException e) {
                Log.e("AuthController", "RemoteException when sending onStartFingerprintNow", e);
            }
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onUseDeviceCredential() {
            Config config = this.this$0.mConfig;
            IBiometricSysuiReceiver currentReceiver = config.mCallback.getCurrentReceiver(config.mRequestId);
            if (currentReceiver == null) {
                Log.w("AuthController", "Skip onDeviceCredentialPressed");
                return;
            }
            try {
                currentReceiver.onDeviceCredentialPressed();
            } catch (RemoteException e) {
                Log.e("AuthController", "RemoteException when handling credential button", e);
            }
        }

        @Override // com.android.systemui.biometrics.ui.binder.Spaghetti.Callback
        public final void onUserCanceled() {
            AuthContainerView authContainerView = this.this$0;
            authContainerView.sendEarlyUserCanceled();
            authContainerView.animateAway(3, true);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Config {
        public AuthController mCallback;
        public Context mContext;
        public String mOpPackageName;
        public long mOperationId;
        public PromptInfo mPromptInfo;
        public long mRequestId;
        public boolean mRequireConfirmation;
        public int[] mSensorIds;
        public boolean mSkipIntro;
        public int mUserId;
    }

    public AuthContainerView(Config config, CoroutineScope coroutineScope, List list, List list2, WakefulnessLifecycle wakefulnessLifecycle, UserManager userManager, LockPatternUtils lockPatternUtils, InteractionJankMonitor interactionJankMonitor, Provider provider, PromptViewModel promptViewModel, Provider provider2, VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass151 anonymousClass151) {
        FaceSensorInfo faceSensorInfo;
        int i;
        super(config.mContext);
        this.mWindowToken = new Binder();
        this.mContainerState = 0;
        this.mFailedModalities = new HashSet();
        AuthContainerView$$ExternalSyntheticLambda0 authContainerView$$ExternalSyntheticLambda0 = new AuthContainerView$$ExternalSyntheticLambda0();
        authContainerView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBackCallback = authContainerView$$ExternalSyntheticLambda0;
        this.mConfig = config;
        this.mLockPatternUtils = lockPatternUtils;
        int credentialOwnerProfile = userManager.getCredentialOwnerProfile(config.mUserId);
        this.mWindowManager = WindowManagerUtils.getWindowManager(getContext());
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mApplicationCoroutineScope = coroutineScope;
        this.mPromptViewModel = promptViewModel;
        this.mFallbackViewModelFactory = anonymousClass151;
        this.mTranslationY = getResources().getDimension(R.dimen.biometric_dialog_animation_translation_offset);
        this.mLinearOutSlowIn = Interpolators.LINEAR_OUT_SLOW_IN;
        BiometricCallback biometricCallback = new BiometricCallback();
        biometricCallback.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBiometricCallback = biometricCallback;
        this.mMSDLPlayer = mSDLPlayer;
        config.mContext.getPackageManager().hasSystemFeature("android.hardware.type.watch");
        FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternalFindFirstSensorProperties = Utils.findFirstSensorProperties(list, config.mSensorIds);
        FingerprintSensorInfo fingerprintSensorInfo = fingerprintSensorPropertiesInternalFindFirstSensorProperties != null ? new FingerprintSensorInfo(FingerprintSensorTypeKt.toSensorType(fingerprintSensorPropertiesInternalFindFirstSensorProperties.sensorType), SensorStrengthKt.toSensorStrength(fingerprintSensorPropertiesInternalFindFirstSensorProperties.sensorStrength)) : null;
        FaceSensorPropertiesInternal faceSensorPropertiesInternalFindFirstSensorProperties = Utils.findFirstSensorProperties(list2, config.mSensorIds);
        if (faceSensorPropertiesInternalFindFirstSensorProperties != null) {
            int i2 = faceSensorPropertiesInternalFindFirstSensorProperties.sensorId;
            SensorStrength sensorStrength = SensorStrengthKt.toSensorStrength(faceSensorPropertiesInternalFindFirstSensorProperties.sensorStrength);
            faceSensorInfo = new FaceSensorInfo();
            faceSensorInfo.id = i2;
            faceSensorInfo.strength = sensorStrength;
            VarHandle.storeStoreFence();
        } else {
            faceSensorInfo = null;
        }
        BiometricModalities biometricModalities = new BiometricModalities(fingerprintSensorInfo, faceSensorInfo);
        boolean z = ((LinearLayout) this).mContext.getResources().getConfiguration().orientation == 2;
        this.mPromptSelectorInteractorProvider = provider;
        ((PromptSelectorInteractorImpl) provider.get()).setPrompt(config.mPromptInfo, config.mUserId, config.mRequestId, biometricModalities, config.mOperationId, config.mOpPackageName, false, z, !config.mSkipIntro);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(((LinearLayout) this).mContext);
        PromptKind promptKind = (PromptKind) promptViewModel.promptKind.$$delegate_0.getValue();
        promptKind.getClass();
        promptKind.getClass();
        PromptKind.Biometric biometric = promptKind instanceof PromptKind.Biometric ? (PromptKind.Biometric) promptKind : null;
        if ((biometric != null ? biometric.paneType : null) == PromptKind.Biometric.PaneType.TWO_PANE_LANDSCAPE) {
            this.mLayout = (ConstraintLayout) layoutInflaterFrom.inflate(R.layout.biometric_prompt_two_pane_layout, (ViewGroup) this, false);
        } else {
            this.mLayout = (ConstraintLayout) layoutInflaterFrom.inflate(R.layout.biometric_prompt_one_pane_layout, (ViewGroup) this, false);
        }
        this.mLayout.findViewById(R.id.auth_screen).setVisibility(8);
        addView(this.mLayout);
        ImageView imageView = (ImageView) this.mLayout.findViewById(R.id.background);
        this.mBackgroundView = imageView;
        View viewFindViewById = this.mLayout.findViewById(R.id.panel);
        this.mPanelView = viewFindViewById;
        Context context = ((LinearLayout) this).mContext;
        AuthPanelController authPanelController = new AuthPanelController();
        authPanelController.mPosition = 1;
        authPanelController.mContext = context;
        authPanelController.mPanelView = viewFindViewById;
        authPanelController.mCornerRadius = context.getResources().getDimension(R.dimen.biometric_dialog_corner_size);
        authPanelController.mMargin = (int) context.getResources().getDimension(R.dimen.biometric_dialog_border_padding);
        viewFindViewById.setOutlineProvider(authPanelController);
        viewFindViewById.setClipToOutline(true);
        VarHandle.storeStoreFence();
        this.mPanelController = authPanelController;
        this.mInteractionJankMonitor = interactionJankMonitor;
        this.mCredentialViewModelProvider = provider2;
        ConstraintLayout constraintLayout = this.mLayout;
        this.mBiometricView = BiometricViewBinder.bind(constraintLayout, promptViewModel, getJankListener$1(constraintLayout, "transit", 450L), imageView, biometricCallback, coroutineScope, vibratorHelper, mSDLPlayer);
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(((LinearLayout) this).mContext);
        PromptKind credentialType = Utils.getCredentialType(lockPatternUtils, credentialOwnerProfile);
        boolean z2 = credentialType instanceof PromptKind.Pattern;
        if (z2) {
            i = R.layout.auth_credential_pattern_view;
        } else if (credentialType instanceof PromptKind.Pin) {
            i = R.layout.auth_credential_pin_view;
        } else {
            if (!(credentialType instanceof PromptKind.Password)) {
                throw new IllegalStateException("Unknown credential type: " + credentialType);
            }
            i = R.layout.auth_credential_password_view;
        }
        FrameLayout frameLayout = (FrameLayout) this.mLayout.findViewById(R.id.credential_view);
        this.mCredentialView = layoutInflaterFrom2.inflate(i, (ViewGroup) frameLayout, false);
        ((CredentialView) this.mCredentialView).init((CredentialViewModel) provider2.get(), this, authPanelController, biometricCallback);
        if (z2) {
            this.mCredentialView.findViewById(R.id.lockPattern).setLockPatternSize(lockPatternUtils.getLockPatternSize(config.mUserId));
        }
        frameLayout.addView(this.mCredentialView);
        AuthContainerView$$ExternalSyntheticLambda1 authContainerView$$ExternalSyntheticLambda1 = new AuthContainerView$$ExternalSyntheticLambda1();
        authContainerView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        setOnKeyListener(authContainerView$$ExternalSyntheticLambda1);
        setImportantForAccessibility(2);
        requestFocus();
    }

    public static WindowManager.LayoutParams getLayoutParams(IBinder iBinder, CharSequence charSequence, boolean z) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2009, 17309698, -3);
        layoutParams.privateFlags |= 16;
        layoutParams.setFitInsetsTypes(layoutParams.getFitInsetsTypes() & (~WindowInsets.Type.ime()) & (~WindowInsets.Type.systemBars()));
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.setTitle("BiometricPrompt");
        if (z) {
            charSequence = " ";
        }
        layoutParams.accessibilityTitle = charSequence;
        layoutParams.dimAmount = 0.5f;
        layoutParams.token = iBinder;
        return layoutParams;
    }

    public final void animateAway(int i, boolean z) {
        int i2 = this.mContainerState;
        if (i2 == 1) {
            Log.w("AuthContainerView", "startDismiss(): waiting for onDialogAnimatedIn");
            this.mContainerState = 2;
            return;
        }
        if (i2 == 4) {
            Log.w("AuthContainerView", "Already dismissing, sendReason: " + z + " reason: " + i);
            return;
        }
        this.mContainerState = 4;
        if (isAttachedToWindow() && getRootWindowInsets().isVisible(WindowInsets.Type.ime())) {
            getWindowInsetsController().hide(WindowInsets.Type.ime());
        }
        if (z) {
            this.mPendingCallbackReason = Integer.valueOf(i);
        } else {
            this.mPendingCallbackReason = null;
        }
        AuthContainerView$$ExternalSyntheticLambda2 authContainerView$$ExternalSyntheticLambda2 = new AuthContainerView$$ExternalSyntheticLambda2(0);
        authContainerView$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mConfig.getClass();
        AuthContainerView$$ExternalSyntheticLambda3 authContainerView$$ExternalSyntheticLambda3 = new AuthContainerView$$ExternalSyntheticLambda3();
        authContainerView$$ExternalSyntheticLambda3.f$0 = this;
        authContainerView$$ExternalSyntheticLambda3.f$2 = authContainerView$$ExternalSyntheticLambda2;
        VarHandle.storeStoreFence();
        postOnAnimation(authContainerView$$ExternalSyntheticLambda3);
    }

    public final void dismissWithoutCallback() {
        if (this.mContainerState == 1) {
            View view = this.mCredentialView;
            if (view != null && view.isAttachedToWindow()) {
                this.mCredentialView.animate().cancel();
            }
            this.mPanelView.animate().cancel();
            ViewPropertyAnimator viewPropertyAnimatorAnimate = this.mBiometricView.view.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            animate().cancel();
            onDialogAnimatedIn();
        }
        removeWindowIfAttached();
    }

    public final AnonymousClass1 getJankListener$1(View view, String str, long j) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$v = view;
        anonymousClass1.val$type = str;
        anonymousClass1.val$timeout = j;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ComposeInitializer.onAttachedToWindow$default(ComposeInitializer.INSTANCE, this);
        super.onAttachedToWindow();
        WindowInsetsController windowInsetsController = getWindowInsetsController();
        if (windowInsetsController != null && (getResources().getConfiguration().uiMode & 48) != 32) {
            windowInsetsController.setSystemBarsAppearance(16, 16);
        }
        if (this.mContainerState == 4) {
            return;
        }
        this.mWakefulnessLifecycle.mObservers.add(this);
        if (this.mConfig.mSkipIntro) {
            this.mContainerState = 3;
        } else {
            this.mContainerState = 1;
            setY(this.mTranslationY);
            setAlpha(0.0f);
            this.mConfig.getClass();
            AuthContainerView$$ExternalSyntheticLambda2 authContainerView$$ExternalSyntheticLambda2 = new AuthContainerView$$ExternalSyntheticLambda2(1);
            authContainerView$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            postOnAnimation(authContainerView$$ExternalSyntheticLambda2);
        }
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = findOnBackInvokedDispatcher();
        if (onBackInvokedDispatcherFindOnBackInvokedDispatcher != null) {
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, this.mBackCallback);
        }
    }

    public void onBackInvoked() {
        sendEarlyUserCanceled();
        animateAway(3, true);
    }

    public final void onCredentialAttemptsRemaining(int i, String str) {
        if (i == 1) {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(((LinearLayout) this).mContext).setTitle(R.string.biometric_dialog_last_attempt_before_wipe_dialog_title).setMessage(str).setPositiveButton(android.R.string.ok, (DialogInterface.OnClickListener) null).create();
            alertDialogCreate.getWindow().setType(2009);
            alertDialogCreate.show();
        } else if (i <= 0) {
            AlertDialog.Builder positiveButton = new AlertDialog.Builder(((LinearLayout) this).mContext).setMessage(str).setPositiveButton(R.string.failed_attempts_now_wiping_dialog_dismiss, (DialogInterface.OnClickListener) null);
            AuthContainerView$$ExternalSyntheticLambda7 authContainerView$$ExternalSyntheticLambda7 = new AuthContainerView$$ExternalSyntheticLambda7();
            authContainerView$$ExternalSyntheticLambda7.f$0 = this;
            VarHandle.storeStoreFence();
            AlertDialog alertDialogCreate2 = positiveButton.setOnDismissListener(authContainerView$$ExternalSyntheticLambda7).create();
            alertDialogCreate2.getWindow().setType(2009);
            alertDialogCreate2.show();
        }
    }

    public final void onCredentialMatched(boolean z, byte[] bArr) {
        this.mCredentialAttestation = bArr;
        if (z) {
            animateAway(7, true);
            return;
        }
        ((PromptSelectorInteractorImpl) this.mPromptSelectorInteractorProvider.get()).onSwitchToAuth();
        Config config = this.mConfig;
        IBiometricSysuiReceiver currentReceiver = config.mCallback.getCurrentReceiver(config.mRequestId);
        if (currentReceiver == null) {
            Log.e("AuthController", "onResumeAuthentication: Receiver is null");
            return;
        }
        try {
            currentReceiver.onResumeAuthentication();
        } catch (RemoteException e) {
            Log.e("AuthController", "RemoteException when sending onResumeAuthentication", e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (findOnBackInvokedDispatcher() != null) {
            findOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.mBackCallback);
        }
        super.onDetachedFromWindow();
        ((ViewLifecycleOwner) ViewTreeLifecycleOwner.get(this)).onDestroy();
        setTag(R.id.view_tree_lifecycle_owner, null);
        setTag(R.id.view_tree_saved_state_registry_owner, null);
        this.mWakefulnessLifecycle.mObservers.remove(this);
    }

    public final void onDialogAnimatedIn() {
        int i = this.mContainerState;
        if (i == 2) {
            Log.d("AuthContainerView", "onDialogAnimatedIn(): mPendingDismissDialog=true, dismissing now");
            animateAway(3, true);
            return;
        }
        if (i == 4 || i == 5) {
            BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0.m(new StringBuilder("onDialogAnimatedIn(): ignore, already animating out or gone - state: "), this.mContainerState, "AuthContainerView");
            return;
        }
        this.mContainerState = 3;
        Spaghetti spaghetti = this.mBiometricView;
        if (spaghetti != null) {
            boolean z = spaghetti.modalities.getHasFaceAndFingerprint() && !this.mConfig.mRequireConfirmation;
            Config config = this.mConfig;
            AuthController authController = config.mCallback;
            long j = config.mRequestId;
            boolean z2 = !z;
            IBiometricSysuiReceiver currentReceiver = authController.getCurrentReceiver(j);
            if (currentReceiver == null) {
                Log.w("AuthController", "Skip onDialogAnimatedIn");
            } else {
                try {
                    currentReceiver.onDialogAnimatedIn(z2);
                } catch (RemoteException e) {
                    Log.e("AuthController", "RemoteException when sending onDialogAnimatedIn", e);
                }
            }
            Spaghetti spaghetti2 = this.mBiometricView;
            PromptViewModel promptViewModel = spaghetti2.viewModel;
            if (z) {
                PromptViewModel.showAuthenticating$default(promptViewModel, null, 3);
            } else {
                promptViewModel.ensureFingerprintHasStarted(false);
                PromptViewModel.showAuthenticating$default(promptViewModel, BiometricViewBinderKt.access$asDefaultHelpMessage(spaghetti2.modalities, spaghetti2.applicationContext), 2);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        AuthPanelController authPanelController = this.mPanelController;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        authPanelController.mContainerWidth = measuredWidth;
        authPanelController.mContainerHeight = measuredHeight;
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
        animateAway(3, true);
    }

    public final void removeWindowIfAttached() {
        Log.d("AuthContainerView", "pendingCallback: " + this.mPendingCallbackReason);
        Integer num = this.mPendingCallbackReason;
        if (num != null) {
            AuthController authController = this.mConfig.mCallback;
            int iIntValue = num.intValue();
            byte[] bArr = this.mCredentialAttestation;
            long j = this.mConfig.mRequestId;
            authController.cancelSecondaryDisplayToast();
            AuthContainerView authContainerView = authController.mCurrentDialog;
            if (authContainerView == null || j == authContainerView.mConfig.mRequestId) {
                IBiometricSysuiReceiver iBiometricSysuiReceiver = authController.mReceiver;
                if (iBiometricSysuiReceiver == null) {
                    Log.e("AuthController", "sendResultAndCleanUp: Receiver is null");
                } else {
                    try {
                        iBiometricSysuiReceiver.onDialogDismissed(iIntValue, bArr);
                    } catch (RemoteException e) {
                        Log.w("AuthController", "Remote exception", e);
                    }
                    if (authController.mCurrentDialog == null) {
                        Log.w("AuthController", "Dialog already dismissed");
                    }
                    Iterator it = ((HashSet) authController.mCallbacks).iterator();
                    while (it.hasNext()) {
                        ((AuthController.Callback) it.next()).onBiometricPromptDismissed(iIntValue);
                    }
                    authController.mReceiver = null;
                    authController.mCurrentDialog = null;
                }
            } else {
                Log.w("AuthController", "requestId doesn't match, skip onDismissed");
            }
            this.mPendingCallbackReason = null;
        }
        if (this.mContainerState == 5) {
            return;
        }
        this.mContainerState = 5;
        if (isAttachedToWindow()) {
            this.mWindowManager.removeViewImmediate(this);
        }
    }

    public final void sendEarlyUserCanceled() {
        Config config = this.mConfig;
        IBiometricSysuiReceiver currentReceiver = config.mCallback.getCurrentReceiver(config.mRequestId);
        if (currentReceiver == null) {
            Log.w("AuthController", "Skip onSystemEvent");
            return;
        }
        try {
            currentReceiver.onSystemEvent(1);
        } catch (RemoteException e) {
            Log.e("AuthController", "RemoteException when sending system event", e);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.AuthContainerView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Animator.AnimatorListener {
        public /* synthetic */ AuthContainerView this$0;
        public /* synthetic */ long val$timeout;
        public /* synthetic */ String val$type;
        public /* synthetic */ View val$v;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            if (this.val$v.isAttachedToWindow()) {
                this.this$0.mInteractionJankMonitor.cancel(56);
            } else {
                Log.w("AuthContainerView", "Un-attached view should not cancel Jank trace.");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.val$v.isAttachedToWindow()) {
                this.this$0.mInteractionJankMonitor.end(56);
            } else {
                Log.w("AuthContainerView", "Un-attached view should not end Jank trace.");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            if (this.val$v.isAttachedToWindow()) {
                this.this$0.mInteractionJankMonitor.begin(InteractionJankMonitor.Configuration.Builder.withView(56, this.val$v).setTag(this.val$type).setTimeout(this.val$timeout));
            } else {
                Log.w("AuthContainerView", "Un-attached view should not begin Jank trace.");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }
}
