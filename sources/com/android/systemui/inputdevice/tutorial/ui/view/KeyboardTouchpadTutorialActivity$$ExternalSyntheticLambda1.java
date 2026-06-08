package com.android.systemui.inputdevice.tutorial.ui.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.inputdevice.tutorial.ui.viewmodel.KeyboardTouchpadTutorialViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyboardTouchpadTutorialActivity f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;

    public /* synthetic */ KeyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        int i2 = 1;
        switch (i) {
            case 0:
                KeyboardTouchpadTutorialActivity keyboardTouchpadTutorialActivity = this.f$0;
                boolean z = this.f$1;
                boolean z2 = this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i3 = KeyboardTouchpadTutorialActivity.$r8$clinit;
                if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity.onCreate.<anonymous> (KeyboardTouchpadTutorialActivity.kt:102)");
                    }
                    KeyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1 keyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1 = new KeyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1(i2);
                    keyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1.f$0 = keyboardTouchpadTutorialActivity;
                    keyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1.f$1 = z;
                    keyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1.f$2 = z2;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(-93451470, true, keyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            default:
                KeyboardTouchpadTutorialActivity keyboardTouchpadTutorialActivity2 = this.f$0;
                boolean z3 = this.f$1;
                boolean z4 = this.f$2;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i4 = KeyboardTouchpadTutorialActivity.$r8$clinit;
                if (!composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composer2.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity.onCreate.<anonymous>.<anonymous> (KeyboardTouchpadTutorialActivity.kt:103)");
                    }
                    KeyboardTouchpadTutorialActivityKt.KeyboardTouchpadTutorialContainer((KeyboardTouchpadTutorialViewModel) keyboardTouchpadTutorialActivity2.vm$delegate.getValue(), keyboardTouchpadTutorialActivity2.touchpadTutorialScreensProvider, z3, z4, composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
        }
        return unit;
    }
}
