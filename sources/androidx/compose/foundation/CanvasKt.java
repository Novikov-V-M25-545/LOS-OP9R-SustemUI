package androidx.compose.foundation;

import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CanvasKt {
    public static final void Canvas(Modifier modifier, Function1 function1, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-932836462);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.Canvas (Canvas.kt:40)");
            }
            SpacerKt.Spacer(DrawModifierKt.drawBehind(modifier, function1), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CanvasKt$$ExternalSyntheticLambda0 canvasKt$$ExternalSyntheticLambda0 = new CanvasKt$$ExternalSyntheticLambda0();
            canvasKt$$ExternalSyntheticLambda0.f$0 = modifier;
            canvasKt$$ExternalSyntheticLambda0.f$1 = function1;
            canvasKt$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(canvasKt$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Canvas(androidx.compose.ui.Modifier r6, java.lang.String r7, kotlin.jvm.functions.Function1 r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            r0 = -1162737955(0xffffffffbab206dd, float:-0.0013582368)
            androidx.compose.runtime.Composer r9 = r9.startRestartGroup(r0)
            r0 = r10 & 6
            if (r0 != 0) goto L16
            boolean r0 = r9.changed(r6)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r10
            goto L17
        L16:
            r0 = r10
        L17:
            r1 = r10 & 48
            r2 = 32
            if (r1 != 0) goto L28
            boolean r1 = r9.changed(r7)
            if (r1 == 0) goto L25
            r1 = r2
            goto L27
        L25:
            r1 = 16
        L27:
            r0 = r0 | r1
        L28:
            r1 = r10 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L38
            boolean r1 = r9.changedInstance(r8)
            if (r1 == 0) goto L35
            r1 = 256(0x100, float:3.59E-43)
            goto L37
        L35:
            r1 = 128(0x80, float:1.8E-43)
        L37:
            r0 = r0 | r1
        L38:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            r4 = 0
            r5 = 1
            if (r1 == r3) goto L42
            r1 = r5
            goto L43
        L42:
            r1 = r4
        L43:
            r3 = r0 & 1
            boolean r1 = r9.shouldExecute(r1, r3)
            if (r1 == 0) goto L8e
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L56
            java.lang.String r1 = "androidx.compose.foundation.Canvas (Canvas.kt:60)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1)
        L56:
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.draw.DrawModifierKt.drawBehind(r6, r8)
            r0 = r0 & 112(0x70, float:1.57E-43)
            if (r0 != r2) goto L5f
            goto L60
        L5f:
            r5 = r4
        L60:
            java.lang.Object r0 = r9.rememberedValue()
            if (r5 != 0) goto L6e
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto L7b
        L6e:
            androidx.compose.foundation.CanvasKt$$ExternalSyntheticLambda1 r0 = new androidx.compose.foundation.CanvasKt$$ExternalSyntheticLambda1
            r0.<init>()
            r0.f$0 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r0)
        L7b:
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r1, r4, r0)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r9, r4)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L91
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L91
        L8e:
            r9.skipToGroupEnd()
        L91:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto Laa
            androidx.compose.foundation.CanvasKt$$ExternalSyntheticLambda2 r0 = new androidx.compose.foundation.CanvasKt$$ExternalSyntheticLambda2
            r0.<init>()
            r0.f$0 = r6
            r0.f$1 = r7
            r0.f$2 = r8
            r0.f$3 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateScope(r0)
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.CanvasKt.Canvas(androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }
}
