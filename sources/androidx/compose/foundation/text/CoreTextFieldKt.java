package androidx.compose.foundation.text;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.EditProcessor;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.PlatformTextInputService;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CoreTextFieldKt {
    /* JADX WARN: Removed duplicated region for block: B:213:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0571 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0752 A[PHI: r8 r22 r27
  0x0752: PHI (r8v117 androidx.compose.ui.text.input.ImeOptions) = (r8v24 androidx.compose.ui.text.input.ImeOptions), (r8v118 androidx.compose.ui.text.input.ImeOptions) binds: [B:280:0x0750, B:277:0x0741] A[DONT_GENERATE, DONT_INLINE]
  0x0752: PHI (r22v6 int) = (r22v1 int), (r22v8 int) binds: [B:280:0x0750, B:277:0x0741] A[DONT_GENERATE, DONT_INLINE]
  0x0752: PHI (r27v4 androidx.compose.foundation.text.LegacyTextFieldState$$ExternalSyntheticLambda1) = 
  (r27v2 androidx.compose.foundation.text.LegacyTextFieldState$$ExternalSyntheticLambda1)
  (r27v5 androidx.compose.foundation.text.LegacyTextFieldState$$ExternalSyntheticLambda1)
 binds: [B:280:0x0750, B:277:0x0741] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x077b  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x07ed  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x080e  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0843  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x094f  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x09e9  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0a09  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0a0b  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0a27  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0a2d  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0aa3  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0ad7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void CoreTextField(final androidx.compose.ui.text.input.TextFieldValue r71, final kotlin.jvm.functions.Function1 r72, final androidx.compose.ui.Modifier r73, final androidx.compose.ui.text.TextStyle r74, final androidx.compose.ui.text.input.VisualTransformation$Companion$$ExternalSyntheticLambda0 r75, final kotlin.jvm.functions.Function1 r76, final androidx.compose.foundation.interaction.MutableInteractionSource r77, final androidx.compose.ui.graphics.SolidColor r78, final boolean r79, final int r80, final int r81, final androidx.compose.ui.text.input.ImeOptions r82, final androidx.compose.foundation.text.KeyboardActions r83, final boolean r84, final kotlin.jvm.functions.Function3 r85, androidx.compose.runtime.Composer r86, final int r87, final int r88) {
        /*
            Method dump skipped, instruction units count: 3099
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField(androidx.compose.ui.text.input.TextFieldValue, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.ui.text.TextStyle, androidx.compose.ui.text.input.VisualTransformation$Companion$$ExternalSyntheticLambda0, kotlin.jvm.functions.Function1, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.graphics.SolidColor, boolean, int, int, androidx.compose.ui.text.input.ImeOptions, androidx.compose.foundation.text.KeyboardActions, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void CoreTextFieldRootBox(Modifier modifier, TextFieldSelectionManager textFieldSelectionManager, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(2036174316);
        int i2 = i | (composerStartRestartGroup.changed(modifier) ? 4 : 2) | (composerStartRestartGroup.changedInstance(textFieldSelectionManager) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.text.CoreTextFieldRootBox (CoreTextField.kt:685)");
            }
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, true);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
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
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
            ContextMenu_androidKt.ContextMenuArea(textFieldSelectionManager, function2, composerStartRestartGroup, (i2 >> 3) & 126);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CoreTextFieldKt$$ExternalSyntheticLambda12 coreTextFieldKt$$ExternalSyntheticLambda12 = new CoreTextFieldKt$$ExternalSyntheticLambda12();
            coreTextFieldKt$$ExternalSyntheticLambda12.f$0 = modifier;
            coreTextFieldKt$$ExternalSyntheticLambda12.f$1 = textFieldSelectionManager;
            coreTextFieldKt$$ExternalSyntheticLambda12.f$2 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(coreTextFieldKt$$ExternalSyntheticLambda12);
        }
    }

    public static final void SelectionToolbarAndHandles(TextFieldSelectionManager textFieldSelectionManager, boolean z, Composer composer, int i) {
        TextLayoutResultProxy layoutResult;
        TextLayoutResult textLayoutResult;
        Composer composerStartRestartGroup = composer.startRestartGroup(626339208);
        int i2 = i | (composerStartRestartGroup.changedInstance(textFieldSelectionManager) ? 4 : 2) | (composerStartRestartGroup.changed(z) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.text.SelectionToolbarAndHandles (CoreTextField.kt:1038)");
            }
            if (z) {
                composerStartRestartGroup.startReplaceGroup(1529773841);
                LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
                TextLayoutResult textLayoutResult2 = null;
                if (legacyTextFieldState != null && (layoutResult = legacyTextFieldState.getLayoutResult()) != null && (textLayoutResult = layoutResult.value) != null) {
                    LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager.state;
                    if (!(legacyTextFieldState2 != null ? legacyTextFieldState2.isLayoutResultStale : true)) {
                        textLayoutResult2 = textLayoutResult;
                    }
                }
                if (textLayoutResult2 == null) {
                    composerStartRestartGroup.startReplaceGroup(1530097387);
                } else {
                    composerStartRestartGroup.startReplaceGroup(1530097388);
                    if (TextRange.m676getCollapsedimpl(textFieldSelectionManager.getValue$foundation().selection)) {
                        composerStartRestartGroup.startReplaceGroup(2110860558);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(2109807302);
                        int iOriginalToTransformed = textFieldSelectionManager.offsetMapping.originalToTransformed((int) (textFieldSelectionManager.getValue$foundation().selection >> 32));
                        int iOriginalToTransformed2 = textFieldSelectionManager.offsetMapping.originalToTransformed((int) (textFieldSelectionManager.getValue$foundation().selection & 4294967295L));
                        ResolvedTextDirection bidiRunDirection = textLayoutResult2.getBidiRunDirection(iOriginalToTransformed);
                        ResolvedTextDirection bidiRunDirection2 = textLayoutResult2.getBidiRunDirection(Math.max(iOriginalToTransformed2 - 1, 0));
                        LegacyTextFieldState legacyTextFieldState3 = textFieldSelectionManager.state;
                        if (legacyTextFieldState3 == null || !((Boolean) legacyTextFieldState3.showSelectionHandleStart$delegate.getValue()).booleanValue()) {
                            composerStartRestartGroup.startReplaceGroup(2110490542);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(2110225306);
                            TextFieldSelectionManagerKt.TextFieldSelectionHandle(true, bidiRunDirection, textFieldSelectionManager, composerStartRestartGroup, ((i2 << 6) & 896) | 6);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        LegacyTextFieldState legacyTextFieldState4 = textFieldSelectionManager.state;
                        if (legacyTextFieldState4 == null || !((Boolean) legacyTextFieldState4.showSelectionHandleEnd$delegate.getValue()).booleanValue()) {
                            composerStartRestartGroup.startReplaceGroup(2110838734);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(2110574459);
                            TextFieldSelectionManagerKt.TextFieldSelectionHandle(false, bidiRunDirection2, textFieldSelectionManager, composerStartRestartGroup, ((i2 << 6) & 896) | 6);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    LegacyTextFieldState legacyTextFieldState5 = textFieldSelectionManager.state;
                    if (legacyTextFieldState5 != null) {
                        ParcelableSnapshotMutableState parcelableSnapshotMutableState = legacyTextFieldState5.showFloatingToolbar$delegate;
                        if (!Intrinsics.areEqual(textFieldSelectionManager.oldValue.annotatedString.text, textFieldSelectionManager.getValue$foundation().annotatedString.text)) {
                            parcelableSnapshotMutableState.setValue(Boolean.FALSE);
                        }
                        if (legacyTextFieldState5.getHasFocus()) {
                            if (((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue()) {
                                textFieldSelectionManager.showSelectionToolbar$foundation();
                            } else {
                                textFieldSelectionManager.hideSelectionToolbar$foundation();
                            }
                        }
                    }
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1989076778);
                composerStartRestartGroup.endReplaceGroup();
                textFieldSelectionManager.hideSelectionToolbar$foundation();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CoreTextFieldKt$$ExternalSyntheticLambda15 coreTextFieldKt$$ExternalSyntheticLambda15 = new CoreTextFieldKt$$ExternalSyntheticLambda15();
            coreTextFieldKt$$ExternalSyntheticLambda15.f$0 = textFieldSelectionManager;
            coreTextFieldKt$$ExternalSyntheticLambda15.f$1 = z;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(coreTextFieldKt$$ExternalSyntheticLambda15);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void TextFieldCursorHandle(androidx.compose.foundation.text.selection.TextFieldSelectionManager r11, androidx.compose.runtime.Composer r12, int r13) {
        /*
            Method dump skipped, instruction units count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.CoreTextFieldKt.TextFieldCursorHandle(androidx.compose.foundation.text.selection.TextFieldSelectionManager, androidx.compose.runtime.Composer, int):void");
    }

    public static final void endInputSession(LegacyTextFieldState legacyTextFieldState) {
        TextInputSession textInputSession = legacyTextFieldState.inputSession;
        if (textInputSession != null) {
            legacyTextFieldState.onValueChange.invoke(TextFieldValue.m699copy3r_uNRQ$default(legacyTextFieldState.processor.mBufferState, null, 0L, 3));
            TextInputService textInputService = textInputSession.textInputService;
            if (textInputService._currentInputSession.compareAndSet(textInputSession, null)) {
                textInputService.platformTextInputService.stopInput();
            }
        }
        legacyTextFieldState.inputSession = null;
    }

    public static final void notifyFocusedRect(LegacyTextFieldState legacyTextFieldState, TextFieldValue textFieldValue, OffsetMapping offsetMapping) {
        Snapshot currentThreadSnapshot = Snapshot.Companion.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = Snapshot.Companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
            if (layoutResult == null) {
                return;
            }
            TextInputSession textInputSession = legacyTextFieldState.inputSession;
            if (textInputSession == null) {
                return;
            }
            LayoutCoordinates layoutCoordinates = legacyTextFieldState.getLayoutCoordinates();
            if (layoutCoordinates == null) {
                return;
            }
            TextFieldDelegate$Companion.notifyFocusedRect$foundation(textFieldValue, legacyTextFieldState.textDelegate, layoutResult.value, layoutCoordinates, textInputSession, legacyTextFieldState.getHasFocus(), offsetMapping);
        } finally {
            Snapshot.Companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
        }
    }

    public static final void startInputSession(TextInputService textInputService, LegacyTextFieldState legacyTextFieldState, TextFieldValue textFieldValue, ImeOptions imeOptions, OffsetMapping offsetMapping) {
        EditProcessor editProcessor = legacyTextFieldState.processor;
        LegacyTextFieldState$$ExternalSyntheticLambda1 legacyTextFieldState$$ExternalSyntheticLambda1 = legacyTextFieldState.onValueChange;
        LegacyTextFieldState$$ExternalSyntheticLambda1 legacyTextFieldState$$ExternalSyntheticLambda12 = legacyTextFieldState.onImeActionPerformed;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        TextFieldDelegate$Companion$$ExternalSyntheticLambda0 textFieldDelegate$Companion$$ExternalSyntheticLambda0 = new TextFieldDelegate$Companion$$ExternalSyntheticLambda0();
        textFieldDelegate$Companion$$ExternalSyntheticLambda0.f$0 = editProcessor;
        textFieldDelegate$Companion$$ExternalSyntheticLambda0.f$1 = legacyTextFieldState$$ExternalSyntheticLambda1;
        textFieldDelegate$Companion$$ExternalSyntheticLambda0.f$2 = ref$ObjectRef;
        VarHandle.storeStoreFence();
        PlatformTextInputService platformTextInputService = textInputService.platformTextInputService;
        platformTextInputService.startInput(textFieldValue, imeOptions, textFieldDelegate$Companion$$ExternalSyntheticLambda0, legacyTextFieldState$$ExternalSyntheticLambda12);
        TextInputSession textInputSession = new TextInputSession(textInputService, platformTextInputService);
        textInputService._currentInputSession.set(textInputSession);
        ref$ObjectRef.element = textInputSession;
        legacyTextFieldState.inputSession = textInputSession;
        notifyFocusedRect(legacyTextFieldState, textFieldValue, offsetMapping);
    }
}
