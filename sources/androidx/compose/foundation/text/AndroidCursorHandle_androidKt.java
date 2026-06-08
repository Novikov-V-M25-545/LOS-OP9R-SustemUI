package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidCursorHandle_androidKt {
    public static final float CursorHandleHeight;
    public static final float CursorHandleWidth;

    static {
        float fM739constructorimpl = Dp.m739constructorimpl(25);
        CursorHandleHeight = fM739constructorimpl;
        CursorHandleWidth = Dp.m739constructorimpl(Dp.m739constructorimpl(fM739constructorimpl * 2.0f) / 2.4142137f);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX INFO: renamed from: CursorHandle-USBMPiE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m184CursorHandleUSBMPiE(androidx.compose.foundation.text.selection.OffsetProvider r6, androidx.compose.ui.Modifier r7, long r8, androidx.compose.runtime.Composer r10, int r11, int r12) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.AndroidCursorHandle_androidKt.m184CursorHandleUSBMPiE(androidx.compose.foundation.text.selection.OffsetProvider, androidx.compose.ui.Modifier, long, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void DefaultCursorHandle(Modifier modifier, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(694251107);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = i | (composerStartRestartGroup.changed(modifier) ? 4 : 2);
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.text.DefaultCursorHandle (AndroidCursorHandle.android.kt:82)");
            }
            Modifier modifierM141sizeVpY3zN4 = SizeKt.m141sizeVpY3zN4(modifier, CursorHandleWidth, CursorHandleHeight);
            Function1 function1 = InspectableValueKt.NoInspectorInfo;
            SpacerKt.Spacer(ComposedModifierKt.composed(modifierM141sizeVpY3zN4, AndroidCursorHandle_androidKt$drawCursorHandle$1.INSTANCE), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AndroidCursorHandle_androidKt$$ExternalSyntheticLambda2 androidCursorHandle_androidKt$$ExternalSyntheticLambda2 = new AndroidCursorHandle_androidKt$$ExternalSyntheticLambda2();
            androidCursorHandle_androidKt$$ExternalSyntheticLambda2.f$0 = modifier;
            androidCursorHandle_androidKt$$ExternalSyntheticLambda2.f$2 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(androidCursorHandle_androidKt$$ExternalSyntheticLambda2);
        }
    }
}
