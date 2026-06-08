package com.android.systemui.log.table;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TableChange {
    public boolean bool;
    public String columnName;
    public String columnPrefix;

    /* JADX INFO: renamed from: int, reason: not valid java name */
    public Integer f39int;
    public boolean isInitial;
    public String str;
    public long timestamp;
    public DataType type;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DataType {
        public static final /* synthetic */ DataType[] $VALUES;
        public static final DataType BOOLEAN;
        public static final DataType EMPTY;
        public static final DataType INT;
        public static final DataType STRING;

        static {
            DataType dataType = new DataType("STRING", 0);
            STRING = dataType;
            DataType dataType2 = new DataType("BOOLEAN", 1);
            BOOLEAN = dataType2;
            DataType dataType3 = new DataType("INT", 2);
            INT = dataType3;
            DataType dataType4 = new DataType("EMPTY", 3);
            EMPTY = dataType4;
            DataType[] dataTypeArr = {dataType, dataType2, dataType3, dataType4};
            $VALUES = dataTypeArr;
            EnumEntriesKt.enumEntries(dataTypeArr);
        }

        public static DataType valueOf(String str) {
            return (DataType) Enum.valueOf(DataType.class, str);
        }

        public static DataType[] values() {
            return (DataType[]) $VALUES.clone();
        }
    }

    public TableChange() {
        DataType dataType = DataType.EMPTY;
        this.timestamp = 0L;
        this.columnPrefix = "";
        this.columnName = "";
        this.isInitial = false;
        this.type = dataType;
        this.bool = false;
        this.f39int = null;
        this.str = null;
        this.columnPrefix = StringsKt.take(500, "");
        this.columnName = StringsKt.take(500, this.columnName);
        String str = this.str;
        this.str = str != null ? StringsKt.take(500, str) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TableChange)) {
            return false;
        }
        TableChange tableChange = (TableChange) obj;
        return this.timestamp == tableChange.timestamp && Intrinsics.areEqual(this.columnPrefix, tableChange.columnPrefix) && Intrinsics.areEqual(this.columnName, tableChange.columnName) && this.isInitial == tableChange.isInitial && this.type == tableChange.type && this.bool == tableChange.bool && Intrinsics.areEqual(this.f39int, tableChange.f39int) && Intrinsics.areEqual(this.str, tableChange.str);
    }

    public final String getName() {
        return !StringsKt.isBlank(this.columnPrefix) ? AbstractResolvableFuture$$ExternalSyntheticOutline0.m(this.columnPrefix, ".", this.columnName) : this.columnName;
    }

    public final String getVal() {
        Object objValueOf;
        int iOrdinal = this.type.ordinal();
        if (iOrdinal == 0) {
            objValueOf = this.str;
        } else if (iOrdinal == 1) {
            objValueOf = Boolean.valueOf(this.bool);
        } else if (iOrdinal == 2) {
            objValueOf = this.f39int;
        } else {
            if (iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            objValueOf = null;
        }
        return (this.isInitial ? "**" : "").concat(String.valueOf(objValueOf));
    }

    public final boolean hasData() {
        return (StringsKt.isBlank(this.columnName) || this.type == DataType.EMPTY) ? false : true;
    }

    public final int hashCode() {
        int iM = TransitionData$$ExternalSyntheticOutline0.m((this.type.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Long.hashCode(this.timestamp) * 31, this.columnPrefix, 31), this.columnName, 31), 31, this.isInitial)) * 31, 31, this.bool);
        Integer num = this.f39int;
        int iHashCode = (iM + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.str;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final void reset(long j, String str, String str2, boolean z) {
        this.timestamp = j;
        this.columnPrefix = StringsKt.take(500, str);
        this.columnName = StringsKt.take(500, str2);
        this.isInitial = z;
        this.type = DataType.EMPTY;
        this.bool = false;
        this.f39int = 0;
        this.str = null;
    }

    public final String toString() {
        return "TableChange(timestamp=" + this.timestamp + ", columnPrefix=" + this.columnPrefix + ", columnName=" + this.columnName + ", isInitial=" + this.isInitial + ", type=" + this.type + ", bool=" + this.bool + ", int=" + this.f39int + ", str=" + this.str + ")";
    }
}
