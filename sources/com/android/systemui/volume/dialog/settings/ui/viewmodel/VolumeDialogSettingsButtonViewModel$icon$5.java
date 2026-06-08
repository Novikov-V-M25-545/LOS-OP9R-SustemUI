package com.android.systemui.volume.dialog.settings.ui.viewmodel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.utils.LottieValueAnimator;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VolumeDialogSettingsButtonViewModel$icon$5 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VolumeDialogSettingsButtonViewModel$icon$5 volumeDialogSettingsButtonViewModel$icon$5 = new VolumeDialogSettingsButtonViewModel$icon$5(3, (Continuation) obj3);
        volumeDialogSettingsButtonViewModel$icon$5.L$0 = (Drawable) obj;
        volumeDialogSettingsButtonViewModel$icon$5.L$1 = (Drawable) obj2;
        return volumeDialogSettingsButtonViewModel$icon$5.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v5, types: [android.animation.Animator$AnimatorListener, com.android.systemui.volume.dialog.settings.ui.viewmodel.VolumeDialogSettingsButtonViewModelKt$awaitFinish$2$listener$1] */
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
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Drawable drawable = (Drawable) this.L$0;
        Drawable drawable2 = (Drawable) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final LottieDrawable lottieDrawable = drawable instanceof LottieDrawable ? (LottieDrawable) drawable : null;
            if (lottieDrawable != null) {
                this.L$0 = null;
                this.L$1 = drawable2;
                this.label = 1;
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                cancellableContinuationImpl.initCancellability();
                LottieValueAnimator lottieValueAnimator = lottieDrawable.animator;
                boolean z = lottieValueAnimator == null ? false : lottieValueAnimator.running;
                Object obj2 = Unit.INSTANCE;
                if (z) {
                    ?? r6 = new AnimatorListenerAdapter() { // from class: com.android.systemui.volume.dialog.settings.ui.viewmodel.VolumeDialogSettingsButtonViewModelKt$awaitFinish$2$listener$1
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            cancellableContinuationImpl.resumeWith(Unit.INSTANCE);
                            lottieDrawable.animator.removeListener(this);
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            cancellableContinuationImpl.resumeWith(Unit.INSTANCE);
                            lottieDrawable.animator.removeListener(this);
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            cancellableContinuationImpl.resumeWith(Unit.INSTANCE);
                            lottieDrawable.animator.removeListener(this);
                        }
                    };
                    lottieDrawable.animator.addListener(r6);
                    VolumeDialogSettingsButtonViewModelKt$awaitFinish$2$1 volumeDialogSettingsButtonViewModelKt$awaitFinish$2$1 = new VolumeDialogSettingsButtonViewModelKt$awaitFinish$2$1();
                    volumeDialogSettingsButtonViewModelKt$awaitFinish$2$1.$this_awaitFinish = lottieDrawable;
                    volumeDialogSettingsButtonViewModelKt$awaitFinish$2$1.$listener = r6;
                    VarHandle.storeStoreFence();
                    cancellableContinuationImpl.invokeOnCancellation(volumeDialogSettingsButtonViewModelKt$awaitFinish$2$1);
                } else {
                    cancellableContinuationImpl.resumeWith(obj2);
                }
                Object result = cancellableContinuationImpl.getResult();
                if (result == coroutineSingletons) {
                    obj2 = result;
                }
                if (obj2 == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        LottieDrawable lottieDrawable2 = drawable2 instanceof LottieDrawable ? (LottieDrawable) drawable2 : null;
        if (lottieDrawable2 != null) {
            lottieDrawable2.start();
        }
        return drawable2;
    }
}
