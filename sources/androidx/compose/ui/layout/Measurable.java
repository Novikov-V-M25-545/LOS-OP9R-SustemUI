package androidx.compose.ui.layout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface Measurable {
    Object getParentData();

    int maxIntrinsicHeight(int i);

    int maxIntrinsicWidth(int i);

    /* JADX INFO: renamed from: measure-BRTryo0 */
    Placeable mo549measureBRTryo0(long j);

    int minIntrinsicHeight(int i);

    int minIntrinsicWidth(int i);
}
