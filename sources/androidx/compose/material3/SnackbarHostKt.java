package androidx.compose.material3;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AccessibilityManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SnackbarHostKt {
    public static final void FadeInFadeOutWithScale(SnackbarData snackbarData, Modifier modifier, Function3 function3, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-977568115);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changed(snackbarData) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.FadeInFadeOutWithScale (SnackbarHost.kt:326)");
            }
            String strM318getString2EP1pXo = Strings_androidKt.m318getString2EP1pXo(composerStartRestartGroup, R.string.m3c_snackbar_pane_title);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Object obj = objRememberedValue;
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                FadeInFadeOutState fadeInFadeOutState = new FadeInFadeOutState();
                fadeInFadeOutState.current = new Object();
                fadeInFadeOutState.items = new ArrayList();
                composerStartRestartGroup.updateRememberedValue(fadeInFadeOutState);
                obj = fadeInFadeOutState;
            }
            FadeInFadeOutState fadeInFadeOutState2 = (FadeInFadeOutState) obj;
            if (Intrinsics.areEqual(snackbarData, fadeInFadeOutState2.current)) {
                composerStartRestartGroup.startReplaceGroup(1443908949);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1154891761);
                fadeInFadeOutState2.current = snackbarData;
                ArrayList arrayList = (ArrayList) fadeInFadeOutState2.items;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList2.add(((FadeInFadeOutAnimationItem) arrayList.get(i3)).key);
                }
                ArrayList arrayList3 = new ArrayList(arrayList2);
                if (!arrayList3.contains(snackbarData)) {
                    arrayList3.add(snackbarData);
                }
                fadeInFadeOutState2.items.clear();
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    Object obj2 = arrayList3.get(i4);
                    if (obj2 != null) {
                        arrayList4.add(obj2);
                    }
                }
                List list = fadeInFadeOutState2.items;
                int size3 = arrayList4.size();
                int i5 = 0;
                while (i5 < size3) {
                    SnackbarData snackbarData2 = (SnackbarData) arrayList4.get(i5);
                    SnackbarHostKt$FadeInFadeOutWithScale$1$1 snackbarHostKt$FadeInFadeOutWithScale$1$1 = new SnackbarHostKt$FadeInFadeOutWithScale$1$1();
                    snackbarHostKt$FadeInFadeOutWithScale$1$1.$key = snackbarData2;
                    snackbarHostKt$FadeInFadeOutWithScale$1$1.$current = snackbarData;
                    snackbarHostKt$FadeInFadeOutWithScale$1$1.$state = fadeInFadeOutState2;
                    snackbarHostKt$FadeInFadeOutWithScale$1$1.$a11yPaneTitle = strM318getString2EP1pXo;
                    VarHandle.storeStoreFence();
                    String str = strM318getString2EP1pXo;
                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1952400805, true, snackbarHostKt$FadeInFadeOutWithScale$1$1, composerStartRestartGroup, 54);
                    FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem = new FadeInFadeOutAnimationItem();
                    fadeInFadeOutAnimationItem.key = snackbarData2;
                    fadeInFadeOutAnimationItem.transition = composableLambdaRememberComposableLambda;
                    VarHandle.storeStoreFence();
                    list.add(fadeInFadeOutAnimationItem);
                    i5++;
                    strM318getString2EP1pXo = str;
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM326constructorimpl = Updater.m326constructorimpl(composerStartRestartGroup);
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(currentCompositeKeyHash, composerM326constructorimpl, currentCompositeKeyHash, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
            fadeInFadeOutState2.scope = ComposablesKt.getCurrentRecomposeScope(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(-1888182177);
            ArrayList arrayList5 = (ArrayList) fadeInFadeOutState2.items;
            int size4 = arrayList5.size();
            for (int i6 = 0; i6 < size4; i6++) {
                FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem2 = (FadeInFadeOutAnimationItem) arrayList5.get(i6);
                SnackbarData snackbarData3 = fadeInFadeOutAnimationItem2.key;
                ComposableLambda composableLambda = fadeInFadeOutAnimationItem2.transition;
                composerStartRestartGroup.startMovableGroup(1325010085, snackbarData3);
                SnackbarHostKt$FadeInFadeOutWithScale$2$1$1 snackbarHostKt$FadeInFadeOutWithScale$2$1$1 = new SnackbarHostKt$FadeInFadeOutWithScale$2$1$1();
                snackbarHostKt$FadeInFadeOutWithScale$2$1$1.$content = function3;
                snackbarHostKt$FadeInFadeOutWithScale$2$1$1.$item = snackbarData3;
                VarHandle.storeStoreFence();
                ((ComposableLambdaImpl) composableLambda).invoke((Object) ComposableLambdaKt.rememberComposableLambda(-1893791890, true, snackbarHostKt$FadeInFadeOutWithScale$2$1$1, composerStartRestartGroup, 54), (Object) composerStartRestartGroup, (Object) 6);
                composerStartRestartGroup.endMovableGroup();
            }
            if (AnimatedContentKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SnackbarHostKt$$ExternalSyntheticLambda1 snackbarHostKt$$ExternalSyntheticLambda1 = new SnackbarHostKt$$ExternalSyntheticLambda1();
            snackbarHostKt$$ExternalSyntheticLambda1.f$0 = snackbarData;
            snackbarHostKt$$ExternalSyntheticLambda1.f$1 = modifier;
            snackbarHostKt$$ExternalSyntheticLambda1.f$2 = function3;
            snackbarHostKt$$ExternalSyntheticLambda1.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(snackbarHostKt$$ExternalSyntheticLambda1);
        }
    }

    public static final void SnackbarHost(SnackbarHostState snackbarHostState, Modifier modifier, Function3 function3, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1077081618);
        int i2 = i | 48;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            modifier = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.SnackbarHost (SnackbarHost.kt:220)");
            }
            SnackbarData snackbarData = (SnackbarData) snackbarHostState.currentSnackbarData$delegate.getValue();
            AccessibilityManager accessibilityManager = (AccessibilityManager) composerStartRestartGroup.consume(CompositionLocalsKt.LocalAccessibilityManager);
            boolean zChanged = composerStartRestartGroup.changed(snackbarData) | composerStartRestartGroup.changedInstance(accessibilityManager);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new SnackbarHostKt$SnackbarHost$1$1(snackbarData, accessibilityManager, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(composerStartRestartGroup, snackbarData, (Function2) objRememberedValue);
            FadeInFadeOutWithScale((SnackbarData) snackbarHostState.currentSnackbarData$delegate.getValue(), modifier, function3, composerStartRestartGroup, 432);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SnackbarHostKt$$ExternalSyntheticLambda0 snackbarHostKt$$ExternalSyntheticLambda0 = new SnackbarHostKt$$ExternalSyntheticLambda0();
            snackbarHostKt$$ExternalSyntheticLambda0.f$0 = snackbarHostState;
            snackbarHostKt$$ExternalSyntheticLambda0.f$1 = modifier;
            snackbarHostKt$$ExternalSyntheticLambda0.f$2 = function3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(snackbarHostKt$$ExternalSyntheticLambda0);
        }
    }
}
