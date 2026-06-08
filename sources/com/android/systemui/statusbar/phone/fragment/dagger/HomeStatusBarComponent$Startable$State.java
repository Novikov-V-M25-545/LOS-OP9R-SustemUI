package com.android.systemui.statusbar.phone.fragment.dagger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HomeStatusBarComponent$Startable$State {
    public static final /* synthetic */ HomeStatusBarComponent$Startable$State[] $VALUES;
    public static final HomeStatusBarComponent$Startable$State NONE;
    public static final HomeStatusBarComponent$Startable$State STARTED;
    public static final HomeStatusBarComponent$Startable$State STARTING;
    public static final HomeStatusBarComponent$Startable$State STOPPED;
    public static final HomeStatusBarComponent$Startable$State STOPPING;

    static {
        HomeStatusBarComponent$Startable$State homeStatusBarComponent$Startable$State = new HomeStatusBarComponent$Startable$State("NONE", 0);
        NONE = homeStatusBarComponent$Startable$State;
        HomeStatusBarComponent$Startable$State homeStatusBarComponent$Startable$State2 = new HomeStatusBarComponent$Startable$State("STARTING", 1);
        STARTING = homeStatusBarComponent$Startable$State2;
        HomeStatusBarComponent$Startable$State homeStatusBarComponent$Startable$State3 = new HomeStatusBarComponent$Startable$State("STARTED", 2);
        STARTED = homeStatusBarComponent$Startable$State3;
        HomeStatusBarComponent$Startable$State homeStatusBarComponent$Startable$State4 = new HomeStatusBarComponent$Startable$State("STOPPING", 3);
        STOPPING = homeStatusBarComponent$Startable$State4;
        HomeStatusBarComponent$Startable$State homeStatusBarComponent$Startable$State5 = new HomeStatusBarComponent$Startable$State("STOPPED", 4);
        STOPPED = homeStatusBarComponent$Startable$State5;
        $VALUES = new HomeStatusBarComponent$Startable$State[]{homeStatusBarComponent$Startable$State, homeStatusBarComponent$Startable$State2, homeStatusBarComponent$Startable$State3, homeStatusBarComponent$Startable$State4, homeStatusBarComponent$Startable$State5};
    }

    public static HomeStatusBarComponent$Startable$State valueOf(String str) {
        return (HomeStatusBarComponent$Startable$State) Enum.valueOf(HomeStatusBarComponent$Startable$State.class, str);
    }

    public static HomeStatusBarComponent$Startable$State[] values() {
        return (HomeStatusBarComponent$Startable$State[]) $VALUES.clone();
    }
}
