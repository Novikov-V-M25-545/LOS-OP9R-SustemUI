package com.android.systemui.communal.shared.model;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface CommunalContentSize {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    @Deprecated
    public final class FixedSize implements CommunalContentSize {
        public static final /* synthetic */ FixedSize[] $VALUES;
        public static final FixedSize FULL;
        public static final FixedSize HALF;
        public static final FixedSize THIRD;
        private final int span;

        static {
            FixedSize fixedSize = new FixedSize("FULL", 0, 6);
            FULL = fixedSize;
            FixedSize fixedSize2 = new FixedSize("HALF", 1, 3);
            HALF = fixedSize2;
            FixedSize fixedSize3 = new FixedSize("THIRD", 2, 2);
            THIRD = fixedSize3;
            FixedSize[] fixedSizeArr = {fixedSize, fixedSize2, fixedSize3};
            $VALUES = fixedSizeArr;
            EnumEntriesKt.enumEntries(fixedSizeArr);
        }

        public FixedSize(String str, int i, int i2) {
            this.span = i2;
        }

        public static FixedSize valueOf(String str) {
            return (FixedSize) Enum.valueOf(FixedSize.class, str);
        }

        public static FixedSize[] values() {
            return (FixedSize[]) $VALUES.clone();
        }

        @Override // com.android.systemui.communal.shared.model.CommunalContentSize
        public final int getSpan() {
            return this.span;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Responsive implements CommunalContentSize {
        public int span;

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Responsive m949boximpl(int i) {
            Responsive responsive = new Responsive();
            responsive.span = i;
            VarHandle.storeStoreFence();
            return responsive;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof Responsive) && this.span == ((Responsive) obj).span;
        }

        @Override // com.android.systemui.communal.shared.model.CommunalContentSize
        public final int getSpan() {
            return this.span;
        }

        public final int hashCode() {
            return Integer.hashCode(this.span);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.span, "Responsive(span=", ")");
        }
    }

    int getSpan();
}
