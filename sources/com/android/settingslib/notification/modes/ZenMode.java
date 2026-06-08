package com.android.settingslib.notification.modes;

import android.app.AutomaticZenRule;
import android.content.ComponentName;
import android.os.Parcel;
import android.os.Parcelable;
import android.service.notification.ZenModeConfig;
import android.service.notification.ZenPolicy;
import android.util.Log;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ObjectArrays;
import java.time.Instant;
import java.util.Comparator;
import java.util.Objects;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ZenMode implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final AnonymousClass1 PRIORITIZED_TYPE_COMPARATOR = null;
    public static final Comparator PRIORITIZING_COMPARATOR;
    public final String mId;
    public final Kind mKind;
    public final Instant mLastManualActivation;
    public final AutomaticZenRule mRule;
    public final Status mStatus;

    /* JADX INFO: renamed from: com.android.settingslib.notification.modes.ZenMode$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Comparator {
        public static final ImmutableList PRIORITIZED_TYPES;

        static {
            ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
            Object[] objArr = {3, 4};
            ObjectArrays.checkElementsNotNull(objArr);
            PRIORITIZED_TYPES = ImmutableList.asImmutableList(2, objArr);
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Integer num = (Integer) obj;
            Integer num2 = (Integer) obj2;
            ImmutableList immutableList = PRIORITIZED_TYPES;
            if (immutableList.contains(num) && immutableList.contains(num2)) {
                return immutableList.indexOf(num) - immutableList.indexOf(num2);
            }
            if (immutableList.contains(num)) {
                return -1;
            }
            return immutableList.contains(num2) ? 1 : 0;
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.notification.modes.ZenMode$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            String string = parcel.readString();
            AutomaticZenRule automaticZenRule = (AutomaticZenRule) parcel.readParcelable(AutomaticZenRule.class.getClassLoader(), AutomaticZenRule.class);
            automaticZenRule.getClass();
            return new ZenMode(string, automaticZenRule, Kind.valueOf(parcel.readString()), Status.valueOf(parcel.readString()), parcel.readBoolean() ? Instant.ofEpochMilli(parcel.readLong()) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new ZenMode[i];
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Kind {
        public static final /* synthetic */ Kind[] $VALUES;
        public static final Kind IMPLICIT;
        public static final Kind MANUAL_DND;
        public static final Kind NORMAL;

        static {
            Kind kind = new Kind("NORMAL", 0);
            NORMAL = kind;
            Kind kind2 = new Kind("MANUAL_DND", 1);
            MANUAL_DND = kind2;
            Kind kind3 = new Kind("IMPLICIT", 2);
            IMPLICIT = kind3;
            $VALUES = new Kind[]{kind, kind2, kind3};
        }

        public static Kind valueOf(String str) {
            return (Kind) Enum.valueOf(Kind.class, str);
        }

        public static Kind[] values() {
            return (Kind[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Owner extends Record {
        public final ComponentName conditionProvider;
        public final ComponentName configurationActivity;
        public final String packageName;

        public Owner(String str, ComponentName componentName, ComponentName componentName2) {
            this.packageName = str;
            this.configurationActivity = componentName;
            this.conditionProvider = componentName2;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof Owner)) {
                return false;
            }
            Owner owner = (Owner) obj;
            return Objects.equals(this.packageName, owner.packageName) && Objects.equals(this.configurationActivity, owner.configurationActivity) && Objects.equals(this.conditionProvider, owner.conditionProvider);
        }

        @Override // java.lang.Record
        public final int hashCode() {
            String str = this.packageName;
            ComponentName componentName = this.configurationActivity;
            ComponentName componentName2 = this.conditionProvider;
            return Objects.hashCode(componentName2) + ((Objects.hashCode(componentName) + (Objects.hashCode(str) * 31)) * 31);
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {this.packageName, this.configurationActivity, this.conditionProvider};
            String[] strArrSplit = "packageName;configurationActivity;conditionProvider".length() == 0 ? new String[0] : "packageName;configurationActivity;conditionProvider".split(";");
            StringBuilder sb = new StringBuilder();
            sb.append(Owner.class.getSimpleName());
            sb.append("[");
            for (int i = 0; i < strArrSplit.length; i++) {
                sb.append(strArrSplit[i]);
                sb.append("=");
                sb.append(objArr[i]);
                if (i != strArrSplit.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Status {
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status DISABLED_BY_OTHER;
        public static final Status DISABLED_BY_USER;
        public static final Status ENABLED;
        public static final Status ENABLED_AND_ACTIVE;

        static {
            Status status = new Status("ENABLED", 0);
            ENABLED = status;
            Status status2 = new Status("ENABLED_AND_ACTIVE", 1);
            ENABLED_AND_ACTIVE = status2;
            Status status3 = new Status("DISABLED_BY_USER", 2);
            DISABLED_BY_USER = status3;
            Status status4 = new Status("DISABLED_BY_OTHER", 3);
            DISABLED_BY_OTHER = status4;
            $VALUES = new Status[]{status, status2, status3, status4};
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }
    }

    static {
        final int i = 0;
        final int i2 = 1;
        Comparator comparatorThenComparing = Comparator.comparing(new Function() { // from class: com.android.settingslib.notification.modes.ZenMode$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                ZenMode zenMode = (ZenMode) obj;
                switch (i) {
                    case 0:
                        return Boolean.valueOf(zenMode.isManualDnd());
                    case 1:
                        return Integer.valueOf(zenMode.mRule.getType());
                    default:
                        return zenMode.getName();
                }
            }
        }).reversed().thenComparing(new Function() { // from class: com.android.settingslib.notification.modes.ZenMode$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                ZenMode zenMode = (ZenMode) obj;
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(zenMode.isManualDnd());
                    case 1:
                        return Integer.valueOf(zenMode.mRule.getType());
                    default:
                        return zenMode.getName();
                }
            }
        }, new AnonymousClass1());
        final int i3 = 2;
        PRIORITIZING_COMPARATOR = comparatorThenComparing.thenComparing(new Function() { // from class: com.android.settingslib.notification.modes.ZenMode$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                ZenMode zenMode = (ZenMode) obj;
                switch (i3) {
                    case 0:
                        return Boolean.valueOf(zenMode.isManualDnd());
                    case 1:
                        return Integer.valueOf(zenMode.mRule.getType());
                    default:
                        return zenMode.getName();
                }
            }
        });
        CREATOR = new AnonymousClass2();
    }

    public ZenMode(String str, AutomaticZenRule automaticZenRule, Kind kind, Status status, Instant instant) {
        this.mId = str;
        this.mRule = automaticZenRule;
        this.mKind = kind;
        this.mStatus = status;
        this.mLastManualActivation = instant;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ZenMode)) {
            return false;
        }
        ZenMode zenMode = (ZenMode) obj;
        return this.mId.equals(zenMode.mId) && this.mRule.equals(zenMode.mRule) && this.mKind.equals(zenMode.mKind) && this.mStatus.equals(zenMode.mStatus) && Objects.equals(this.mLastManualActivation, zenMode.mLastManualActivation);
    }

    public final String getName() {
        String name = this.mRule.getName();
        return name == null ? "" : name;
    }

    public final String getOwnerPackage() {
        String packageName = this.mRule.getPackageName();
        new Owner(packageName, this.mRule.getConfigurationActivity(), this.mRule.getOwner());
        return packageName;
    }

    public final ZenPolicy getPolicy() {
        int interruptionFilter = this.mRule.getInterruptionFilter();
        if (interruptionFilter == 1 || interruptionFilter == 2) {
            ZenPolicy zenPolicy = this.mRule.getZenPolicy();
            Objects.requireNonNull(zenPolicy);
            return zenPolicy;
        }
        if (interruptionFilter == 3) {
            return new ZenPolicy.Builder(ZenModeConfig.getDefaultZenPolicy()).build().overwrittenWith(ZenPolicy.getBasePolicyInterruptionFilterNone());
        }
        if (interruptionFilter == 4) {
            return new ZenPolicy.Builder(ZenModeConfig.getDefaultZenPolicy()).build().overwrittenWith(ZenPolicy.getBasePolicyInterruptionFilterAlarms());
        }
        Log.wtf("ZenMode", "Rule " + this.mId + " with unexpected interruptionFilter " + this.mRule.getInterruptionFilter());
        ZenPolicy zenPolicy2 = this.mRule.getZenPolicy();
        Objects.requireNonNull(zenPolicy2);
        return zenPolicy2;
    }

    public final int hashCode() {
        return Objects.hash(this.mId, this.mRule, this.mKind, this.mStatus, this.mLastManualActivation);
    }

    public final boolean isActive() {
        return this.mStatus == Status.ENABLED_AND_ACTIVE;
    }

    public final boolean isManualDnd() {
        return this.mKind == Kind.MANUAL_DND;
    }

    public final String toString() {
        return this.mId + " (" + this.mKind + ", " + this.mStatus + ") -> " + this.mRule + " (lastManualActivation=" + this.mLastManualActivation + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mId);
        parcel.writeParcelable(this.mRule, 0);
        parcel.writeString(this.mKind.name());
        parcel.writeString(this.mStatus.name());
        if (this.mLastManualActivation == null) {
            parcel.writeBoolean(false);
        } else {
            parcel.writeBoolean(true);
            parcel.writeLong(this.mLastManualActivation.toEpochMilli());
        }
    }
}
