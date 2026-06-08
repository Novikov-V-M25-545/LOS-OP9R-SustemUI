package com.android.systemui.screencapture.record.smallscreen.ui;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.android.systemui.screencapture.record.smallscreen.ui.compose.SnackbarVisualsWithIcon;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PostRecordSnackbarDialogs$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ SnackbarVisualsWithIcon f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ ActionHandler f$2;
    public /* synthetic */ PostRecordSnackbarDialogs f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SnackbarVisualsWithIcon snackbarVisualsWithIcon = this.f$0;
        Function0 function0 = this.f$1;
        ActionHandler actionHandler = this.f$2;
        PostRecordSnackbarDialogs postRecordSnackbarDialogs = this.f$3;
        SystemUIDialog systemUIDialog = (SystemUIDialog) obj;
        Composer composer = (Composer) obj2;
        ((Integer) obj3).getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.PostRecordSnackbarDialogs.showSnackbar.<anonymous> (PostRecordSnackbarDialogs.kt:99)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        Object obj4 = objRememberedValue;
        if (objRememberedValue == companion.getEmpty()) {
            SnackbarHostState snackbarHostState = new SnackbarHostState();
            snackbarHostState.mutex = MutexKt.Mutex(false);
            snackbarHostState.currentSnackbarData$delegate = SnapshotStateKt.mutableStateOf$default(null);
            VarHandle.storeStoreFence();
            composer.updateRememberedValue(snackbarHostState);
            obj4 = snackbarHostState;
        }
        SnackbarHostState snackbarHostState2 = (SnackbarHostState) obj4;
        boolean zChanged = composer.changed(snackbarVisualsWithIcon) | composer.changedInstance(actionHandler) | composer.changedInstance(systemUIDialog);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new PostRecordSnackbarDialogs$showSnackbar$2$1$1(snackbarHostState2, snackbarVisualsWithIcon, actionHandler, systemUIDialog, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        EffectsKt.LaunchedEffect(snackbarVisualsWithIcon, function0, (Function2) objRememberedValue2, composer);
        Alignment.Companion.getClass();
        Modifier.Companion companion2 = Modifier.Companion;
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion2);
        ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
        Function0 constructor = companion3.getConstructor();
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
        Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion3, composerM326constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
        if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
            AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
        }
        Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
        PostRecordSnackbarDialogs$$ExternalSyntheticLambda4 postRecordSnackbarDialogs$$ExternalSyntheticLambda4 = new PostRecordSnackbarDialogs$$ExternalSyntheticLambda4();
        postRecordSnackbarDialogs$$ExternalSyntheticLambda4.f$0 = postRecordSnackbarDialogs;
        VarHandle.storeStoreFence();
        SnackbarHostKt.SnackbarHost(snackbarHostState2, null, ComposableLambdaKt.rememberComposableLambda(727922198, true, postRecordSnackbarDialogs$$ExternalSyntheticLambda4, composer, 54), composer, 390);
        composer.endNode();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
