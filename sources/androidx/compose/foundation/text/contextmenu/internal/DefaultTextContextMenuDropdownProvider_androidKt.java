package androidx.compose.foundation.text.contextmenu.internal;

import android.content.Context;
import androidx.compose.foundation.contextmenu.ContextMenuSpec;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuData;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProviderKt;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProviderKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.PainterModifierKt;
import androidx.compose.ui.graphics.AndroidBlendMode_androidKt;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.window.PopupProperties;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DefaultTextContextMenuDropdownProvider_androidKt {
    public static final PopupProperties DefaultPopupProperties = new PopupProperties(14, true);

    /* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdownProvider_androidKt$OpenContextMenu$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Function2 {
        public /* synthetic */ TextContextMenuDataProvider $dataProvider;
        public /* synthetic */ TextContextMenuSession $session;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Composer composer = (Composer) obj;
            int iIntValue = ((Number) obj2).intValue();
            if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.foundation.text.contextmenu.internal.OpenContextMenu.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:124)");
                }
                boolean zChanged = composer.changed(this.$dataProvider);
                TextContextMenuDataProvider textContextMenuDataProvider = this.$dataProvider;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = SnapshotStateKt.derivedStateOf(new DefaultTextContextMenuDropdownProvider_androidKt$OpenContextMenu$2$data$2$1(0, textContextMenuDataProvider, TextContextMenuDataProvider.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0));
                    composer.updateRememberedValue(objRememberedValue);
                }
                DefaultTextContextMenuDropdownProvider_androidKt.DefaultTextContextMenuDropdown(this.$session, (TextContextMenuData) ((State) objRememberedValue).getValue(), composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void DefaultTextContextMenuDropdown(androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession r7, androidx.compose.foundation.text.contextmenu.data.TextContextMenuData r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            r0 = 1904307118(0x71816bae, float:1.2817198E30)
            androidx.compose.runtime.Composer r4 = r9.startRestartGroup(r0)
            boolean r9 = r4.changed(r7)
            r0 = 4
            if (r9 == 0) goto L10
            r9 = r0
            goto L11
        L10:
            r9 = 2
        L11:
            r9 = r9 | r10
            boolean r10 = r4.changedInstance(r8)
            if (r10 == 0) goto L1b
            r10 = 32
            goto L1d
        L1b:
            r10 = 16
        L1d:
            r9 = r9 | r10
            r10 = r9 & 19
            r1 = 18
            r2 = 0
            r3 = 1
            if (r10 == r1) goto L28
            r10 = r3
            goto L29
        L28:
            r10 = r2
        L29:
            r1 = r9 & 1
            boolean r10 = r4.shouldExecute(r10, r1)
            if (r10 == 0) goto L91
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L3c
            java.lang.String r10 = "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:133)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r10)
        L3c:
            r10 = -1009462744(0xffffffffc3d4d228, float:-425.64185)
            r4.startReplaceGroup(r10)
            androidx.compose.runtime.StaticProvidableCompositionLocal r10 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalContext
            java.lang.Object r10 = r4.consume(r10)
            android.content.Context r10 = (android.content.Context) r10
            r4.endReplaceGroup()
            boolean r1 = r4.changedInstance(r8)
            r9 = r9 & 14
            if (r9 == r0) goto L56
            goto L57
        L56:
            r2 = r3
        L57:
            r9 = r1 | r2
            boolean r0 = r4.changedInstance(r10)
            r9 = r9 | r0
            java.lang.Object r0 = r4.rememberedValue()
            if (r9 != 0) goto L6c
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r0 != r9) goto L7d
        L6c:
            androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda4 r0 = new androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda4
            r0.<init>()
            r0.f$0 = r8
            r0.f$1 = r10
            r0.f$2 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r0)
        L7d:
            r3 = r0
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r5 = 0
            r6 = 3
            r1 = 0
            r2 = 0
            androidx.compose.foundation.contextmenu.ContextMenuUiKt.ContextMenuColumnBuilder(r1, r2, r3, r4, r5, r6)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L94
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L94
        L91:
            r4.skipToGroupEnd()
        L94:
            androidx.compose.runtime.ScopeUpdateScope r9 = r4.endRestartGroup()
            if (r9 == 0) goto La9
            androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda5 r10 = new androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda5
            r10.<init>()
            r10.f$0 = r7
            r10.f$1 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateScope(r10)
        La9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdownProvider_androidKt.DefaultTextContextMenuDropdown(androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession, androidx.compose.foundation.text.contextmenu.data.TextContextMenuData, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: renamed from: IconBox-RPmYEkk, reason: not valid java name */
    public static final void m204IconBoxRPmYEkk(int i, long j, Composer composer, int i2) {
        int i3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda7 defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda7;
        BlendModeColorFilter blendModeColorFilter;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1240244237);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(j) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.text.contextmenu.internal.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:166)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.LocalContext);
            boolean zChanged = ((i3 & 14) == 4) | composerStartRestartGroup.changed(context);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = Integer.valueOf(context.obtainStyledAttributes(new int[]{i}).getResourceId(0, -1));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            int iIntValue = ((Number) objRememberedValue).intValue();
            if (iIntValue == -1) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda7 = new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda7(0);
                    defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda7.f$0 = i;
                    defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda7.f$1 = j;
                    defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda7.f$2 = i2;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda7);
                }
                return;
            }
            Painter painterPainterResource = PainterResources_androidKt.painterResource(iIntValue, composerStartRestartGroup, 0);
            boolean z = (i3 & 112) == 32;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue2 == Composer.Companion.getEmpty()) {
                if (j == 16) {
                    blendModeColorFilter = null;
                } else {
                    blendModeColorFilter = new BlendModeColorFilter(new android.graphics.BlendModeColorFilter(ColorKt.m445toArgb8_81llA(j), AndroidBlendMode_androidKt.m406toAndroidBlendModes9anfk8(5)));
                    blendModeColorFilter.color = j;
                    blendModeColorFilter.blendMode = 5;
                    VarHandle.storeStoreFence();
                }
                objRememberedValue2 = blendModeColorFilter;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Modifier modifierM139size3ABfNKs = SizeKt.m139size3ABfNKs(Modifier.Companion, ContextMenuSpec.IconSize);
            ContentScale.Companion.getClass();
            BoxKt.Box(PainterModifierKt.paint$default(modifierM139size3ABfNKs, painterPainterResource, null, ContentScale.Companion.Fit, 0.0f, (BlendModeColorFilter) objRememberedValue2, 22), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda7 = new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda7(1);
            defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda7.f$0 = i;
            defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda7.f$1 = j;
            defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda7.f$2 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void OpenContextMenu(androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession r8, androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider r9, kotlin.jvm.functions.Function0 r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdownProvider_androidKt.OpenContextMenu(androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession, androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    public static final void ProvideDefaultTextContextMenuDropdown(Modifier modifier, Function2 function2, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Function2 function22;
        Composer composerStartRestartGroup = composer.startRestartGroup(1392105195);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.text.contextmenu.internal.ProvideDefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:85)");
            }
            modifier2 = modifier;
            function22 = function2;
            BasicTextContextMenuProviderKt.ProvideBasicTextContextMenu(modifier2, TextContextMenuProviderKt.LocalTextContextMenuDropdownProvider, ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$636288403, function22, composerStartRestartGroup, (i2 & 14) | 432 | ((i2 << 6) & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            function22 = function2;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda0 defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda0 = new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda0();
            defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda0.f$0 = modifier2;
            defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda0.f$1 = function22;
            defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda0);
        }
    }
}
