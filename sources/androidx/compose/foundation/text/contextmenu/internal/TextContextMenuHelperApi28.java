package androidx.compose.foundation.text.contextmenu.internal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextContextMenuHelperApi28 {
    public static final TextContextMenuHelperApi28 INSTANCE = new TextContextMenuHelperApi28();

    public final void IconBox(Icon icon, Composer composer, int i) {
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        TextContextMenuHelperApi28$$ExternalSyntheticLambda2 textContextMenuHelperApi28$$ExternalSyntheticLambda2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2116504409);
        int i2 = i | (composerStartRestartGroup.changedInstance(icon) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:267)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.LocalContext);
            boolean zChanged = composerStartRestartGroup.changed(icon) | composerStartRestartGroup.changed(context);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = icon.loadDrawable(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Drawable drawable = (Drawable) objRememberedValue;
            if (drawable == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    textContextMenuHelperApi28$$ExternalSyntheticLambda2 = new TextContextMenuHelperApi28$$ExternalSyntheticLambda2(0);
                    textContextMenuHelperApi28$$ExternalSyntheticLambda2.f$0 = this;
                    textContextMenuHelperApi28$$ExternalSyntheticLambda2.f$1 = icon;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(textContextMenuHelperApi28$$ExternalSyntheticLambda2);
                }
                return;
            }
            IconBox(drawable, composerStartRestartGroup, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            textContextMenuHelperApi28$$ExternalSyntheticLambda2 = new TextContextMenuHelperApi28$$ExternalSyntheticLambda2(1);
            textContextMenuHelperApi28$$ExternalSyntheticLambda2.f$0 = this;
            textContextMenuHelperApi28$$ExternalSyntheticLambda2.f$1 = icon;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(textContextMenuHelperApi28$$ExternalSyntheticLambda2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IconBox(android.graphics.drawable.Drawable r5, androidx.compose.runtime.Composer r6, int r7) {
        /*
            r4 = this;
            r0 = 257732500(0xf5caf94, float:1.08806526E-29)
            androidx.compose.runtime.Composer r6 = r6.startRestartGroup(r0)
            boolean r0 = r6.changedInstance(r5)
            r1 = 2
            if (r0 == 0) goto L10
            r0 = 4
            goto L11
        L10:
            r0 = r1
        L11:
            r7 = r7 | r0
            r0 = r7 & 3
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L1a
            r0 = r3
            goto L1b
        L1a:
            r0 = r2
        L1b:
            r7 = r7 & r3
            boolean r7 = r6.shouldExecute(r0, r7)
            if (r7 == 0) goto L67
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L2d
            java.lang.String r7 = "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:274)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r7)
        L2d:
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            float r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.IconSize
            androidx.compose.ui.Modifier r7 = androidx.compose.foundation.layout.SizeKt.m139size3ABfNKs(r7, r0)
            boolean r0 = r6.changedInstance(r5)
            java.lang.Object r3 = r6.rememberedValue()
            if (r0 != 0) goto L47
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r3 != r0) goto L54
        L47:
            androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28$$ExternalSyntheticLambda4 r3 = new androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28$$ExternalSyntheticLambda4
            r3.<init>()
            r3.f$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r3)
        L54:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.draw.DrawModifierKt.drawBehind(r7, r3)
            androidx.compose.foundation.layout.BoxKt.Box(r7, r6, r2)
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L6a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L6a
        L67:
            r6.skipToGroupEnd()
        L6a:
            androidx.compose.runtime.ScopeUpdateScope r6 = r6.endRestartGroup()
            if (r6 == 0) goto L7f
            androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28$$ExternalSyntheticLambda2 r7 = new androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28$$ExternalSyntheticLambda2
            r7.<init>(r1)
            r7.f$0 = r4
            r7.f$1 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateScope(r7)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.IconBox(android.graphics.drawable.Drawable, androidx.compose.runtime.Composer, int):void");
    }
}
