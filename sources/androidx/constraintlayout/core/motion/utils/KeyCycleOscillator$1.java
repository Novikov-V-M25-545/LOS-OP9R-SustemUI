package androidx.constraintlayout.core.motion.utils;

import java.util.Comparator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyCycleOscillator$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Integer.compare(((KeyCycleOscillator$WavePoint) obj).mPosition, ((KeyCycleOscillator$WavePoint) obj2).mPosition);
    }
}
