package com.android.wm.shell.windowdecor.caption;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OccludingElement {
    public final Alignment alignment;
    public final int width;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Alignment {
        public static final /* synthetic */ Alignment[] $VALUES;
        public static final Alignment END;
        public static final Alignment START;

        static {
            Alignment alignment = new Alignment("START", 0);
            START = alignment;
            Alignment alignment2 = new Alignment("END", 1);
            END = alignment2;
            Alignment[] alignmentArr = {alignment, alignment2};
            $VALUES = alignmentArr;
            EnumEntriesKt.enumEntries(alignmentArr);
        }

        public static Alignment valueOf(String str) {
            return (Alignment) Enum.valueOf(Alignment.class, str);
        }

        public static Alignment[] values() {
            return (Alignment[]) $VALUES.clone();
        }
    }

    public OccludingElement(int i, Alignment alignment) {
        this.width = i;
        this.alignment = alignment;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OccludingElement)) {
            return false;
        }
        OccludingElement occludingElement = (OccludingElement) obj;
        return this.width == occludingElement.width && this.alignment == occludingElement.alignment;
    }

    public final int hashCode() {
        return this.alignment.hashCode() + (Integer.hashCode(this.width) * 31);
    }

    public final String toString() {
        return "OccludingElement(width=" + this.width + ", alignment=" + this.alignment + ")";
    }
}
