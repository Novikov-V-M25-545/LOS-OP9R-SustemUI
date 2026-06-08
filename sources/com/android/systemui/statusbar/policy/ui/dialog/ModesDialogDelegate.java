package com.android.systemui.statusbar.policy.ui.dialog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleRegistry;
import com.android.compose.theme.PlatformThemeKt;
import com.android.settingslib.notification.modes.EnableDndDialogFactory;
import com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.QSModesEvent;
import com.android.systemui.qs.tiles.dialog.QSEnableDndDialogMetricsLogger;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ModesDialogDelegate implements SystemUIDialog.Delegate {
    public static final Intent ZEN_MODE_SETTINGS_INTENT = new Intent("android.settings.ZEN_MODE_SETTINGS");
    public final ActivityStarter activityStarter;
    public final CoroutineScope applicationCoroutineScope;
    public final CoroutineContext bgContext;
    public final Context context;
    public ComponentSystemUIDialog currentDialog;
    public final ModesDialogEventLogger dialogEventLogger;
    public final DialogTransitionAnimator dialogTransitionAnimator;
    public final Lazy dndDurationDialogLogger$delegate;
    public final CoroutineContext mainCoroutineContext;
    public final ShadeDialogContextInteractorImpl shadeDisplayContextRepository;
    public final SystemUIDialogFactory sysuiDialogFactory;
    public final Provider viewModel;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$createDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements DefaultLifecycleObserver {
        public /* synthetic */ ModesDialogDelegate this$0;

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onStop$1() {
            Assert.isMainThread();
            this.this$0.currentDialog = null;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$launchFromDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Intent $intent;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$launchFromDialog$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C04561 extends SuspendLambda implements Function2 {
            final /* synthetic */ Intent $intent;
            int label;
            final /* synthetic */ ModesDialogDelegate this$0;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$launchFromDialog$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C04571 extends SuspendLambda implements Function2 {
                final /* synthetic */ Intent $intent;
                int label;
                final /* synthetic */ ModesDialogDelegate this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C04571(ModesDialogDelegate modesDialogDelegate, Intent intent, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = modesDialogDelegate;
                    this.$intent = intent;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C04571(this.this$0, this.$intent, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    C04571 c04571 = (C04571) create((CoroutineScope) obj, (Continuation) obj2);
                    Unit unit = Unit.INSTANCE;
                    c04571.invokeSuspend(unit);
                    return unit;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    ComponentSystemUIDialog componentSystemUIDialog;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ModesDialogDelegate modesDialogDelegate = this.this$0;
                    Intent intent = this.$intent;
                    Intent intent2 = ModesDialogDelegate.ZEN_MODE_SETTINGS_INTENT;
                    modesDialogDelegate.getClass();
                    Assert.isMainThread();
                    if (modesDialogDelegate.currentDialog == null) {
                        Log.w("ModesDialogDelegate", "Cannot launch from dialog, the dialog is not present. Will launch activity without animating.");
                    }
                    ComponentSystemUIDialog componentSystemUIDialog2 = modesDialogDelegate.currentDialog;
                    DialogTransitionAnimator.AnonymousClass1 anonymousClass1CreateActivityTransitionController$default = componentSystemUIDialog2 != null ? DialogTransitionAnimator.createActivityTransitionController$default(modesDialogDelegate.dialogTransitionAnimator, componentSystemUIDialog2) : null;
                    if (anonymousClass1CreateActivityTransitionController$default == null && (componentSystemUIDialog = modesDialogDelegate.currentDialog) != null) {
                        componentSystemUIDialog.dismiss();
                    }
                    modesDialogDelegate.activityStarter.startActivity(intent, true, (ActivityTransitionAnimator.Controller) anonymousClass1CreateActivityTransitionController$default);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04561(ModesDialogDelegate modesDialogDelegate, Intent intent, Continuation continuation) {
                super(2, continuation);
                this.this$0 = modesDialogDelegate;
                this.$intent = intent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04561(this.this$0, this.$intent, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04561) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ModesDialogDelegate modesDialogDelegate = this.this$0;
                    CoroutineContext coroutineContext = modesDialogDelegate.mainCoroutineContext;
                    C04571 c04571 = new C04571(modesDialogDelegate, this.$intent, null);
                    this.label = 1;
                    if (BuildersKt.withContext(coroutineContext, c04571, this) == coroutineSingletons) {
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
        public AnonymousClass1(Intent intent, Continuation continuation) {
            super(2, continuation);
            this.$intent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ModesDialogDelegate.this.new AnonymousClass1(this.$intent, continuation);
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
                ModesDialogDelegate modesDialogDelegate = ModesDialogDelegate.this;
                CoroutineContext coroutineContext = modesDialogDelegate.bgContext;
                C04561 c04561 = new C04561(modesDialogDelegate, this.$intent, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineContext, c04561, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$showDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08041 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C08041(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ModesDialogDelegate.this.showDialog(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$showDialog$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08052 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08052(Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ModesDialogDelegate.this.new C08052(this.$expandable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C08052 c08052 = (C08052) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c08052.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DialogTransitionAnimator.Controller controllerM;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ModesDialogDelegate modesDialogDelegate = ModesDialogDelegate.this;
            if (modesDialogDelegate.currentDialog == null) {
                modesDialogDelegate.createDialog();
            }
            Expandable expandable = this.$expandable;
            if (expandable == null || (controllerM = ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0.m(58, "configure_priority_modes", expandable)) == null) {
                ComponentSystemUIDialog componentSystemUIDialog = ModesDialogDelegate.this.currentDialog;
                componentSystemUIDialog.getClass();
                componentSystemUIDialog.show();
            } else {
                ModesDialogDelegate modesDialogDelegate2 = ModesDialogDelegate.this;
                DialogTransitionAnimator dialogTransitionAnimator = modesDialogDelegate2.dialogTransitionAnimator;
                ComponentSystemUIDialog componentSystemUIDialog2 = modesDialogDelegate2.currentDialog;
                componentSystemUIDialog2.getClass();
                TransitionAnimator.Timings timings = DialogTransitionAnimator.TIMINGS;
                dialogTransitionAnimator.show(componentSystemUIDialog2, controllerM, false);
            }
            return Unit.INSTANCE;
        }
    }

    public ModesDialogDelegate(Context context, SystemUIDialogFactory systemUIDialogFactory, DialogTransitionAnimator dialogTransitionAnimator, ActivityStarter activityStarter, dagger.internal.Provider provider, ModesDialogEventLogger modesDialogEventLogger, CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl) {
        this.context = context;
        this.sysuiDialogFactory = systemUIDialogFactory;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.activityStarter = activityStarter;
        this.viewModel = provider;
        this.dialogEventLogger = modesDialogEventLogger;
        this.applicationCoroutineScope = coroutineScope;
        this.mainCoroutineContext = coroutineContext;
        this.bgContext = coroutineContext2;
        this.shadeDisplayContextRepository = shadeDialogContextInteractorImpl;
        ModesDialogDelegate$$ExternalSyntheticLambda0 modesDialogDelegate$$ExternalSyntheticLambda0 = new ModesDialogDelegate$$ExternalSyntheticLambda0(0);
        modesDialogDelegate$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.dndDurationDialogLogger$delegate = LazyKt__LazyJVMKt.lazy(modesDialogDelegate$$ExternalSyntheticLambda0);
    }

    public final void ModesDialogContent(SystemUIDialog systemUIDialog, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-134546816);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(systemUIDialog) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate.ModesDialogContent (ModesDialogDelegate.kt:114)");
            }
            boolean zIsSystemInDarkTheme = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = Boolean.valueOf(zIsSystemInDarkTheme);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            boolean zBooleanValue = ((Boolean) objRememberedValue).booleanValue();
            ModesDialogDelegate$$ExternalSyntheticLambda2 modesDialogDelegate$$ExternalSyntheticLambda2 = new ModesDialogDelegate$$ExternalSyntheticLambda2(i3);
            modesDialogDelegate$$ExternalSyntheticLambda2.f$0 = systemUIDialog;
            modesDialogDelegate$$ExternalSyntheticLambda2.f$1 = this;
            VarHandle.storeStoreFence();
            PlatformThemeKt.PlatformTheme(zBooleanValue, ComposableLambdaKt.rememberComposableLambda(-1782855818, true, modesDialogDelegate$$ExternalSyntheticLambda2, composerStartRestartGroup, 54), composerStartRestartGroup, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ModesDialogDelegate$$ExternalSyntheticLambda3 modesDialogDelegate$$ExternalSyntheticLambda3 = new ModesDialogDelegate$$ExternalSyntheticLambda3();
            modesDialogDelegate$$ExternalSyntheticLambda3.f$0 = this;
            modesDialogDelegate$$ExternalSyntheticLambda3.f$1 = systemUIDialog;
            modesDialogDelegate$$ExternalSyntheticLambda3.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(modesDialogDelegate$$ExternalSyntheticLambda3);
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        Assert.isMainThread();
        if (this.currentDialog != null) {
            Log.w("ModesDialogDelegate", "Dialog is already open, dismissing it and creating a new one.");
            ComponentSystemUIDialog componentSystemUIDialog = this.currentDialog;
            if (componentSystemUIDialog != null) {
                componentSystemUIDialog.dismiss();
            }
        }
        Context context = this.shadeDisplayContextRepository.getContext();
        ModesDialogDelegate$$ExternalSyntheticLambda1 modesDialogDelegate$$ExternalSyntheticLambda1 = new ModesDialogDelegate$$ExternalSyntheticLambda1();
        modesDialogDelegate$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(this.sysuiDialogFactory, context, 0, null, null, ComposableLambdaKt.composableLambdaInstance(-1413719250, true, modesDialogDelegate$$ExternalSyntheticLambda1), 30);
        this.currentDialog = componentSystemUIDialogCreate$default;
        LifecycleRegistry lifecycleRegistry$1 = componentSystemUIDialogCreate$default.getLifecycleRegistry$1();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        lifecycleRegistry$1.addObserver(anonymousClass2);
        ComponentSystemUIDialog componentSystemUIDialog2 = this.currentDialog;
        componentSystemUIDialog2.getClass();
        return componentSystemUIDialog2;
    }

    public final void launchFromDialog(Intent intent) {
        BuildersKt.launch$default(this.applicationCoroutineScope, null, null, new AnonymousClass1(intent, null), 3);
    }

    public final Dialog makeDndDurationDialog() {
        AlertDialog alertDialogCreateDialog = new EnableDndDialogFactory(this.context, (QSEnableDndDialogMetricsLogger) this.dndDurationDialogLogger$delegate.getValue()).createDialog();
        SystemUIDialog.applyFlags(alertDialogCreateDialog, true);
        SystemUIDialog.setShowForAllUsers(alertDialogCreateDialog);
        SystemUIDialog.registerDismissListener(alertDialogCreateDialog, null);
        SystemUIDialog.setDialogSize(alertDialogCreateDialog);
        return alertDialogCreateDialog;
    }

    public final void openSettings(SystemUIDialog systemUIDialog) {
        this.dialogEventLogger.uiEventLogger.log(QSModesEvent.QS_MODES_SETTINGS);
        DialogTransitionAnimator.AnonymousClass1 anonymousClass1CreateActivityTransitionController$default = DialogTransitionAnimator.createActivityTransitionController$default(this.dialogTransitionAnimator, systemUIDialog);
        if (anonymousClass1CreateActivityTransitionController$default == null) {
            systemUIDialog.dismiss();
        }
        this.activityStarter.startActivity(ZEN_MODE_SETTINGS_INTENT, true, (ActivityTransitionAnimator.Controller) anonymousClass1CreateActivityTransitionController$default);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object showDialog(com.android.systemui.animation.Expandable r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate.C08041
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$showDialog$1 r0 = (com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate.C08041) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$showDialog$1 r0 = new com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$showDialog$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r6 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r6
            r0.<init>(r6)
        L1a:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            com.android.systemui.animation.Expandable r5 = (com.android.systemui.animation.Expandable) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$showDialog$2 r6 = new com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$showDialog$2
            r2 = 0
            r6.<init>(r5, r2)
            r0.L$0 = r2
            r0.label = r3
            kotlin.coroutines.CoroutineContext r5 = r4.mainCoroutineContext
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r0)
            if (r5 != r1) goto L4b
            return r1
        L4b:
            com.android.systemui.statusbar.phone.ComponentSystemUIDialog r4 = r4.currentDialog
            r4.getClass()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate.showDialog(com.android.systemui.animation.Expandable, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ void getCurrentDialog$annotations() {
    }
}
