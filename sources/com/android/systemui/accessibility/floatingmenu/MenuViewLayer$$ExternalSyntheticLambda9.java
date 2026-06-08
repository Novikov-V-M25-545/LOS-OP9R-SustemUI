package com.android.systemui.accessibility.floatingmenu;

import android.content.Intent;
import com.android.internal.accessibility.AccessibilityShortcutController;
import com.android.systemui.accessibility.floatingmenu.AnnotationLinkSpan;
import com.android.systemui.accessibility.floatingmenu.MenuViewLayer;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MenuViewLayer$$ExternalSyntheticLambda9 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((MenuViewLayer) obj2).removeTooltip((MenuEduTooltipView) obj);
                break;
            case 1:
                MenuViewLayer menuViewLayer = (MenuViewLayer) obj2;
                menuViewLayer.addTooltipView((MenuEduTooltipView) obj, menuViewLayer.getContext().getText(R.string.accessibility_floating_button_docking_tooltip), "dock");
                break;
            case 2:
                MenuViewLayer menuViewLayer2 = (MenuViewLayer) obj2;
                Intent intent = new Intent("android.settings.ACCESSIBILITY_DETAILS_SETTINGS");
                intent.addFlags(268435456);
                intent.putExtra("android.intent.extra.COMPONENT_NAME", AccessibilityShortcutController.ACCESSIBILITY_BUTTON_COMPONENT_NAME.flattenToShortString());
                MenuViewLayer$$ExternalSyntheticLambda13 menuViewLayer$$ExternalSyntheticLambda13 = new MenuViewLayer$$ExternalSyntheticLambda13();
                menuViewLayer$$ExternalSyntheticLambda13.f$0 = menuViewLayer2;
                menuViewLayer$$ExternalSyntheticLambda13.f$1 = intent;
                VarHandle.storeStoreFence();
                menuViewLayer2.addTooltipView((MenuEduTooltipView) obj, AnnotationLinkSpan.linkify(menuViewLayer2.getContext().getText(R.string.accessibility_floating_button_migration_tooltip), new AnnotationLinkSpan.LinkInfo(menuViewLayer$$ExternalSyntheticLambda13)), "migration");
                break;
            default:
                ((MenuViewLayer.AnonymousClass2) obj2).this$0.removeTooltip((MenuEduTooltipView) obj);
                break;
        }
    }
}
