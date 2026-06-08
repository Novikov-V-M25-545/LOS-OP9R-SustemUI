package com.android.systemui.biometrics;

import android.util.Log;
import android.view.ViewPropertyAnimator;
import com.android.systemui.biometrics.data.repository.PromptRepositoryImpl;
import com.android.systemui.biometrics.domain.interactor.BiometricPromptView;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.PromptKind;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AuthContainerView$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AuthContainerView f$0;

    public /* synthetic */ AuthContainerView$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        AuthContainerView authContainerView = this.f$0;
        switch (i) {
            case 0:
                authContainerView.setVisibility(4);
                PromptSelectorInteractorImpl promptSelectorInteractorImpl = (PromptSelectorInteractorImpl) authContainerView.mPromptSelectorInteractorProvider.get();
                long j = authContainerView.mConfig.mRequestId;
                PromptRepositoryImpl promptRepositoryImpl = promptSelectorInteractorImpl.promptRepository;
                Long l = (Long) promptRepositoryImpl.requestId.$$delegate_0.getValue();
                if (l != null && l.longValue() == j) {
                    StateFlowImpl stateFlowImpl = promptSelectorInteractorImpl._currentView;
                    BiometricPromptView biometricPromptView = BiometricPromptView.BIOMETRIC;
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, biometricPromptView);
                }
                StateFlowImpl stateFlowImpl2 = promptRepositoryImpl._requestId;
                Long l2 = (Long) stateFlowImpl2.getValue();
                if (l2 != null && j == l2.longValue()) {
                    promptRepositoryImpl._promptInfo.setValue(null);
                    promptRepositoryImpl._userId.setValue(null);
                    StateFlowImpl stateFlowImpl3 = promptRepositoryImpl._modalities;
                    BiometricModalities biometricModalities = new BiometricModalities(null, null);
                    stateFlowImpl3.getClass();
                    stateFlowImpl3.updateState(null, biometricModalities);
                    stateFlowImpl2.setValue(null);
                    promptRepositoryImpl._challenge.setValue(null);
                    StateFlowImpl stateFlowImpl4 = promptRepositoryImpl._promptKind;
                    stateFlowImpl4.getClass();
                    stateFlowImpl4.updateState(null, PromptKind.None.INSTANCE);
                    promptRepositoryImpl._opPackageName.setValue(null);
                } else {
                    Log.w("PromptRepositoryImpl", "Ignoring unsetPrompt - requestId mismatch");
                }
                authContainerView.removeWindowIfAttached();
                break;
            case 1:
                ViewPropertyAnimator listener = authContainerView.animate().alpha(1.0f).translationY(0.0f).setDuration(250L).setInterpolator(authContainerView.mLinearOutSlowIn).withLayer().setListener(authContainerView.getJankListener$1(authContainerView, "show", 250L));
                AuthContainerView$$ExternalSyntheticLambda2 authContainerView$$ExternalSyntheticLambda2 = new AuthContainerView$$ExternalSyntheticLambda2(2);
                authContainerView$$ExternalSyntheticLambda2.f$0 = authContainerView;
                VarHandle.storeStoreFence();
                listener.withEndAction(authContainerView$$ExternalSyntheticLambda2).start();
                break;
            default:
                authContainerView.onDialogAnimatedIn();
                break;
        }
    }
}
