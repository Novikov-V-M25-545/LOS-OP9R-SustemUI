package com.android.systemui.inputdevice.tutorial;

import com.android.systemui.log.ConstantStringsLoggerImpl;
import com.android.systemui.log.LogBuffer;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InputDeviceTutorialLogger {
    public /* synthetic */ ConstantStringsLoggerImpl $$delegate_0;
    public LogBuffer buffer;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TutorialContext {
        public static final /* synthetic */ TutorialContext[] $VALUES;
        public static final TutorialContext KEYBOARD_TOUCHPAD_TUTORIAL;
        public static final TutorialContext TOUCHPAD_TUTORIAL;
        private final String string;

        static {
            TutorialContext tutorialContext = new TutorialContext(0, "KEYBOARD_TOUCHPAD_TUTORIAL", "keyboard touchpad tutorial");
            KEYBOARD_TOUCHPAD_TUTORIAL = tutorialContext;
            TutorialContext tutorialContext2 = new TutorialContext(1, "TOUCHPAD_TUTORIAL", "touchpad tutorial");
            TOUCHPAD_TUTORIAL = tutorialContext2;
            TutorialContext[] tutorialContextArr = {tutorialContext, tutorialContext2};
            $VALUES = tutorialContextArr;
            EnumEntriesKt.enumEntries(tutorialContextArr);
        }

        public TutorialContext(int i, String str, String str2) {
            this.string = str2;
        }

        public static TutorialContext valueOf(String str) {
            return (TutorialContext) Enum.valueOf(TutorialContext.class, str);
        }

        public static TutorialContext[] values() {
            return (TutorialContext[]) $VALUES.clone();
        }

        public final String getString() {
            return this.string;
        }
    }
}
