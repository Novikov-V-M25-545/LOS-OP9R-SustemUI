package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.node.DelegatableNode;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutHelperIndication implements IndicationNodeFactory {
    public final InteractionsConfig interactionsConfig;

    public ShortcutHelperIndication(InteractionsConfig interactionsConfig) {
        this.interactionsConfig = interactionsConfig;
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public final DelegatableNode create(InteractionSource interactionSource) {
        ShortcutHelperInteractionsNode shortcutHelperInteractionsNode = new ShortcutHelperInteractionsNode();
        shortcutHelperInteractionsNode.interactionSource = interactionSource;
        shortcutHelperInteractionsNode.interactionsConfig = this.interactionsConfig;
        Boolean bool = Boolean.FALSE;
        shortcutHelperInteractionsNode.isFocused = SnapshotStateKt.mutableStateOf$default(bool);
        shortcutHelperInteractionsNode.isHovered = SnapshotStateKt.mutableStateOf$default(bool);
        shortcutHelperInteractionsNode.isPressed = SnapshotStateKt.mutableStateOf$default(bool);
        VarHandle.storeStoreFence();
        return shortcutHelperInteractionsNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ShortcutHelperIndication) && Intrinsics.areEqual(this.interactionsConfig, ((ShortcutHelperIndication) obj).interactionsConfig);
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public final int hashCode() {
        return this.interactionsConfig.hashCode();
    }

    public final String toString() {
        return "ShortcutHelperIndication(interactionsConfig=" + this.interactionsConfig + ")";
    }
}
