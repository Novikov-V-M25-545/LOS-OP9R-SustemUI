package androidx.compose.material3;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.tokens.SmallIconButtonTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import java.lang.invoke.VarHandle;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class IconKt {
    public static final Modifier DefaultIconSizeModifier;

    static {
        Modifier.Companion companion = Modifier.Companion;
        float f = SmallIconButtonTokens.ContainerHeight;
        DefaultIconSizeModifier = SizeKt.m139size3ABfNKs(companion, SmallIconButtonTokens.IconSize);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Icon(androidx.compose.ui.graphics.painter.Painter r9, com.android.systemui.common.ui.compose.IconKt$sam$androidx_compose_ui_graphics_ColorProducer$0 r10, java.lang.String r11, androidx.compose.ui.Modifier r12, androidx.compose.runtime.Composer r13, int r14) {
        /*
            r0 = 1755070997(0x689c4215, float:5.9032654E24)
            androidx.compose.runtime.Composer r6 = r13.startRestartGroup(r0)
            r13 = r14 & 6
            if (r13 != 0) goto L16
            boolean r13 = r6.changedInstance(r9)
            if (r13 == 0) goto L13
            r13 = 4
            goto L14
        L13:
            r13 = 2
        L14:
            r13 = r13 | r14
            goto L17
        L16:
            r13 = r14
        L17:
            r0 = r14 & 48
            if (r0 != 0) goto L27
            boolean r0 = r6.changedInstance(r10)
            if (r0 == 0) goto L24
            r0 = 32
            goto L26
        L24:
            r0 = 16
        L26:
            r13 = r13 | r0
        L27:
            r0 = r14 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L37
            boolean r0 = r6.changed(r11)
            if (r0 == 0) goto L34
            r0 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r0 = 128(0x80, float:1.8E-43)
        L36:
            r13 = r13 | r0
        L37:
            r0 = r14 & 3072(0xc00, float:4.305E-42)
            if (r0 != 0) goto L47
            boolean r0 = r6.changed(r12)
            if (r0 == 0) goto L44
            r0 = 2048(0x800, float:2.87E-42)
            goto L46
        L44:
            r0 = 1024(0x400, float:1.435E-42)
        L46:
            r13 = r13 | r0
        L47:
            r0 = r13 & 1171(0x493, float:1.641E-42)
            r1 = 1170(0x492, float:1.64E-42)
            r2 = 1
            if (r0 == r1) goto L50
            r0 = r2
            goto L51
        L50:
            r0 = 0
        L51:
            r1 = r13 & 1
            boolean r0 = r6.shouldExecute(r0, r1)
            if (r0 == 0) goto La5
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L64
            java.lang.String r0 = "androidx.compose.material3.Icon (Icon.kt:190)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0)
        L64:
            long r4 = androidx.compose.ui.graphics.Color.Unspecified
            boolean r0 = r6.changedInstance(r10)
            java.lang.Object r1 = r6.rememberedValue()
            if (r0 != 0) goto L78
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L85
        L78:
            androidx.compose.material3.IconKt$$ExternalSyntheticLambda1 r1 = new androidx.compose.material3.IconKt$$ExternalSyntheticLambda1
            r1.<init>(r2)
            r1.f$0 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r1)
        L85:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.draw.DrawModifierKt.drawWithCache(r12, r1)
            r0 = r13 & 14
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            int r13 = r13 >> 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            r7 = r0 | r13
            r8 = 0
            r1 = r9
            r2 = r11
            m269Iconww6aTOc(r1, r2, r3, r4, r6, r7, r8)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto Laa
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Laa
        La5:
            r1 = r9
            r2 = r11
            r6.skipToGroupEnd()
        Laa:
            androidx.compose.runtime.ScopeUpdateScope r9 = r6.endRestartGroup()
            if (r9 == 0) goto Lc5
            androidx.compose.material3.IconKt$$ExternalSyntheticLambda5 r11 = new androidx.compose.material3.IconKt$$ExternalSyntheticLambda5
            r11.<init>()
            r11.f$0 = r1
            r11.f$1 = r10
            r11.f$2 = r2
            r11.f$3 = r12
            r11.f$4 = r14
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateScope(r11)
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.IconKt.Icon(androidx.compose.ui.graphics.painter.Painter, com.android.systemui.common.ui.compose.IconKt$sam$androidx_compose_ui_graphics_ColorProducer$0, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c7  */
    /* JADX INFO: renamed from: Icon-ww6aTOc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m270Iconww6aTOc(androidx.compose.ui.graphics.vector.ImageVector r12, java.lang.String r13, androidx.compose.ui.Modifier r14, long r15, androidx.compose.runtime.Composer r17, int r18, int r19) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.IconKt.m270Iconww6aTOc(androidx.compose.ui.graphics.vector.ImageVector, java.lang.String, androidx.compose.ui.Modifier, long, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: renamed from: Icon-ww6aTOc, reason: not valid java name */
    public static final void m268Iconww6aTOc(AndroidImageBitmap androidImageBitmap, String str, Modifier modifier, long j, Composer composer, int i) {
        int i2;
        String str2;
        Modifier modifier2;
        long j2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1092052280);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(androidImageBitmap) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.Icon (Icon.kt:105)");
            }
            boolean zChanged = composerStartRestartGroup.changed(androidImageBitmap);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new BitmapPainter(androidImageBitmap);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            str2 = str;
            modifier2 = modifier;
            j2 = j;
            m269Iconww6aTOc((BitmapPainter) objRememberedValue, str2, modifier2, j2, composerStartRestartGroup, i2 & 8176, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            str2 = str;
            modifier2 = modifier;
            j2 = j;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            IconKt$$ExternalSyntheticLambda0 iconKt$$ExternalSyntheticLambda0 = new IconKt$$ExternalSyntheticLambda0();
            iconKt$$ExternalSyntheticLambda0.f$0 = androidImageBitmap;
            iconKt$$ExternalSyntheticLambda0.f$1 = str2;
            iconKt$$ExternalSyntheticLambda0.f$2 = modifier2;
            iconKt$$ExternalSyntheticLambda0.f$3 = j2;
            iconKt$$ExternalSyntheticLambda0.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(iconKt$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0128  */
    /* JADX INFO: renamed from: Icon-ww6aTOc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m269Iconww6aTOc(androidx.compose.ui.graphics.painter.Painter r16, java.lang.String r17, androidx.compose.ui.Modifier r18, long r19, androidx.compose.runtime.Composer r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.IconKt.m269Iconww6aTOc(androidx.compose.ui.graphics.painter.Painter, java.lang.String, androidx.compose.ui.Modifier, long, androidx.compose.runtime.Composer, int, int):void");
    }
}
