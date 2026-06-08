package androidx.compose.ui.unit;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextUnit {
    public static final TextUnitType[] TextUnitTypes;
    public static final long Unspecified;
    public long packedValue;

    static {
        TextUnitType textUnitType = new TextUnitType();
        textUnitType.type = 0L;
        VarHandle.storeStoreFence();
        TextUnitType textUnitType2 = new TextUnitType();
        textUnitType2.type = 4294967296L;
        VarHandle.storeStoreFence();
        TextUnitType textUnitType3 = new TextUnitType();
        textUnitType3.type = 8589934592L;
        VarHandle.storeStoreFence();
        TextUnitTypes = new TextUnitType[]{textUnitType, textUnitType2, textUnitType3};
        Unspecified = TextUnitKt.pack(Float.NaN, 0L);
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TextUnit m765boximpl(long j) {
        TextUnit textUnit = new TextUnit();
        textUnit.packedValue = j;
        VarHandle.storeStoreFence();
        return textUnit;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m766equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: getType-UIouoOA, reason: not valid java name */
    public static final long m767getTypeUIouoOA(long j) {
        return TextUnitTypes[(int) ((j & 1095216660480L) >>> 32)].type;
    }

    /* JADX INFO: renamed from: getValue-impl, reason: not valid java name */
    public static final float m768getValueimpl(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: isEm-impl, reason: not valid java name */
    public static final boolean m769isEmimpl(long j) {
        return (j & 1095216660480L) == 8589934592L;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m770toStringimpl(long j) {
        long jM767getTypeUIouoOA = m767getTypeUIouoOA(j);
        if (TextUnitType.m773equalsimpl0(jM767getTypeUIouoOA, 0L)) {
            return "Unspecified";
        }
        if (TextUnitType.m773equalsimpl0(jM767getTypeUIouoOA, 4294967296L)) {
            return m768getValueimpl(j) + ".sp";
        }
        if (!TextUnitType.m773equalsimpl0(jM767getTypeUIouoOA, 8589934592L)) {
            return "Invalid";
        }
        return m768getValueimpl(j) + ".em";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TextUnit) && this.packedValue == ((TextUnit) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return m770toStringimpl(this.packedValue);
    }
}
