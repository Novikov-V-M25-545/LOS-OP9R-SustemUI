package com.android.settingslib.safetycenter;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.Preference;
import com.android.settingslib.R$styleable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractList;
import kotlin.collections.AbstractList.IteratorImpl;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SafetySourcePreference extends Preference {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Profile {
        public static final /* synthetic */ Profile[] $VALUES;
        public static final Companion Companion;
        public static final Map intValueToProfileMap;
        private final int intValue;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Companion {
        }

        static {
            Profile[] profileArr = {new Profile("PERSONAL", 0, 0), new Profile("WORK", 1, 1), new Profile("PRIVATE", 2, 2)};
            $VALUES = profileArr;
            List listEnumEntries = EnumEntriesKt.enumEntries(profileArr);
            Companion = new Companion();
            int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEnumEntries, 10));
            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity < 16 ? 16 : iMapCapacity);
            AbstractList.IteratorImpl iteratorImpl = ((AbstractList) listEnumEntries).new IteratorImpl();
            while (iteratorImpl.hasNext()) {
                Object next = iteratorImpl.next();
                linkedHashMap.put(Integer.valueOf(((Profile) next).intValue), next);
            }
            intValueToProfileMap = linkedHashMap;
        }

        public Profile(String str, int i, int i2) {
            this.intValue = i2;
        }

        public static Profile valueOf(String str) {
            return (Profile) Enum.valueOf(Profile.class, str);
        }

        public static Profile[] values() {
            return (Profile[]) $VALUES.clone();
        }
    }

    public SafetySourcePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        Profile.Companion companion = Profile.Companion;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SafetySourcePreference, 0, 0);
            typedArrayObtainStyledAttributes.getString(1);
            int i = typedArrayObtainStyledAttributes.getInt(0, 0);
            Profile.Companion.getClass();
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
