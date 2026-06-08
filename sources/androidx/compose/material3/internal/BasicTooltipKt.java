package androidx.compose.material3.internal;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.material3.TooltipState;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BasicTooltipKt {

    /* JADX INFO: renamed from: androidx.compose.material3.internal.BasicTooltipKt$TooltipPopup$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Function2 {
        public /* synthetic */ Function2 $content;
        public /* synthetic */ String $tooltipDescription;

        /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
        @Override // kotlin.jvm.functions.Function2
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            /*
                r7 = this;
                androidx.compose.runtime.Composer r8 = (androidx.compose.runtime.Composer) r8
                java.lang.Number r9 = (java.lang.Number) r9
                int r9 = r9.intValue()
                java.lang.String r0 = r7.$tooltipDescription
                r1 = r9 & 3
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == r2) goto L13
                r1 = r3
                goto L14
            L13:
                r1 = r4
            L14:
                r9 = r9 & r3
                boolean r9 = r8.shouldExecute(r1, r9)
                if (r9 == 0) goto Lb4
                boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r9 == 0) goto L26
                java.lang.String r9 = "androidx.compose.material3.internal.TooltipPopup.<anonymous> (BasicTooltip.kt:164)"
                androidx.compose.runtime.ComposerKt.traceEventStart(r9)
            L26:
                androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
                boolean r1 = r8.changed(r0)
                java.lang.Object r2 = r8.rememberedValue()
                if (r1 != 0) goto L3a
                androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r1 = r1.getEmpty()
                if (r2 != r1) goto L47
            L3a:
                androidx.compose.material3.internal.BasicTooltipKt$$ExternalSyntheticLambda0 r2 = new androidx.compose.material3.internal.BasicTooltipKt$$ExternalSyntheticLambda0
                r2.<init>(r3)
                r2.f$0 = r0
                java.lang.invoke.VarHandle.storeStoreFence()
                r8.updateRememberedValue(r2)
            L47:
                kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
                androidx.compose.ui.Modifier r9 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r9, r4, r2)
                kotlin.jvm.functions.Function2 r7 = r7.$content
                androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
                r0.getClass()
                androidx.compose.ui.BiasAlignment r0 = androidx.compose.ui.Alignment.Companion.TopStart
                androidx.compose.ui.layout.MeasurePolicy r0 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r0, r4)
                int r1 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r8)
                androidx.compose.runtime.CompositionLocalMap r2 = r8.getCurrentCompositionLocalMap()
                androidx.compose.ui.Modifier r9 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r8, r9)
                androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
                kotlin.jvm.functions.Function0 r5 = r3.getConstructor()
                androidx.compose.runtime.Applier r6 = r8.getApplier()
                if (r6 == 0) goto Laf
                r8.startReusableNode()
                boolean r6 = r8.getInserting()
                if (r6 == 0) goto L7f
                r8.createNode(r5)
                goto L82
            L7f:
                r8.useNode()
            L82:
                androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m326constructorimpl(r8)
                kotlin.jvm.functions.Function2 r0 = androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(r3, r5, r0, r5, r2)
                boolean r2 = r5.getInserting()
                if (r2 != 0) goto L9e
                java.lang.Object r2 = r5.rememberedValue()
                java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)
                if (r2 != 0) goto La1
            L9e:
                androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0.m(r1, r5, r1, r0)
            La1:
                java.lang.Integer r9 = androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0.m(r3, r5, r9, r4)
                boolean r7 = androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2$$ExternalSyntheticOutline0.m(r7, r8, r9)
                if (r7 == 0) goto Lb7
                androidx.compose.runtime.ComposerKt.traceEventEnd()
                goto Lb7
            Laf:
                androidx.compose.runtime.ComposablesKt.invalidApplier()
                r7 = 0
                throw r7
            Lb4:
                r8.skipToGroupEnd()
            Lb7:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.BasicTooltipKt.AnonymousClass2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void BasicTooltipBox(androidx.compose.ui.window.PopupPositionProvider r18, kotlin.jvm.functions.Function2 r19, androidx.compose.material3.TooltipState r20, androidx.compose.ui.Modifier r21, kotlin.jvm.functions.Function0 r22, boolean r23, kotlin.jvm.functions.Function2 r24, androidx.compose.runtime.Composer r25, int r26) {
        /*
            Method dump skipped, instruction units count: 524
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.BasicTooltipKt.BasicTooltipBox(androidx.compose.ui.window.PopupPositionProvider, kotlin.jvm.functions.Function2, androidx.compose.material3.TooltipState, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void TooltipPopup(androidx.compose.ui.window.PopupPositionProvider r8, androidx.compose.material3.TooltipState r9, kotlin.jvm.functions.Function0 r10, kotlinx.coroutines.CoroutineScope r11, boolean r12, kotlin.jvm.functions.Function2 r13, androidx.compose.runtime.Composer r14, int r15) {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.BasicTooltipKt.TooltipPopup(androidx.compose.ui.window.PopupPositionProvider, androidx.compose.material3.TooltipState, kotlin.jvm.functions.Function0, kotlinx.coroutines.CoroutineScope, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    public static final void WrappedAnchor(TooltipState tooltipState, Modifier modifier, Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-210489353);
        int i3 = 1;
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(true) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(tooltipState) : composerStartRestartGroup.changedInstance(tooltipState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.internal.WrappedAnchor (BasicTooltip.kt:128)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.internal.BasicTooltipStrings.label (BasicTooltip.android.kt:23)");
            }
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.tooltip_label);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            BasicTooltipKt$handleGestures$1 basicTooltipKt$handleGestures$1 = new BasicTooltipKt$handleGestures$1(i4);
            basicTooltipKt$handleGestures$1.$state = tooltipState;
            VarHandle.storeStoreFence();
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifier, tooltipState, basicTooltipKt$handleGestures$1);
            BasicTooltipKt$handleGestures$1 basicTooltipKt$handleGestures$12 = new BasicTooltipKt$handleGestures$1(i3);
            basicTooltipKt$handleGestures$12.$state = tooltipState;
            VarHandle.storeStoreFence();
            Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, tooltipState, basicTooltipKt$handleGestures$12);
            BasicTooltipKt$$ExternalSyntheticLambda5 basicTooltipKt$$ExternalSyntheticLambda5 = new BasicTooltipKt$$ExternalSyntheticLambda5();
            basicTooltipKt$$ExternalSyntheticLambda5.f$0 = strStringResource;
            basicTooltipKt$$ExternalSyntheticLambda5.f$1 = coroutineScope;
            basicTooltipKt$$ExternalSyntheticLambda5.f$2 = tooltipState;
            VarHandle.storeStoreFence();
            ParentSemanticsNodeElement parentSemanticsNodeElement = new ParentSemanticsNodeElement();
            parentSemanticsNodeElement.properties = basicTooltipKt$$ExternalSyntheticLambda5;
            VarHandle.storeStoreFence();
            Modifier modifierThen = modifierPointerInput2.then(parentSemanticsNodeElement);
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen);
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
            function2.invoke(composerStartRestartGroup, Integer.valueOf((i2 >> 9) & 14));
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BasicTooltipKt$$ExternalSyntheticLambda2 basicTooltipKt$$ExternalSyntheticLambda2 = new BasicTooltipKt$$ExternalSyntheticLambda2();
            basicTooltipKt$$ExternalSyntheticLambda2.f$1 = tooltipState;
            basicTooltipKt$$ExternalSyntheticLambda2.f$2 = modifier;
            basicTooltipKt$$ExternalSyntheticLambda2.f$3 = function2;
            basicTooltipKt$$ExternalSyntheticLambda2.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(basicTooltipKt$$ExternalSyntheticLambda2);
        }
    }
}
