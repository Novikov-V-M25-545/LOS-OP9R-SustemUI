package com.android.systemui.statusbar.notification.interruption;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import com.android.systemui.util.settings.SystemSettingsImpl;
import com.android.systemui.util.time.SystemClock;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AvalancheSuppressor extends VisualInterruptionFilter {
    public AvalancheProvider avalancheProvider;
    public Context context;
    public DeviceProvisioningInteractor deviceProvisioningInteractor;
    public boolean hasShownOnceForDebug;
    public boolean isCooldownFlowInSync;
    public NotificationManager notificationManager;
    public PackageManager packageManager;
    public SharedPreferences prefs;
    public NotificationSettingsInteractor settingsInteractor;
    public SystemClock systemClock;
    public SystemSettingsImpl systemSettings;
    public UiEventLogger uiEventLogger;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AvalancheEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ AvalancheEvent[] $VALUES;
        public static final AvalancheEvent AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CALL_STYLE;
        public static final AvalancheEvent AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CATEGORY_ALARM;
        public static final AvalancheEvent AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CATEGORY_CAR_EMERGENCY;
        public static final AvalancheEvent AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CATEGORY_CAR_WARNING;
        public static final AvalancheEvent AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CATEGORY_EVENT;
        public static final AvalancheEvent AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CATEGORY_REMINDER;
        public static final AvalancheEvent AVALANCHE_SUPPRESSOR_HUN_ALLOWED_COLORIZED;
        public static final AvalancheEvent AVALANCHE_SUPPRESSOR_HUN_ALLOWED_EMERGENCY;
        public static final AvalancheEvent AVALANCHE_SUPPRESSOR_HUN_ALLOWED_FSI_WITH_PERMISSION;
        public static final AvalancheEvent AVALANCHE_SUPPRESSOR_HUN_ALLOWED_NEW_CONVERSATION;
        public static final AvalancheEvent AVALANCHE_SUPPRESSOR_HUN_ALLOWED_PRIORITY_CONVERSATION;
        public static final AvalancheEvent AVALANCHE_SUPPRESSOR_HUN_SUPPRESSED;
        public static final AvalancheEvent AVALANCHE_SUPPRESSOR_RECEIVED_TRIGGERING_EVENT;
        private final int id;

        static {
            AvalancheEvent avalancheEvent = new AvalancheEvent("AVALANCHE_SUPPRESSOR_RECEIVED_TRIGGERING_EVENT", 0, 1824);
            AVALANCHE_SUPPRESSOR_RECEIVED_TRIGGERING_EVENT = avalancheEvent;
            AvalancheEvent avalancheEvent2 = new AvalancheEvent("AVALANCHE_SUPPRESSOR_HUN_SUPPRESSED", 1, 1825);
            AVALANCHE_SUPPRESSOR_HUN_SUPPRESSED = avalancheEvent2;
            AvalancheEvent avalancheEvent3 = new AvalancheEvent("AVALANCHE_SUPPRESSOR_HUN_ALLOWED_NEW_CONVERSATION", 2, 1826);
            AVALANCHE_SUPPRESSOR_HUN_ALLOWED_NEW_CONVERSATION = avalancheEvent3;
            AvalancheEvent avalancheEvent4 = new AvalancheEvent("AVALANCHE_SUPPRESSOR_HUN_ALLOWED_PRIORITY_CONVERSATION", 3, 1827);
            AVALANCHE_SUPPRESSOR_HUN_ALLOWED_PRIORITY_CONVERSATION = avalancheEvent4;
            AvalancheEvent avalancheEvent5 = new AvalancheEvent("AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CALL_STYLE", 4, 1828);
            AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CALL_STYLE = avalancheEvent5;
            AvalancheEvent avalancheEvent6 = new AvalancheEvent("AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CATEGORY_REMINDER", 5, 1829);
            AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CATEGORY_REMINDER = avalancheEvent6;
            AvalancheEvent avalancheEvent7 = new AvalancheEvent("AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CATEGORY_EVENT", 6, 1830);
            AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CATEGORY_EVENT = avalancheEvent7;
            AvalancheEvent avalancheEvent8 = new AvalancheEvent("AVALANCHE_SUPPRESSOR_HUN_ALLOWED_FSI_WITH_PERMISSION", 7, 1831);
            AVALANCHE_SUPPRESSOR_HUN_ALLOWED_FSI_WITH_PERMISSION = avalancheEvent8;
            AvalancheEvent avalancheEvent9 = new AvalancheEvent("AVALANCHE_SUPPRESSOR_HUN_ALLOWED_COLORIZED", 8, 1832);
            AVALANCHE_SUPPRESSOR_HUN_ALLOWED_COLORIZED = avalancheEvent9;
            AvalancheEvent avalancheEvent10 = new AvalancheEvent("AVALANCHE_SUPPRESSOR_HUN_ALLOWED_EMERGENCY", 9, 1833);
            AVALANCHE_SUPPRESSOR_HUN_ALLOWED_EMERGENCY = avalancheEvent10;
            AvalancheEvent avalancheEvent11 = new AvalancheEvent("AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CATEGORY_ALARM", 10, 1867);
            AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CATEGORY_ALARM = avalancheEvent11;
            AvalancheEvent avalancheEvent12 = new AvalancheEvent("AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CATEGORY_CAR_EMERGENCY", 11, 1868);
            AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CATEGORY_CAR_EMERGENCY = avalancheEvent12;
            AvalancheEvent avalancheEvent13 = new AvalancheEvent("AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CATEGORY_CAR_WARNING", 12, 1869);
            AVALANCHE_SUPPRESSOR_HUN_ALLOWED_CATEGORY_CAR_WARNING = avalancheEvent13;
            AvalancheEvent[] avalancheEventArr = {avalancheEvent, avalancheEvent2, avalancheEvent3, avalancheEvent4, avalancheEvent5, avalancheEvent6, avalancheEvent7, avalancheEvent8, avalancheEvent9, avalancheEvent10, avalancheEvent11, avalancheEvent12, avalancheEvent13};
            $VALUES = avalancheEventArr;
            EnumEntriesKt.enumEntries(avalancheEventArr);
        }

        public AvalancheEvent(String str, int i, int i2) {
            this.id = i2;
        }

        public static AvalancheEvent valueOf(String str) {
            return (AvalancheEvent) Enum.valueOf(AvalancheEvent.class, str);
        }

        public static AvalancheEvent[] values() {
            return (AvalancheEvent[]) $VALUES.clone();
        }

        public final int getId() {
            return this.id;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class State {
        public static final /* synthetic */ State[] $VALUES;
        public static final State ALLOW_CALLSTYLE;
        public static final State ALLOW_CATEGORY_ALARM;
        public static final State ALLOW_CATEGORY_CAR_EMERGENCY;
        public static final State ALLOW_CATEGORY_CAR_WARNING;
        public static final State ALLOW_CATEGORY_EVENT;
        public static final State ALLOW_CATEGORY_REMINDER;
        public static final State ALLOW_COLORIZED;
        public static final State ALLOW_CONVERSATION_AFTER_AVALANCHE;
        public static final State ALLOW_EMERGENCY;
        public static final State ALLOW_FSI_WITH_PERMISSION_ON;
        public static final State ALLOW_HIGH_PRIORITY_CONVERSATION_ANY_TIME;
        public static final State SUPPRESS;

        static {
            State state = new State("ALLOW_CONVERSATION_AFTER_AVALANCHE", 0);
            ALLOW_CONVERSATION_AFTER_AVALANCHE = state;
            State state2 = new State("ALLOW_HIGH_PRIORITY_CONVERSATION_ANY_TIME", 1);
            ALLOW_HIGH_PRIORITY_CONVERSATION_ANY_TIME = state2;
            State state3 = new State("ALLOW_CALLSTYLE", 2);
            ALLOW_CALLSTYLE = state3;
            State state4 = new State("ALLOW_CATEGORY_REMINDER", 3);
            ALLOW_CATEGORY_REMINDER = state4;
            State state5 = new State("ALLOW_CATEGORY_EVENT", 4);
            ALLOW_CATEGORY_EVENT = state5;
            State state6 = new State("ALLOW_CATEGORY_ALARM", 5);
            ALLOW_CATEGORY_ALARM = state6;
            State state7 = new State("ALLOW_CATEGORY_CAR_EMERGENCY", 6);
            ALLOW_CATEGORY_CAR_EMERGENCY = state7;
            State state8 = new State("ALLOW_CATEGORY_CAR_WARNING", 7);
            ALLOW_CATEGORY_CAR_WARNING = state8;
            State state9 = new State("ALLOW_FSI_WITH_PERMISSION_ON", 8);
            ALLOW_FSI_WITH_PERMISSION_ON = state9;
            State state10 = new State("ALLOW_COLORIZED", 9);
            ALLOW_COLORIZED = state10;
            State state11 = new State("ALLOW_EMERGENCY", 10);
            ALLOW_EMERGENCY = state11;
            State state12 = new State("SUPPRESS", 11);
            SUPPRESS = state12;
            State[] stateArr = {state, state2, state3, state4, state5, state6, state7, state8, state9, state10, state11, state12};
            $VALUES = stateArr;
            EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d0  */
    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean shouldSuppress(com.android.systemui.statusbar.notification.collection.NotificationEntry r10) {
        /*
            Method dump skipped, instruction units count: 631
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.interruption.AvalancheSuppressor.shouldSuppress(com.android.systemui.statusbar.notification.collection.NotificationEntry):boolean");
    }
}
