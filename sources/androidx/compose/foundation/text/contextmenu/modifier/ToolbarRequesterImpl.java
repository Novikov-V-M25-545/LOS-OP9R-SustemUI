package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProviderKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import kotlin.KotlinNothingValueException;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ToolbarRequesterImpl {
    public TextContextMenuToolbarHandlerNode toolbarHandlerNode;

    public final void show() {
        TextContextMenuProvider textContextMenuProvider;
        TextContextMenuToolbarHandlerNode textContextMenuToolbarHandlerNode = this.toolbarHandlerNode;
        if (textContextMenuToolbarHandlerNode == null) {
            InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("ToolbarRequester is not initialized.");
            throw new KotlinNothingValueException();
        }
        if (textContextMenuToolbarHandlerNode.isAttached) {
            StandaloneCoroutine standaloneCoroutine = textContextMenuToolbarHandlerNode.textToolbarJob;
            if ((standaloneCoroutine == null || !standaloneCoroutine.isActive()) && (textContextMenuProvider = (TextContextMenuProvider) CompositionLocalConsumerModifierNodeKt.currentValueOf(textContextMenuToolbarHandlerNode, TextContextMenuProviderKt.LocalTextContextMenuToolbarProvider)) != null) {
                textContextMenuToolbarHandlerNode.textToolbarJob = BuildersKt.launch$default(textContextMenuToolbarHandlerNode.getCoroutineScope(), null, CoroutineStart.UNDISPATCHED, new TextContextMenuToolbarHandlerNode$show$1(textContextMenuToolbarHandlerNode, textContextMenuProvider, null), 1);
            }
        }
    }
}
