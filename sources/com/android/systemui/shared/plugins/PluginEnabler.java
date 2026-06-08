package com.android.systemui.shared.plugins;

import android.content.ComponentName;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.AbstractList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface PluginEnabler {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DisableReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DisableReason[] $VALUES;
        public static final Companion Companion;
        public static final DisableReason DISABLED_FROM_EXPLICIT_CRASH;
        public static final DisableReason DISABLED_FROM_SYSTEM_CRASH;
        public static final DisableReason DISABLED_INVALID_VERSION;
        public static final DisableReason DISABLED_MANUALLY;
        public static final DisableReason DISABLED_UNKNOWN;
        public static final DisableReason ENABLED;
        public static final Lazy valueMap$delegate;
        private final boolean autoEnable;
        private final int value;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Companion {
        }

        public static Map $r8$lambda$7hkUDphBYzQOI0wvhpHXHW3Ijvk() {
            List list = $ENTRIES;
            int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            if (iMapCapacity < 16) {
                iMapCapacity = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
            for (Object obj : (AbstractList) list) {
                linkedHashMap.put(Integer.valueOf(((DisableReason) obj).value), obj);
            }
            return linkedHashMap;
        }

        static {
            DisableReason disableReason = new DisableReason(0, 0, "ENABLED", true);
            ENABLED = disableReason;
            DisableReason disableReason2 = new DisableReason(1, 1, "DISABLED_MANUALLY", false);
            DISABLED_MANUALLY = disableReason2;
            DisableReason disableReason3 = new DisableReason(2, 2, "DISABLED_INVALID_VERSION", true);
            DISABLED_INVALID_VERSION = disableReason3;
            DisableReason disableReason4 = new DisableReason(3, 3, "DISABLED_FROM_EXPLICIT_CRASH", true);
            DISABLED_FROM_EXPLICIT_CRASH = disableReason4;
            DisableReason disableReason5 = new DisableReason(4, 4, "DISABLED_FROM_SYSTEM_CRASH", true);
            DISABLED_FROM_SYSTEM_CRASH = disableReason5;
            DisableReason disableReason6 = new DisableReason(5, 100, "DISABLED_UNKNOWN", false);
            DISABLED_UNKNOWN = disableReason6;
            DisableReason[] disableReasonArr = {disableReason, disableReason2, disableReason3, disableReason4, disableReason5, disableReason6};
            $VALUES = disableReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(disableReasonArr);
            Companion = new Companion();
            valueMap$delegate = LazyKt__LazyJVMKt.lazy(new PluginEnabler$DisableReason$$ExternalSyntheticLambda0());
        }

        public DisableReason(int i, int i2, String str, boolean z) {
            this.value = i2;
            this.autoEnable = z;
        }

        public static DisableReason valueOf(String str) {
            return (DisableReason) Enum.valueOf(DisableReason.class, str);
        }

        public static DisableReason[] values() {
            return (DisableReason[]) $VALUES.clone();
        }

        public final boolean getAutoEnable() {
            return this.autoEnable;
        }

        public final int getValue() {
            return this.value;
        }
    }

    DisableReason getDisableReason(ComponentName componentName);

    boolean isEnabled(ComponentName componentName);

    void setDisabled(ComponentName componentName, DisableReason disableReason);

    void setEnabled(ComponentName componentName);
}
