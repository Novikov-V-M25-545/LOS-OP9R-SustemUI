package com.android.systemui.keyboard.shortcut;

import android.hardware.input.InputGestureData;
import android.hardware.input.InputSettings;
import com.android.systemui.keyboard.shortcut.data.repository.CustomInputGesturesRepository;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperCoreStartable$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShortcutHelperCoreStartable f$0;

    public /* synthetic */ ShortcutHelperCoreStartable$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List customInputGestures;
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        ShortcutHelperCoreStartable shortcutHelperCoreStartable = this.f$0;
        switch (i) {
            case 0:
                ShortcutHelperCoreStartable$showShortcutHelper$1 shortcutHelperCoreStartable$showShortcutHelper$1 = new ShortcutHelperCoreStartable$showShortcutHelper$1(shortcutHelperCoreStartable, null);
                ActivityStarter activityStarter = shortcutHelperCoreStartable.activityStarter;
                ShortcutHelperCoreStartable$dismissKeyguardThenPerformShortcutHelperAction$1 shortcutHelperCoreStartable$dismissKeyguardThenPerformShortcutHelperAction$1 = new ShortcutHelperCoreStartable$dismissKeyguardThenPerformShortcutHelperAction$1();
                shortcutHelperCoreStartable$dismissKeyguardThenPerformShortcutHelperAction$1.this$0 = shortcutHelperCoreStartable;
                shortcutHelperCoreStartable$dismissKeyguardThenPerformShortcutHelperAction$1.$action = shortcutHelperCoreStartable$showShortcutHelper$1;
                VarHandle.storeStoreFence();
                activityStarter.dismissKeyguardThenExecute(shortcutHelperCoreStartable$dismissKeyguardThenPerformShortcutHelperAction$1, ShortcutHelperCoreStartable$dismissKeyguardThenPerformShortcutHelperAction$2.INSTANCE, true);
                break;
            case 1:
                shortcutHelperCoreStartable.stateRepository.hide();
                break;
            case 2:
                shortcutHelperCoreStartable.stateRepository.hide();
                break;
            default:
                CustomInputGesturesRepository customInputGesturesRepository = shortcutHelperCoreStartable.customInputGesturesRepository;
                customInputGesturesRepository.getClass();
                if (InputSettings.isCustomizableInputGesturesFeatureFlagEnabled()) {
                    customInputGestures = customInputGesturesRepository.getInputManager().getCustomInputGestures(InputGestureData.Filter.KEY);
                    customInputGestures.getClass();
                } else {
                    customInputGestures = EmptyList.INSTANCE;
                }
                customInputGesturesRepository._customInputGesture.setValue(customInputGestures);
                break;
        }
        return unit;
    }
}
