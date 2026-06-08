package com.android.systemui.keyguard.shared.model;

import android.util.Log;
import com.android.app.viewcapture.data.ViewNode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KeyguardState[] $VALUES;
    public static final KeyguardState ALTERNATE_BOUNCER;
    public static final KeyguardState AOD;
    public static final Companion Companion;
    public static final KeyguardState DOZING;
    public static final KeyguardState DREAMING;
    public static final KeyguardState GLANCEABLE_HUB;
    public static final KeyguardState GONE;
    public static final KeyguardState LOCKSCREEN;
    public static final KeyguardState OCCLUDED;
    public static final KeyguardState OFF;
    public static final KeyguardState PRIMARY_BOUNCER;
    public static final KeyguardState UNDEFINED;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static boolean deviceIsAsleepInState(KeyguardState keyguardState) {
            return !deviceIsAwakeInState(keyguardState);
        }

        public static boolean deviceIsAwakeInState(KeyguardState keyguardState) {
            keyguardState.checkValidState();
            switch (keyguardState.ordinal()) {
                case 0:
                case 1:
                case 2:
                case 3:
                    return false;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    return true;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    static {
        KeyguardState keyguardState = new KeyguardState("OFF", 0);
        OFF = keyguardState;
        KeyguardState keyguardState2 = new KeyguardState("DOZING", 1);
        DOZING = keyguardState2;
        KeyguardState keyguardState3 = new KeyguardState("DREAMING", 2);
        DREAMING = keyguardState3;
        KeyguardState keyguardState4 = new KeyguardState("AOD", 3);
        AOD = keyguardState4;
        KeyguardState keyguardState5 = new KeyguardState("ALTERNATE_BOUNCER", 4);
        ALTERNATE_BOUNCER = keyguardState5;
        KeyguardState keyguardState6 = new KeyguardState("PRIMARY_BOUNCER", 5);
        PRIMARY_BOUNCER = keyguardState6;
        KeyguardState keyguardState7 = new KeyguardState("LOCKSCREEN", 6);
        LOCKSCREEN = keyguardState7;
        KeyguardState keyguardState8 = new KeyguardState("GLANCEABLE_HUB", 7);
        GLANCEABLE_HUB = keyguardState8;
        KeyguardState keyguardState9 = new KeyguardState("GONE", 8);
        GONE = keyguardState9;
        KeyguardState keyguardState10 = new KeyguardState("UNDEFINED", 9);
        UNDEFINED = keyguardState10;
        KeyguardState keyguardState11 = new KeyguardState("OCCLUDED", 10);
        OCCLUDED = keyguardState11;
        KeyguardState[] keyguardStateArr = {keyguardState, keyguardState2, keyguardState3, keyguardState4, keyguardState5, keyguardState6, keyguardState7, keyguardState8, keyguardState9, keyguardState10, keyguardState11};
        $VALUES = keyguardStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(keyguardStateArr);
        Companion = new Companion();
    }

    public static KeyguardState valueOf(String str) {
        return (KeyguardState) Enum.valueOf(KeyguardState.class, str);
    }

    public static KeyguardState[] values() {
        return (KeyguardState[]) $VALUES.clone();
    }

    public final void checkValidState() {
        if (this != UNDEFINED) {
            return;
        }
        Log.e("KeyguardState", this + " is not a valid state when scene container is disabled");
    }
}
