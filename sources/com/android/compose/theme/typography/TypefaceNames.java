package com.android.compose.theme.typography;

import android.content.Context;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TypefaceNames {
    public String brand;
    public String plain;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static TypefaceNames get(Context context) {
            String typefaceName = getTypefaceName(context, Config.Brand);
            String typefaceName2 = getTypefaceName(context, Config.Plain);
            TypefaceNames typefaceNames = new TypefaceNames();
            typefaceNames.brand = typefaceName;
            typefaceNames.plain = typefaceName2;
            VarHandle.storeStoreFence();
            return typefaceNames;
        }

        public static String getTypefaceName(Context context, Config config) {
            String string = context.getString(context.getResources().getIdentifier(config.getConfigName(), "string", "android"));
            string.getClass();
            if (string.length() <= 0) {
                string = null;
            }
            return string == null ? config.getDefault() : string;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class Config {
        public static final /* synthetic */ Config[] $VALUES;
        public static final Config Brand;
        public static final Config Plain;
        private final String configName;

        /* JADX INFO: renamed from: default, reason: not valid java name */
        private final String f11default = "sans-serif";

        static {
            Config config = new Config(0, "Brand", "config_headlineFontFamily");
            Brand = config;
            Config config2 = new Config(1, "Plain", "config_bodyFontFamily");
            Plain = config2;
            Config[] configArr = {config, config2};
            $VALUES = configArr;
            EnumEntriesKt.enumEntries(configArr);
        }

        public Config(int i, String str, String str2) {
            this.configName = str2;
        }

        public static Config valueOf(String str) {
            return (Config) Enum.valueOf(Config.class, str);
        }

        public static Config[] values() {
            return (Config[]) $VALUES.clone();
        }

        public final String getConfigName() {
            return this.configName;
        }

        public final String getDefault() {
            return this.f11default;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TypefaceNames)) {
            return false;
        }
        TypefaceNames typefaceNames = (TypefaceNames) obj;
        return Intrinsics.areEqual(this.brand, typefaceNames.brand) && Intrinsics.areEqual(this.plain, typefaceNames.plain);
    }

    public final int hashCode() {
        return this.plain.hashCode() + (this.brand.hashCode() * 31);
    }

    public final String toString() {
        return MotionLayout$$ExternalSyntheticOutline0.m("TypefaceNames(brand=", this.brand, ", plain=", this.plain, ")");
    }
}
