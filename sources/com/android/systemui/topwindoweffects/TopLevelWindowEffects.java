package com.android.systemui.topwindoweffects;

import android.os.Handler;
import androidx.core.animation.Interpolator;
import androidx.core.animation.ValueAnimator;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.topui.TopUiController;
import com.android.systemui.topwindoweffects.data.repository.InvocationEffectPreferencesImpl;
import com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepositoryImpl;
import com.android.systemui.topwindoweffects.domain.interactor.PowerButtonSemantics;
import com.android.systemui.topwindoweffects.domain.interactor.SqueezeEffectInteractor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TopLevelWindowEffects implements CoreStartable {
    public ValueAnimator animator;
    public final Optional appZoomOutOptional;
    public final CoroutineScope applicationScope;
    public final Lazy hapticPlayer$delegate;
    public boolean isAnimationInterruptible = true;
    public final Handler mainHandler;
    public final SqueezeEffectInteractor squeezeEffectInteractor;
    public float squeezeProgress;
    public final TopUiController topUiController;

    /* JADX INFO: renamed from: com.android.systemui.topwindoweffects.TopLevelWindowEffects$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.topwindoweffects.TopLevelWindowEffects$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C04611 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ TopLevelWindowEffects this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04611(TopLevelWindowEffects topLevelWindowEffects, Continuation continuation) {
                super(2, continuation);
                this.this$0 = topLevelWindowEffects;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C04611 c04611 = new C04611(this.this$0, continuation);
                c04611.L$0 = obj;
                return c04611;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04611) create((PowerButtonSemantics) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:33:0x0090, code lost:
            
                if (com.android.systemui.topwindoweffects.TopLevelWindowEffects.access$startSqueeze(r7, true, r6) == r1) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x009e, code lost:
            
                if (com.android.systemui.topwindoweffects.TopLevelWindowEffects.access$startSqueeze(r0, false, r6) == r1) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x00a0, code lost:
            
                return r1;
             */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = r6.L$0
                    com.android.systemui.topwindoweffects.domain.interactor.PowerButtonSemantics r0 = (com.android.systemui.topwindoweffects.domain.interactor.PowerButtonSemantics) r0
                    kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r2 = r6.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L1e
                    if (r2 == r4) goto L19
                    if (r2 != r3) goto L11
                    goto L19
                L11:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L19:
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto La1
                L1e:
                    kotlin.ResultKt.throwOnFailure(r7)
                    int r7 = r0.ordinal()
                    r0 = 0
                    r2 = 0
                    if (r7 == 0) goto L93
                    if (r7 == r4) goto L86
                    if (r7 == r3) goto L48
                    r0 = 3
                    if (r7 != r0) goto L42
                    com.android.systemui.topwindoweffects.TopLevelWindowEffects r6 = r6.this$0
                    kotlin.Lazy r6 = r6.hapticPlayer$delegate
                    java.lang.Object r6 = r6.getValue()
                    com.android.systemui.topwindoweffects.ui.viewmodel.SqueezeEffectHapticPlayer r6 = (com.android.systemui.topwindoweffects.ui.viewmodel.SqueezeEffectHapticPlayer) r6
                    if (r6 == 0) goto La1
                    com.android.systemui.topwindoweffects.ui.viewmodel.SqueezeEffectHapticsBuilder$SqueezeEffectHaptics r7 = r6.defaultAssistantEffect
                    r6.vibrate(r7)
                    goto La1
                L42:
                    kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
                    r6.<init>()
                    throw r6
                L48:
                    r7 = r0
                    com.android.systemui.topwindoweffects.TopLevelWindowEffects r0 = r6.this$0
                    boolean r6 = r0.isAnimationInterruptible
                    if (r6 == 0) goto La1
                    androidx.core.animation.ValueAnimator r6 = r0.animator
                    if (r6 == 0) goto La1
                    kotlin.Lazy r6 = r0.hapticPlayer$delegate
                    java.lang.Object r6 = r6.getValue()
                    com.android.systemui.topwindoweffects.ui.viewmodel.SqueezeEffectHapticPlayer r6 = (com.android.systemui.topwindoweffects.ui.viewmodel.SqueezeEffectHapticPlayer) r6
                    if (r6 == 0) goto L6b
                    kotlinx.coroutines.StandaloneCoroutine r1 = r6.vibrationJob
                    if (r1 == 0) goto L64
                    r1.cancel(r2)
                L64:
                    r6.vibrationJob = r2
                    com.android.systemui.statusbar.VibratorHelper r6 = r6.vibratorHelper
                    r6.cancel()
                L6b:
                    com.android.systemui.topwindoweffects.domain.interactor.SqueezeEffectInteractor r6 = r0.squeezeEffectInteractor
                    com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepositoryImpl r6 = r6.squeezeEffectRepository
                    com.android.systemui.topwindoweffects.data.repository.InvocationEffectPreferencesImpl r6 = r6.preferences
                    long r2 = r6.getOutwardAnimationDurationMillis()
                    androidx.core.animation.PathInterpolator r4 = com.android.app.animation.InterpolatorsAndroidX.EMPHASIZED
                    com.android.systemui.topwindoweffects.TopLevelWindowEffects$$ExternalSyntheticLambda2 r5 = new com.android.systemui.topwindoweffects.TopLevelWindowEffects$$ExternalSyntheticLambda2
                    r5.<init>(r7)
                    r5.f$0 = r0
                    java.lang.invoke.VarHandle.storeStoreFence()
                    r1 = 0
                    r0.animateSqueezeProgressTo(r1, r2, r4, r5)
                    goto La1
                L86:
                    com.android.systemui.topwindoweffects.TopLevelWindowEffects r7 = r6.this$0
                    r6.L$0 = r2
                    r6.label = r4
                    java.lang.Object r6 = com.android.systemui.topwindoweffects.TopLevelWindowEffects.access$startSqueeze(r7, r4, r6)
                    if (r6 != r1) goto La1
                    goto La0
                L93:
                    r7 = r0
                    com.android.systemui.topwindoweffects.TopLevelWindowEffects r0 = r6.this$0
                    r6.L$0 = r2
                    r6.label = r3
                    java.lang.Object r6 = com.android.systemui.topwindoweffects.TopLevelWindowEffects.access$startSqueeze(r0, r7, r6)
                    if (r6 != r1) goto La1
                La0:
                    return r1
                La1:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.topwindoweffects.TopLevelWindowEffects.AnonymousClass1.C04611.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TopLevelWindowEffects.this.new AnonymousClass1(continuation);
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
                TopLevelWindowEffects topLevelWindowEffects = TopLevelWindowEffects.this;
                Flow flow = topLevelWindowEffects.squeezeEffectInteractor.powerButtonSemantics;
                C04611 c04611 = new C04611(topLevelWindowEffects, null);
                this.label = 1;
                if (FlowKt.collectLatest(flow, c04611, this) == coroutineSingletons) {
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

    public TopLevelWindowEffects(CoroutineScope coroutineScope, SqueezeEffectInteractor squeezeEffectInteractor, Optional optional, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass177 anonymousClass177, TopUiController topUiController, Handler handler) {
        this.applicationScope = coroutineScope;
        this.squeezeEffectInteractor = squeezeEffectInteractor;
        this.appZoomOutOptional = optional;
        this.topUiController = topUiController;
        this.mainHandler = handler;
        TopLevelWindowEffects$$ExternalSyntheticLambda0 topLevelWindowEffects$$ExternalSyntheticLambda0 = new TopLevelWindowEffects$$ExternalSyntheticLambda0();
        topLevelWindowEffects$$ExternalSyntheticLambda0.f$0 = this;
        topLevelWindowEffects$$ExternalSyntheticLambda0.f$1 = anonymousClass177;
        VarHandle.storeStoreFence();
        this.hapticPlayer$delegate = LazyKt__LazyJVMKt.lazy(topLevelWindowEffects$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e8, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.collectLatest(r1, r4, r7) == r8) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$startSqueeze(com.android.systemui.topwindoweffects.TopLevelWindowEffects r16, boolean r17, kotlin.coroutines.jvm.internal.ContinuationImpl r18) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.topwindoweffects.TopLevelWindowEffects.access$startSqueeze(com.android.systemui.topwindoweffects.TopLevelWindowEffects, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void animateSqueezeProgressTo(float f, long j, Interpolator interpolator, Function0 function0) {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.squeezeProgress, f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        TopLevelWindowEffects$animateSqueezeProgressTo$1$1 topLevelWindowEffects$animateSqueezeProgressTo$1$1 = new TopLevelWindowEffects$animateSqueezeProgressTo$1$1();
        topLevelWindowEffects$animateSqueezeProgressTo$1$1.this$0 = this;
        topLevelWindowEffects$animateSqueezeProgressTo$1$1.$this_apply = valueAnimatorOfFloat;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(topLevelWindowEffects$animateSqueezeProgressTo$1$1);
        TopLevelWindowEffects$$ExternalSyntheticLambda2 topLevelWindowEffects$$ExternalSyntheticLambda2 = new TopLevelWindowEffects$$ExternalSyntheticLambda2(2);
        topLevelWindowEffects$$ExternalSyntheticLambda2.f$0 = function0;
        VarHandle.storeStoreFence();
        TopLevelWindowEffectsKt$setListenerForNaturalCompletion$1 topLevelWindowEffectsKt$setListenerForNaturalCompletion$1 = new TopLevelWindowEffectsKt$setListenerForNaturalCompletion$1();
        topLevelWindowEffectsKt$setListenerForNaturalCompletion$1.$onNaturallyCompletedAction = topLevelWindowEffects$$ExternalSyntheticLambda2;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addListener(topLevelWindowEffectsKt$setListenerForNaturalCompletion$1);
        valueAnimatorOfFloat.start(false);
        this.animator = valueAnimatorOfFloat;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("TopLevelWindowEffects:");
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  isAnimationInterruptible=", this.isAnimationInterruptible);
        printWriter.println("  squeezeProgress=" + this.squeezeProgress);
        SqueezeEffectRepositoryImpl squeezeEffectRepositoryImpl = this.squeezeEffectInteractor.squeezeEffectRepository;
        squeezeEffectRepositoryImpl.getClass();
        printWriter.println("SqueezeEffectRepository:");
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  isPowerButtonLongPressed=", squeezeEffectRepositoryImpl._isPowerButtonLongPressed.getValue(), printWriter);
        printWriter.println("  isPowerButtonDownAndPowerKeySingleGestureActive=" + squeezeEffectRepositoryImpl.isPowerButtonDownAndPowerKeySingleGestureActive);
        printWriter.println("  isSqueezeEffectHapticEnabled=true");
        printWriter.println("  longPressPowerDurationFromSettings=" + squeezeEffectRepositoryImpl.getLongPressPowerDurationFromSettings());
        printWriter.println("  invocationEffectInitialDelayMillis=" + squeezeEffectRepositoryImpl.getInvocationEffectInitialDelayMillis());
        InvocationEffectPreferencesImpl invocationEffectPreferencesImpl = squeezeEffectRepositoryImpl.preferences;
        printWriter.println("  invocationEffectInAnimationDurationMillis=" + ((squeezeEffectRepositoryImpl.getLongPressPowerDurationFromSettings() + invocationEffectPreferencesImpl.getInwardAnimationPaddingDurationMillis()) - squeezeEffectRepositoryImpl.getInvocationEffectInitialDelayMillis()));
        printWriter.println("  invocationEffectOutAnimationDurationMillis=" + invocationEffectPreferencesImpl.getOutwardAnimationDurationMillis());
        printWriter.println("InvocationEffectPreferences:");
        printWriter.println("  activeUser=" + invocationEffectPreferencesImpl.activeUser);
        printWriter.println("  activeAssistant=" + invocationEffectPreferencesImpl.activeAssistant);
        printWriter.println("  savedUser=" + invocationEffectPreferencesImpl.getSavedUserId());
        printWriter.println("  savedAssistant=".concat(invocationEffectPreferencesImpl.getSavedAssistant()));
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  isCurrentUserAndAssistantPersisted=", invocationEffectPreferencesImpl.isCurrentUserAndAssistantPersisted());
        printWriter.println("  isInvocationEffectEnabledByAssistant=" + invocationEffectPreferencesImpl.isInvocationEffectEnabledByAssistant.$$delegate_0.getValue());
        printWriter.println("  inwardAnimationPaddingDurationMillis=" + invocationEffectPreferencesImpl.getInwardAnimationPaddingDurationMillis());
        printWriter.println("  outwardAnimationDurationMillis=" + invocationEffectPreferencesImpl.getOutwardAnimationDurationMillis());
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass1(null), 3);
    }
}
