package androidx.compose.foundation.text.selection;

import android.app.RemoteAction;
import android.content.Context;
import android.text.TextUtils;
import android.view.textclassifier.TextClassification;
import androidx.compose.foundation.text.contextmenu.ProcessText_androidKt;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuTextClassificationItem;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.intl.LocaleList;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PlatformSelectionBehaviors_androidKt {
    public static final StaticProvidableCompositionLocal LocalTextClassifierCoroutineContext = new StaticProvidableCompositionLocal(new PlatformSelectionBehaviors_androidKt$$ExternalSyntheticLambda0());
    public static final PlatformSelectionBehaviors_androidKt$$ExternalSyntheticLambda1 PlatformSelectionBehaviorsFactory = new PlatformSelectionBehaviors_androidKt$$ExternalSyntheticLambda1();

    /* JADX INFO: renamed from: addPlatformTextContextMenuItems-71BSaZU, reason: not valid java name */
    public static final void m231addPlatformTextContextMenuItems71BSaZU(TextContextMenuBuilderScope textContextMenuBuilderScope, Context context, boolean z, CharSequence charSequence, TextRange textRange, PlatformSelectionBehaviors platformSelectionBehaviors, Function1 function1) {
        if (charSequence == null || textRange == null || platformSelectionBehaviors == null || !(platformSelectionBehaviors instanceof PlatformSelectionBehaviorsImpl)) {
            function1.invoke(textContextMenuBuilderScope);
            if (charSequence == null || textRange == null) {
                return;
            }
            ProcessText_androidKt.m203addProcessedTextContextMenuItemsUAq72N0(textContextMenuBuilderScope, context, z, charSequence, textRange.packedValue);
            return;
        }
        PlatformSelectionBehaviorsImpl platformSelectionBehaviorsImpl = (PlatformSelectionBehaviorsImpl) platformSelectionBehaviors;
        long j = textRange.packedValue;
        Object obj = platformSelectionBehaviorsImpl.AssistantItemKey;
        MutexImpl mutexImpl = platformSelectionBehaviorsImpl.mutex;
        TextClassification textClassification = null;
        if (mutexImpl.tryLock()) {
            TextClassificationResult textClassificationResult = (TextClassificationResult) platformSelectionBehaviorsImpl.textClassificationResult$delegate.getValue();
            TextClassification textClassification2 = (textClassificationResult != null && TextRange.m675equalsimpl0(j, textClassificationResult.selection) && Intrinsics.areEqual(charSequence, textClassificationResult.text)) ? textClassificationResult.textClassification : null;
            mutexImpl.unlock(null);
            textClassification = textClassification2;
        }
        if (textClassification == null) {
            function1.invoke(textContextMenuBuilderScope);
        } else {
            if (!textClassification.getActions().isEmpty()) {
                TextContextMenuTextClassificationItem textContextMenuTextClassificationItem = new TextContextMenuTextClassificationItem(obj);
                textContextMenuTextClassificationItem.textClassification = textClassification;
                textContextMenuTextClassificationItem.index = 0;
                VarHandle.storeStoreFence();
                textContextMenuBuilderScope.components.add(textContextMenuTextClassificationItem);
            } else if ((textClassification.getIcon() != null || !TextUtils.isEmpty(textClassification.getLabel())) && (textClassification.getIntent() != null || textClassification.getOnClickListener() != null)) {
                TextContextMenuTextClassificationItem textContextMenuTextClassificationItem2 = new TextContextMenuTextClassificationItem(obj);
                textContextMenuTextClassificationItem2.textClassification = textClassification;
                textContextMenuTextClassificationItem2.index = -1;
                VarHandle.storeStoreFence();
                textContextMenuBuilderScope.components.add(textContextMenuTextClassificationItem2);
            }
            function1.invoke(textContextMenuBuilderScope);
            List<RemoteAction> actions = textClassification.getActions();
            int size = actions.size();
            for (int i = 0; i < size; i++) {
                actions.get(i);
                if (i > 0) {
                    TextContextMenuTextClassificationItem textContextMenuTextClassificationItem3 = new TextContextMenuTextClassificationItem(obj);
                    textContextMenuTextClassificationItem3.textClassification = textClassification;
                    textContextMenuTextClassificationItem3.index = i;
                    VarHandle.storeStoreFence();
                    textContextMenuBuilderScope.components.add(textContextMenuTextClassificationItem3);
                }
            }
        }
        ProcessText_androidKt.m203addProcessedTextContextMenuItemsUAq72N0(textContextMenuBuilderScope, context, z, charSequence, textRange.packedValue);
    }

    public static final PlatformSelectionBehaviors rememberPlatformSelectionBehaviors(LocaleList localeList, Composer composer) {
        SelectedTextType selectedTextType = SelectedTextType.EditableText;
        composer.startReplaceGroup(430530635);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.foundation.text.selection.rememberPlatformSelectionBehaviors (PlatformSelectionBehaviors.android.kt:94)");
        }
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.LocalContext);
        CoroutineContext coroutineContext = (CoroutineContext) composer.consume(LocalTextClassifierCoroutineContext);
        boolean zChanged = composer.changed(coroutineContext) | composer.changed(context) | composer.changed(localeList);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = (PlatformSelectionBehaviors) PlatformSelectionBehaviorsFactory.invoke(coroutineContext, context, selectedTextType, localeList);
            composer.updateRememberedValue(objRememberedValue);
        }
        PlatformSelectionBehaviors platformSelectionBehaviors = (PlatformSelectionBehaviors) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return platformSelectionBehaviors;
    }
}
