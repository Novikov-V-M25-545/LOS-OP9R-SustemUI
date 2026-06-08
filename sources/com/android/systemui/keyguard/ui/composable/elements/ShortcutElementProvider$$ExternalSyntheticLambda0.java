package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.ui.composable.elements.ShortcutElementProvider.ShortcutElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutElementProvider$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ShortcutElementProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ShortcutElementProvider shortcutElementProvider = this.f$0;
        LockscreenElementKeys.Shortcuts shortcuts = LockscreenElementKeys.Shortcuts.INSTANCE;
        return Arrays.asList(shortcutElementProvider.new ShortcutElement(shortcuts.getStart(), true), shortcutElementProvider.new ShortcutElement(shortcuts.getEnd(), false));
    }
}
