package com.android.systemui.bluetooth.qsdialog;

import android.view.View;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceItemClick {
    public final View clickedView;
    public final DeviceItem deviceItem;
    public final Target target;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Target {
        public static final /* synthetic */ Target[] $VALUES;
        public static final Target ACTION_ICON;
        public static final Target ENTIRE_ROW;

        static {
            Target target = new Target("ENTIRE_ROW", 0);
            ENTIRE_ROW = target;
            Target target2 = new Target("ACTION_ICON", 1);
            ACTION_ICON = target2;
            Target[] targetArr = {target, target2};
            $VALUES = targetArr;
            EnumEntriesKt.enumEntries(targetArr);
        }

        public static Target valueOf(String str) {
            return (Target) Enum.valueOf(Target.class, str);
        }

        public static Target[] values() {
            return (Target[]) $VALUES.clone();
        }
    }

    public DeviceItemClick(DeviceItem deviceItem, View view, Target target) {
        this.deviceItem = deviceItem;
        this.clickedView = view;
        this.target = target;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceItemClick)) {
            return false;
        }
        DeviceItemClick deviceItemClick = (DeviceItemClick) obj;
        return Intrinsics.areEqual(this.deviceItem, deviceItemClick.deviceItem) && Intrinsics.areEqual(this.clickedView, deviceItemClick.clickedView) && this.target == deviceItemClick.target;
    }

    public final int hashCode() {
        return this.target.hashCode() + ((this.clickedView.hashCode() + (this.deviceItem.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DeviceItemClick(deviceItem=" + this.deviceItem + ", clickedView=" + this.clickedView + ", target=" + this.target + ")";
    }
}
