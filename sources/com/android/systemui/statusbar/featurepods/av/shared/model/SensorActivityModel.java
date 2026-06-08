package com.android.systemui.statusbar.featurepods.av.shared.model;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SensorActivityModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Active extends SensorActivityModel {
        public final Sensors sensors;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Sensors {
            public static final /* synthetic */ Sensors[] $VALUES;
            public static final Sensors CAMERA;
            public static final Sensors CAMERA_AND_MICROPHONE;
            public static final Sensors MICROPHONE;

            static {
                Sensors sensors = new Sensors("CAMERA", 0);
                CAMERA = sensors;
                Sensors sensors2 = new Sensors("MICROPHONE", 1);
                MICROPHONE = sensors2;
                Sensors sensors3 = new Sensors("CAMERA_AND_MICROPHONE", 2);
                CAMERA_AND_MICROPHONE = sensors3;
                Sensors[] sensorsArr = {sensors, sensors2, sensors3};
                $VALUES = sensorsArr;
                EnumEntriesKt.enumEntries(sensorsArr);
            }

            public static Sensors valueOf(String str) {
                return (Sensors) Enum.valueOf(Sensors.class, str);
            }

            public static Sensors[] values() {
                return (Sensors[]) $VALUES.clone();
            }
        }

        public Active(Sensors sensors) {
            this.sensors = sensors;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Active) && this.sensors == ((Active) obj).sensors;
        }

        public final int hashCode() {
            return this.sensors.hashCode();
        }

        public final String toString() {
            return "Active(sensors=" + this.sensors + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Inactive extends SensorActivityModel {
        public static final Inactive INSTANCE = new Inactive();
    }
}
