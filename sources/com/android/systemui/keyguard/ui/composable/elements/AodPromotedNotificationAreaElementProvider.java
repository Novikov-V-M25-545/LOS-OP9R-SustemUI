package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.Key;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.util.ui.AnimatedValue;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AodPromotedNotificationAreaElementProvider implements LockscreenElementProvider {
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass93 aodPromotedNotificationViewModelFactory;
    public final Context context;
    public final Lazy elements$delegate;
    public final KeyguardRootViewModel keyguardRootViewModel;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PromotedNotificationElement implements LockscreenElement {
        public Context context;
        public ElementKey key;
        public /* synthetic */ AodPromotedNotificationAreaElementProvider this$0;

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        public final void LockscreenElement(LockscreenScope lockscreenScope, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(76114318);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.AodPromotedNotificationAreaElementProvider.PromotedNotificationElement.LockscreenElement (AodPromotedNotificationAreaElementProvider.kt:66)");
                }
                composerStartRestartGroup.startReplaceGroup(-220941993);
                this.this$0.AodPromotedNotificationArea(lockscreenScope, null, composerStartRestartGroup, i2 & 14);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                AodPromotedNotificationAreaElementProvider$PromotedNotificationElement$$ExternalSyntheticLambda0 aodPromotedNotificationAreaElementProvider$PromotedNotificationElement$$ExternalSyntheticLambda0 = new AodPromotedNotificationAreaElementProvider$PromotedNotificationElement$$ExternalSyntheticLambda0();
                aodPromotedNotificationAreaElementProvider$PromotedNotificationElement$$ExternalSyntheticLambda0.f$0 = this;
                aodPromotedNotificationAreaElementProvider$PromotedNotificationElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                aodPromotedNotificationAreaElementProvider$PromotedNotificationElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(aodPromotedNotificationAreaElementProvider$PromotedNotificationElement$$ExternalSyntheticLambda0);
            }
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement, com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final ElementKey getKey() {
            return this.key;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Key getKey() {
            return this.key;
        }
    }

    public AodPromotedNotificationAreaElementProvider(Context context, KeyguardRootViewModel keyguardRootViewModel, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass93 anonymousClass93) {
        this.context = context;
        this.keyguardRootViewModel = keyguardRootViewModel;
        this.aodPromotedNotificationViewModelFactory = anonymousClass93;
        AodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda0 aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda0 = new AodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda0();
        aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda0);
    }

    public final void AodPromotedNotificationArea(LockscreenScope lockscreenScope, Modifier modifier, Composer composer, int i) {
        int i2;
        Object obj;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1657704383);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(this) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            modifier = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.AodPromotedNotificationAreaElementProvider.AodPromotedNotificationArea (AodPromotedNotificationAreaElementProvider.kt:76)");
            }
            MutableState mutableStateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(this.keyguardRootViewModel.isAodPromotedNotifVisible, composerStartRestartGroup);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                AnimatedValue animatedValue = (AnimatedValue) mutableStateCollectAsStateWithLifecycle.getValue();
                if (animatedValue instanceof AnimatedValue.Animating) {
                    obj = ((AnimatedValue.Animating) animatedValue).value;
                } else {
                    if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    obj = ((AnimatedValue.NotAnimating) animatedValue).value;
                }
                objRememberedValue = new MutableTransitionState(obj);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableTransitionState mutableTransitionState = (MutableTransitionState) objRememberedValue;
            AnimatedValue animatedValue2 = (AnimatedValue) mutableStateCollectAsStateWithLifecycle.getValue();
            Boolean boolValueOf = Boolean.valueOf(mutableTransitionState.isIdle());
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(mutableTransitionState) | composerStartRestartGroup.changed(mutableStateCollectAsStateWithLifecycle);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new AodPromotedNotificationAreaElementProvider$AodPromotedNotificationArea$1$1(mutableTransitionState, mutableStateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(animatedValue2, boolValueOf, (Function2) objRememberedValue2, composerStartRestartGroup);
            EnterTransitionImpl enterTransitionImplFadeIn$default = ((AnimatedValue) mutableStateCollectAsStateWithLifecycle.getValue()) instanceof AnimatedValue.Animating ? EnterExitTransitionKt.fadeIn$default(null, 3) : EnterTransition.None;
            ExitTransitionImpl exitTransitionImplFadeOut$default = ((AnimatedValue) mutableStateCollectAsStateWithLifecycle.getValue()) instanceof AnimatedValue.Animating ? EnterExitTransitionKt.fadeOut$default(null, 3) : ExitTransition.None;
            Modifier burnInModifier = lockscreenScope.getContext().getBurnInModifier();
            modifier.then(burnInModifier);
            AodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda1 aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda1 = new AodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda1();
            aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(mutableTransitionState, burnInModifier, enterTransitionImplFadeIn$default, exitTransitionImplFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(1633529449, true, aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composerStartRestartGroup, 196608, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda2 aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda2 = new AodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda2();
            aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda2.f$0 = this;
            aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda2.f$1 = lockscreenScope;
            aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda2.f$2 = modifier;
            aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda2.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(aodPromotedNotificationAreaElementProvider$$ExternalSyntheticLambda2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public final List getElements() {
        return (List) this.elements$delegate.getValue();
    }
}
