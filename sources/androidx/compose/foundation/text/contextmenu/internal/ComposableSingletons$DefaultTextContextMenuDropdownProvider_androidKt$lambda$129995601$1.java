package androidx.compose.foundation.text.contextmenu.internal;

import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt$lambda$129995601$1 implements Function5 {
    public final /* synthetic */ int $r8$classId;
    public static final ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt$lambda$129995601$1 INSTANCE$1 = new ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt$lambda$129995601$1(1);
    public static final ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt$lambda$129995601$1 INSTANCE = new ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt$lambda$129995601$1(0);
    public static final ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt$lambda$129995601$1 INSTANCE$2 = new ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt$lambda$129995601$1(2);

    public /* synthetic */ ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt$lambda$129995601$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i;
        int i2;
        int i3;
        switch (this.$r8$classId) {
            case 0:
                TextContextMenuSession textContextMenuSession = (TextContextMenuSession) obj;
                TextContextMenuDataProvider textContextMenuDataProvider = (TextContextMenuDataProvider) obj2;
                Function0 function0 = (Function0) obj3;
                Composer composer = (Composer) obj4;
                int iIntValue = ((Number) obj5).intValue();
                if ((iIntValue & 6) == 0) {
                    i = ((iIntValue & 8) == 0 ? composer.changed(textContextMenuSession) : composer.changedInstance(textContextMenuSession) ? 4 : 2) | iIntValue;
                } else {
                    i = iIntValue;
                }
                if ((iIntValue & 48) == 0) {
                    i |= (iIntValue & 64) == 0 ? composer.changed(textContextMenuDataProvider) : composer.changedInstance(textContextMenuDataProvider) ? 32 : 16;
                }
                if ((iIntValue & 384) == 0) {
                    i |= composer.changedInstance(function0) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
                }
                if (composer.shouldExecute((i & 1171) != 1170, i & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$129995601.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:75)");
                    }
                    DefaultTextContextMenuDropdownProvider_androidKt.OpenContextMenu(textContextMenuSession, textContextMenuDataProvider, function0, composer, i & 1022);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                TextContextMenuSession textContextMenuSession2 = (TextContextMenuSession) obj;
                TextContextMenuDataProvider textContextMenuDataProvider2 = (TextContextMenuDataProvider) obj2;
                Function0 function02 = (Function0) obj3;
                Composer composer2 = (Composer) obj4;
                int iIntValue2 = ((Number) obj5).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i2 = ((iIntValue2 & 8) == 0 ? composer2.changed(textContextMenuSession2) : composer2.changedInstance(textContextMenuSession2) ? 4 : 2) | iIntValue2;
                } else {
                    i2 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i2 |= (iIntValue2 & 64) == 0 ? composer2.changed(textContextMenuDataProvider2) : composer2.changedInstance(textContextMenuDataProvider2) ? 32 : 16;
                }
                if ((iIntValue2 & 384) == 0) {
                    i2 |= composer2.changedInstance(function02) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
                }
                if (composer2.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$-1357803046.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:99)");
                    }
                    DefaultTextContextMenuDropdownProvider_androidKt.OpenContextMenu(textContextMenuSession2, textContextMenuDataProvider2, function02, composer2, i2 & 1022);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
            default:
                TextContextMenuSession textContextMenuSession3 = (TextContextMenuSession) obj;
                TextContextMenuDataProvider textContextMenuDataProvider3 = (TextContextMenuDataProvider) obj2;
                Function0 function03 = (Function0) obj3;
                Composer composer3 = (Composer) obj4;
                int iIntValue3 = ((Number) obj5).intValue();
                if ((iIntValue3 & 6) == 0) {
                    i3 = ((iIntValue3 & 8) == 0 ? composer3.changed(textContextMenuSession3) : composer3.changedInstance(textContextMenuSession3) ? 4 : 2) | iIntValue3;
                } else {
                    i3 = iIntValue3;
                }
                if ((iIntValue3 & 48) == 0) {
                    i3 |= (iIntValue3 & 64) == 0 ? composer3.changed(textContextMenuDataProvider3) : composer3.changedInstance(textContextMenuDataProvider3) ? 32 : 16;
                }
                if ((iIntValue3 & 384) == 0) {
                    i3 |= composer3.changedInstance(function03) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
                }
                if (composer3.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.lambda$636288403.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:90)");
                    }
                    DefaultTextContextMenuDropdownProvider_androidKt.OpenContextMenu(textContextMenuSession3, textContextMenuDataProvider3, function03, composer3, i3 & 1022);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
