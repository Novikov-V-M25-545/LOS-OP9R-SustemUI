package androidx.compose.foundation.text.contextmenu.internal;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProviderKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidTextContextMenuToolbarProvider_androidKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Function2 {
        public /* synthetic */ Function2 $content;
        public /* synthetic */ MutableState $layoutCoordinates$delegate;
        public /* synthetic */ Modifier $modifier;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Composer composer = (Composer) obj;
            int iIntValue = ((Number) obj2).intValue();
            int i = 1;
            if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar.<anonymous> (AndroidTextContextMenuToolbarProvider.android.kt:97)");
                }
                Modifier modifier = this.$modifier;
                MutableState mutableState = this.$layoutCoordinates$delegate;
                Object objRememberedValue = composer.rememberedValue();
                Object obj3 = objRememberedValue;
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda1 androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda1 = new AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda1(i);
                    androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda1.f$0 = mutableState;
                    VarHandle.storeStoreFence();
                    composer.updateRememberedValue(androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda1);
                    obj3 = androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda1;
                }
                Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier, (Function1) obj3);
                Function2 function2 = this.$content;
                Alignment.Companion.getClass();
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, true);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierOnGloballyPositioned);
                ComposeUiNode.Companion companion = ComposeUiNode.Companion;
                Function0 constructor = companion.getConstructor();
                if (composer.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer composerM326constructorimpl = Updater.m326constructorimpl(composer);
                Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
                if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                    AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
                }
                if (AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2$$ExternalSyntheticOutline0.m(function2, composer, FlowLayoutKt$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, modifierMaterializeModifier, 0))) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }
    }

    public static final void ProvidePlatformTextContextMenuToolbar(Modifier modifier, Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2064964257);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar (AndroidTextContextMenuToolbarProvider.android.kt:66)");
            }
            ProvidePlatformTextContextMenuToolbar$1(modifier, function2, composerStartRestartGroup, ((i2 << 3) & 896) | (i2 & 14) | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda0 androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda0 = new AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda0(i3);
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda0.f$0 = modifier;
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda0.f$1 = function2;
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda0);
        }
    }

    public static final void ProvidePlatformTextContextMenuToolbar$1(Modifier modifier, Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(771959668);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(null) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar (AndroidTextContextMenuToolbarProvider.android.kt:83)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new ParcelableSnapshotMutableState(null, NeverEqualPolicy.INSTANCE);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            Object obj = objRememberedValue2;
            if (objRememberedValue2 == companion.getEmpty()) {
                AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda2 androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda2 = new AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda2();
                androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda2.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda2);
                obj = androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda2;
            }
            ProvidedValue providedValueProvides = TextContextMenuProviderKt.LocalTextContextMenuToolbarProvider.provides(platformTextContextMenuToolbarProvider((Function0) obj, composerStartRestartGroup, 0));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$modifier = modifier;
            anonymousClass2.$layoutCoordinates$delegate = mutableState;
            anonymousClass2.$content = function2;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-291176396, true, anonymousClass2, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda0 androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda0 = new AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda0(i3);
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda0.f$0 = modifier;
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda0.f$1 = function2;
            androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(androidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider platformTextContextMenuToolbarProvider(kotlin.jvm.functions.Function0 r3, androidx.compose.runtime.Composer r4, int r5) {
        /*
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto Lb
            java.lang.String r5 = "androidx.compose.foundation.text.contextmenu.internal.platformTextContextMenuToolbarProvider (AndroidTextContextMenuToolbarProvider.android.kt:110)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r5)
        Lb:
            androidx.compose.runtime.StaticProvidableCompositionLocal r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalView
            java.lang.Object r5 = r4.consume(r5)
            android.view.View r5 = (android.view.View) r5
            boolean r0 = r4.changed(r5)
            java.lang.Object r1 = r4.rememberedValue()
            r2 = 0
            if (r0 != 0) goto L26
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L6a
        L26:
            androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider r1 = new androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider
            r1.<init>()
            r1.view = r5
            r5 = 0
            r1.callbackInjector = r5
            r1.coordinatesProvider = r3
            androidx.compose.foundation.MutatorMutex r3 = new androidx.compose.foundation.MutatorMutex
            r3.<init>()
            r1.mutatorMutex = r3
            androidx.compose.runtime.snapshots.SnapshotStateObserver r3 = new androidx.compose.runtime.snapshots.SnapshotStateObserver
            androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0 r5 = new androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0
            r5.<init>(r2)
            r5.f$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.<init>(r5)
            r1.snapshotStateObserver = r3
            androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0 r3 = new androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0
            r5 = 1
            r3.<init>(r5)
            r3.f$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r1.onDataChange = r3
            androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0 r3 = new androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0
            r5 = 2
            r3.<init>(r5)
            r3.f$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r1.onPositionChange = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r1)
        L6a:
            androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider r1 = (androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider) r1
            boolean r3 = r4.changedInstance(r1)
            java.lang.Object r5 = r4.rememberedValue()
            if (r3 != 0) goto L7e
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r5 != r3) goto L8b
        L7e:
            androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda1 r5 = new androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider_androidKt$$ExternalSyntheticLambda1
            r5.<init>(r2)
            r5.f$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r5)
        L8b:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.runtime.EffectsKt.DisposableEffect(r1, r5, r4)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L99
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L99:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider_androidKt.platformTextContextMenuToolbarProvider(kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider");
    }
}
