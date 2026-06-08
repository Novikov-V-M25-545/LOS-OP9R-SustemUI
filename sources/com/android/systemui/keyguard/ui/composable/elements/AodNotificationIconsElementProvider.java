package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.Key;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.AlwaysOnDisplayNotificationIconViewStore;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.StatusBarIconViewBindingFailureTracker;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerAlwaysOnDisplayViewModel;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import com.android.systemui.util.ui.AnimatedValue;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AodNotificationIconsElementProvider implements LockscreenElementProvider {
    public final ConfigurationState configurationState;
    public final Context context;
    public final Lazy elements$delegate;
    public final StatusBarIconViewBindingFailureTracker iconBindingFailureTracker;
    public final KeyguardRootViewModel keyguardRootViewModel;
    public final AlwaysOnDisplayNotificationIconViewStore nicAodIconViewStore;
    public final NotificationIconContainerAlwaysOnDisplayViewModel nicAodViewModel;
    public final SystemBarUtilsState systemBarUtilsState;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AodNotificationElement implements LockscreenElement {
        public Context context;
        public ElementKey key;
        public /* synthetic */ AodNotificationIconsElementProvider this$0;

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        public final void LockscreenElement(LockscreenScope lockscreenScope, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(1532385432);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.AodNotificationIconsElementProvider.AodNotificationElement.LockscreenElement (AodNotificationIconsElementProvider.kt:79)");
                }
                this.this$0.AodNotificationIcons(lockscreenScope, null, composerStartRestartGroup, i2 & 14);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                AodNotificationIconsElementProvider$AodNotificationElement$$ExternalSyntheticLambda0 aodNotificationIconsElementProvider$AodNotificationElement$$ExternalSyntheticLambda0 = new AodNotificationIconsElementProvider$AodNotificationElement$$ExternalSyntheticLambda0();
                aodNotificationIconsElementProvider$AodNotificationElement$$ExternalSyntheticLambda0.f$0 = this;
                aodNotificationIconsElementProvider$AodNotificationElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                aodNotificationIconsElementProvider$AodNotificationElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(aodNotificationIconsElementProvider$AodNotificationElement$$ExternalSyntheticLambda0);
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

    public AodNotificationIconsElementProvider(Context context, KeyguardRootViewModel keyguardRootViewModel, ConfigurationState configurationState, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, AlwaysOnDisplayNotificationIconViewStore alwaysOnDisplayNotificationIconViewStore, SystemBarUtilsState systemBarUtilsState) {
        this.context = context;
        this.keyguardRootViewModel = keyguardRootViewModel;
        this.configurationState = configurationState;
        this.iconBindingFailureTracker = statusBarIconViewBindingFailureTracker;
        this.nicAodViewModel = notificationIconContainerAlwaysOnDisplayViewModel;
        this.nicAodIconViewStore = alwaysOnDisplayNotificationIconViewStore;
        this.systemBarUtilsState = systemBarUtilsState;
        AodNotificationIconsElementProvider$$ExternalSyntheticLambda0 aodNotificationIconsElementProvider$$ExternalSyntheticLambda0 = new AodNotificationIconsElementProvider$$ExternalSyntheticLambda0();
        aodNotificationIconsElementProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(aodNotificationIconsElementProvider$$ExternalSyntheticLambda0);
    }

    public final void AodNotificationIcons(LockscreenScope lockscreenScope, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Object obj;
        Composer composerStartRestartGroup = composer.startRestartGroup(-335457562);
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
            modifier2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.AodNotificationIconsElementProvider.AodNotificationIcons (AodNotificationIconsElementProvider.kt:85)");
            }
            MutableState mutableStateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(this.keyguardRootViewModel.isNotifIconContainerVisible, composerStartRestartGroup);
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
                objRememberedValue2 = new AodNotificationIconsElementProvider$AodNotificationIcons$1$1(mutableTransitionState, mutableStateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(animatedValue2, boolValueOf, (Function2) objRememberedValue2, composerStartRestartGroup);
            EnterTransitionImpl enterTransitionImplFadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 3);
            ExitTransitionImpl exitTransitionImplFadeOut$default = EnterExitTransitionKt.fadeOut$default(null, 3);
            Modifier modifierThen = PaddingKt.m128paddingqDBjuR0$default(SizeKt.m131height3ABfNKs(modifier2, PrimitiveResources_androidKt.dimensionResource(R.dimen.notification_shelf_height, composerStartRestartGroup, 0)), PrimitiveResources_androidKt.dimensionResource(R.dimen.below_clock_padding_start_icons, composerStartRestartGroup, 0), 0.0f, PrimitiveResources_androidKt.dimensionResource(R.dimen.shelf_icon_container_padding, composerStartRestartGroup, 0), 0.0f, 10, null).then(lockscreenScope.getContext().getBurnInModifier());
            AodNotificationIconsElementProvider$$ExternalSyntheticLambda1 aodNotificationIconsElementProvider$$ExternalSyntheticLambda1 = new AodNotificationIconsElementProvider$$ExternalSyntheticLambda1();
            aodNotificationIconsElementProvider$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(mutableTransitionState, modifierThen, enterTransitionImplFadeIn$default, exitTransitionImplFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(-553808962, true, aodNotificationIconsElementProvider$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composerStartRestartGroup, 200064, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AodNotificationIconsElementProvider$$ExternalSyntheticLambda2 aodNotificationIconsElementProvider$$ExternalSyntheticLambda2 = new AodNotificationIconsElementProvider$$ExternalSyntheticLambda2();
            aodNotificationIconsElementProvider$$ExternalSyntheticLambda2.f$0 = this;
            aodNotificationIconsElementProvider$$ExternalSyntheticLambda2.f$1 = lockscreenScope;
            aodNotificationIconsElementProvider$$ExternalSyntheticLambda2.f$2 = modifier2;
            aodNotificationIconsElementProvider$$ExternalSyntheticLambda2.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(aodNotificationIconsElementProvider$$ExternalSyntheticLambda2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public final List getElements() {
        return (List) this.elements$delegate.getValue();
    }
}
