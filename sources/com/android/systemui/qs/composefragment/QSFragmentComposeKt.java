package com.android.systemui.qs.composefragment;

import android.content.ContentResolver;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function2;
import lineageos.providers.LineageSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class QSFragmentComposeKt {
    public static final QSFragmentComposeKt$instanceProvider$1 instanceProvider = new QSFragmentComposeKt$instanceProvider$1();

    public static final void AlwaysDarkMode(Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-2113850158);
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.composefragment.AlwaysDarkMode (QSFragmentCompose.kt:1607)");
            }
            composerStartRestartGroup.startReplaceGroup(-899456105);
            function2.invoke(composerStartRestartGroup, 6);
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            QSFragmentComposeKt$$ExternalSyntheticLambda4 qSFragmentComposeKt$$ExternalSyntheticLambda4 = new QSFragmentComposeKt$$ExternalSyntheticLambda4();
            qSFragmentComposeKt$$ExternalSyntheticLambda4.f$0 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(qSFragmentComposeKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void MediaObject(com.android.compose.animation.scene.ContentScope r20, com.android.systemui.media.controls.ui.view.MediaHost r21, androidx.compose.ui.Modifier r22, com.android.systemui.media.controls.ui.controller.MediaViewLogger r23, com.android.systemui.dagger.DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 r24, com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle r25, kotlin.jvm.functions.Function0 r26, com.android.systemui.media.remedia.ui.compose.MediaUiBehavior r27, kotlin.jvm.functions.Function1 r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
        /*
            Method dump skipped, instruction units count: 532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.QSFragmentComposeKt.MediaObject(com.android.compose.animation.scene.ContentScope, com.android.systemui.media.controls.ui.view.MediaHost, androidx.compose.ui.Modifier, com.android.systemui.media.controls.ui.controller.MediaViewLogger, com.android.systemui.dagger.DaggerReferenceGlobalRootComponent$ReferenceSysUIComponentImpl$SwitchingProvider$14, com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle, kotlin.jvm.functions.Function0, com.android.systemui.media.remedia.ui.compose.MediaUiBehavior, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x026b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void QuickQuickSettingsLayout(kotlin.jvm.functions.Function2 r22, kotlin.jvm.functions.Function2 r23, kotlin.jvm.functions.Function2 r24, boolean r25, androidx.compose.runtime.Composer r26, int r27) {
        /*
            Method dump skipped, instruction units count: 763
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.QSFragmentComposeKt.QuickQuickSettingsLayout(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0264  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void QuickSettingsLayout(kotlin.jvm.functions.Function2 r23, kotlin.jvm.functions.Function2 r24, kotlin.jvm.functions.Function2 r25, boolean r26, androidx.compose.runtime.Composer r27, int r28) {
        /*
            Method dump skipped, instruction units count: 757
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.QSFragmentComposeKt.QuickSettingsLayout(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, androidx.compose.runtime.Composer, int):void");
    }

    public static final float access$qsHorizontalMargin(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.qs.composefragment.qsHorizontalMargin (QSFragmentCompose.kt:1587)");
        }
        float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.qs_horizontal_margin, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fDimensionResource;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.android.systemui.qs.composefragment.QsBrightnessSettings rememberQsBrightnessSettings(androidx.compose.runtime.Composer r6) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "com.android.systemui.qs.composefragment.rememberQsBrightnessSettings (QSFragmentCompose.kt:1629)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0)
        Lb:
            androidx.compose.runtime.StaticProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalContext
            java.lang.Object r0 = r6.consume(r0)
            android.content.Context r0 = (android.content.Context) r0
            java.lang.Object r1 = r6.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r2.getEmpty()
            if (r1 != r3) goto L26
            android.content.ContentResolver r1 = r0.getContentResolver()
            r6.updateRememberedValue(r1)
        L26:
            android.content.ContentResolver r1 = (android.content.ContentResolver) r1
            java.lang.Object r3 = r6.rememberedValue()
            java.lang.Object r4 = r2.getEmpty()
            if (r3 != r4) goto L3d
            com.android.systemui.qs.composefragment.QsBrightnessSettings r3 = rememberQsBrightnessSettings$readCurrent(r1)
            androidx.compose.runtime.ParcelableSnapshotMutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3)
            r6.updateRememberedValue(r3)
        L3d:
            androidx.compose.runtime.MutableState r3 = (androidx.compose.runtime.MutableState) r3
            boolean r4 = r6.changedInstance(r0)
            boolean r5 = r6.changedInstance(r1)
            r4 = r4 | r5
            java.lang.Object r5 = r6.rememberedValue()
            if (r4 != 0) goto L54
            java.lang.Object r2 = r2.getEmpty()
            if (r5 != r2) goto L65
        L54:
            com.android.systemui.qs.composefragment.QSFragmentComposeKt$$ExternalSyntheticLambda7 r5 = new com.android.systemui.qs.composefragment.QSFragmentComposeKt$$ExternalSyntheticLambda7
            r5.<init>()
            r5.f$0 = r1
            r5.f$1 = r0
            r5.f$2 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r5)
        L65:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            androidx.compose.runtime.EffectsKt.DisposableEffect(r0, r5, r6)
            java.lang.Object r6 = r3.getValue()
            com.android.systemui.qs.composefragment.QsBrightnessSettings r6 = (com.android.systemui.qs.composefragment.QsBrightnessSettings) r6
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L7b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L7b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.QSFragmentComposeKt.rememberQsBrightnessSettings(androidx.compose.runtime.Composer):com.android.systemui.qs.composefragment.QsBrightnessSettings");
    }

    public static final QsBrightnessSettings rememberQsBrightnessSettings$readCurrent(ContentResolver contentResolver) {
        Object objCreateFailure;
        Object objCreateFailure2;
        try {
            objCreateFailure = Integer.valueOf(LineageSettings.Secure.getIntForUser(contentResolver, "qs_brightness_slider_position", 0, -2));
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (Result.m2649exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = 0;
        }
        int iIntValue = ((Number) objCreateFailure).intValue();
        try {
            objCreateFailure2 = Integer.valueOf(LineageSettings.Secure.getIntForUser(contentResolver, "qs_show_brightness_slider", 1, -2));
        } catch (Throwable th2) {
            objCreateFailure2 = ResultKt.createFailure(th2);
        }
        if (Result.m2649exceptionOrNullimpl(objCreateFailure2) != null) {
            objCreateFailure2 = 1;
        }
        int iIntValue2 = ((Number) objCreateFailure2).intValue();
        boolean z = iIntValue == 0;
        QsBrightnessSettings qsBrightnessSettings = new QsBrightnessSettings();
        qsBrightnessSettings.sliderAtTop = z;
        qsBrightnessSettings.showSlider = iIntValue2;
        VarHandle.storeStoreFence();
        return qsBrightnessSettings;
    }
}
