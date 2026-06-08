package com.android.systemui.controls.ui;

import com.android.wm.shell.R;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.collections.MapsKt__MapWithDefaultKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class RenderInfoKt {
    public static final Map deviceColorMap;
    public static final Map deviceIconMap;

    static {
        final int i = 0;
        deviceColorMap = MapsKt__MapWithDefaultKt.withDefault(MapsKt.mapOf(new Pair(49001, new Pair(Integer.valueOf(R.color.control_default_foreground), Integer.valueOf(R.color.control_default_background))), new Pair(49002, new Pair(Integer.valueOf(R.color.thermo_heat_foreground), Integer.valueOf(R.color.control_enabled_thermo_heat_background))), new Pair(49003, new Pair(Integer.valueOf(R.color.thermo_cool_foreground), Integer.valueOf(R.color.control_enabled_thermo_cool_background))), new Pair(13, new Pair(Integer.valueOf(R.color.light_foreground), Integer.valueOf(R.color.control_enabled_light_background))), new Pair(50, new Pair(Integer.valueOf(R.color.camera_foreground), Integer.valueOf(R.color.control_enabled_default_background)))), new Function1() { // from class: com.android.systemui.controls.ui.RenderInfoKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Integer num = (Integer) obj;
                switch (i) {
                    case 0:
                        num.intValue();
                        return new Pair(Integer.valueOf(R.color.control_foreground), Integer.valueOf(R.color.control_enabled_default_background));
                    default:
                        num.getClass();
                        Map map = RenderInfoKt.deviceColorMap;
                        return Integer.valueOf(R.drawable.ic_device_unknown);
                }
            }
        });
        Integer numValueOf = Integer.valueOf(R.drawable.ic_device_thermostat_off);
        Pair pair = new Pair(49001, numValueOf);
        Integer numValueOf2 = Integer.valueOf(R.drawable.ic_device_thermostat);
        Pair pair2 = new Pair(49002, numValueOf2);
        Pair pair3 = new Pair(49003, numValueOf2);
        Pair pair4 = new Pair(49004, numValueOf2);
        Pair pair5 = new Pair(49005, numValueOf);
        Pair pair6 = new Pair(49, numValueOf2);
        Pair pair7 = new Pair(13, Integer.valueOf(R.drawable.ic_device_light));
        Pair pair8 = new Pair(50, Integer.valueOf(R.drawable.ic_device_camera));
        Pair pair9 = new Pair(45, Integer.valueOf(R.drawable.ic_device_lock));
        Pair pair10 = new Pair(21, Integer.valueOf(R.drawable.ic_device_switch));
        Pair pair11 = new Pair(15, Integer.valueOf(R.drawable.ic_device_outlet));
        Pair pair12 = new Pair(32, Integer.valueOf(R.drawable.ic_device_vacuum));
        Pair pair13 = new Pair(26, Integer.valueOf(R.drawable.ic_device_mop));
        Integer numValueOf3 = Integer.valueOf(R.drawable.ic_device_air_freshener);
        Pair pair14 = new Pair(3, numValueOf3);
        Pair pair15 = new Pair(4, Integer.valueOf(R.drawable.ic_device_air_purifier));
        Pair pair16 = new Pair(8, Integer.valueOf(R.drawable.ic_device_fan));
        Pair pair17 = new Pair(10, Integer.valueOf(R.drawable.ic_device_hood));
        Integer numValueOf4 = Integer.valueOf(R.drawable.ic_device_kettle);
        Pair pair18 = new Pair(12, numValueOf4);
        Pair pair19 = new Pair(14, Integer.valueOf(R.drawable.ic_device_microwave));
        Pair pair20 = new Pair(17, Integer.valueOf(R.drawable.ic_device_remote_control));
        Pair pair21 = new Pair(18, Integer.valueOf(R.drawable.ic_device_set_top));
        Pair pair22 = new Pair(20, Integer.valueOf(R.drawable.ic_device_styler));
        Pair pair23 = new Pair(22, Integer.valueOf(R.drawable.ic_device_tv));
        Pair pair24 = new Pair(23, Integer.valueOf(R.drawable.ic_device_water_heater));
        Pair pair25 = new Pair(24, Integer.valueOf(R.drawable.ic_device_dishwasher));
        Pair pair26 = new Pair(28, Integer.valueOf(R.drawable.ic_device_multicooker));
        Pair pair27 = new Pair(30, Integer.valueOf(R.drawable.ic_device_sprinkler));
        Integer numValueOf5 = Integer.valueOf(R.drawable.ic_device_washer);
        Pair pair28 = new Pair(31, numValueOf5);
        Integer numValueOf6 = Integer.valueOf(R.drawable.ic_device_blinds);
        Pair pair29 = new Pair(34, numValueOf6);
        Integer numValueOf7 = Integer.valueOf(R.drawable.ic_device_drawer);
        Pair pair30 = new Pair(38, numValueOf7);
        Pair pair31 = new Pair(39, Integer.valueOf(R.drawable.ic_device_garage));
        Pair pair32 = new Pair(40, Integer.valueOf(R.drawable.ic_device_gate));
        Integer numValueOf8 = Integer.valueOf(R.drawable.ic_device_pergola);
        Pair pair33 = new Pair(41, numValueOf8);
        Integer numValueOf9 = Integer.valueOf(R.drawable.ic_device_window);
        Map mapMapOf = MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, pair21, pair22, pair23, pair24, pair25, pair26, pair27, pair28, pair29, pair30, pair31, pair32, pair33, new Pair(43, numValueOf9), new Pair(44, Integer.valueOf(R.drawable.ic_device_valve)), new Pair(46, Integer.valueOf(R.drawable.ic_device_security_system)), new Pair(48, Integer.valueOf(R.drawable.ic_device_refrigerator)), new Pair(51, Integer.valueOf(R.drawable.ic_device_doorbell)), new Pair(52, -1), new Pair(1, numValueOf2), new Pair(2, numValueOf2), new Pair(5, numValueOf4), new Pair(6, numValueOf3), new Pair(16, numValueOf2), new Pair(19, Integer.valueOf(R.drawable.ic_device_cooking)), new Pair(7, Integer.valueOf(R.drawable.ic_device_display)), new Pair(25, numValueOf5), new Pair(27, Integer.valueOf(R.drawable.ic_device_outdoor_garden)), new Pair(29, Integer.valueOf(R.drawable.ic_device_water)), new Pair(33, numValueOf8), new Pair(35, numValueOf7), new Pair(36, numValueOf6), new Pair(37, Integer.valueOf(R.drawable.ic_device_door)), new Pair(42, numValueOf9), new Pair(47, numValueOf2), new Pair(-1000, Integer.valueOf(R.drawable.ic_error_outline)));
        final int i2 = 1;
        deviceIconMap = MapsKt__MapWithDefaultKt.withDefault(mapMapOf, new Function1() { // from class: com.android.systemui.controls.ui.RenderInfoKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Integer num = (Integer) obj;
                switch (i2) {
                    case 0:
                        num.intValue();
                        return new Pair(Integer.valueOf(R.color.control_foreground), Integer.valueOf(R.color.control_enabled_default_background));
                    default:
                        num.getClass();
                        Map map = RenderInfoKt.deviceColorMap;
                        return Integer.valueOf(R.drawable.ic_device_unknown);
                }
            }
        });
    }
}
