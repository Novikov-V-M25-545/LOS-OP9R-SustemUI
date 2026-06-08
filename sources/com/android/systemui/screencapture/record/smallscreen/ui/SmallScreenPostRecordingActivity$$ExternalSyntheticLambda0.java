package com.android.systemui.screencapture.record.smallscreen.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SmallScreenPostRecordingActivity$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SmallScreenPostRecordingActivity f$0;

    public /* synthetic */ SmallScreenPostRecordingActivity$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        int i2 = 2;
        SmallScreenPostRecordingActivity smallScreenPostRecordingActivity = this.f$0;
        Composer composer = (Composer) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                int iIntValue = num.intValue();
                int i3 = SmallScreenPostRecordingActivity.$r8$clinit;
                if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity.onCreate.<anonymous> (SmallScreenPostRecordingActivity.kt:92)");
                    }
                    SmallScreenPostRecordingActivity$$ExternalSyntheticLambda0 smallScreenPostRecordingActivity$$ExternalSyntheticLambda0 = new SmallScreenPostRecordingActivity$$ExternalSyntheticLambda0(i2);
                    smallScreenPostRecordingActivity$$ExternalSyntheticLambda0.f$0 = smallScreenPostRecordingActivity;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(1304072979, true, smallScreenPostRecordingActivity$$ExternalSyntheticLambda0, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            case 1:
                num.getClass();
                int i4 = SmallScreenPostRecordingActivity.$r8$clinit;
                smallScreenPostRecordingActivity.Content(composer, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            default:
                int iIntValue2 = num.intValue();
                int i5 = SmallScreenPostRecordingActivity.$r8$clinit;
                if (!composer.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity.onCreate.<anonymous>.<anonymous> (SmallScreenPostRecordingActivity.kt:92)");
                    }
                    smallScreenPostRecordingActivity.Content(composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
        }
        return unit;
    }
}
