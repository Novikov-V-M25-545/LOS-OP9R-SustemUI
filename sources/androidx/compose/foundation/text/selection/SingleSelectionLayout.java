package androidx.compose.foundation.text.selection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SingleSelectionLayout {
    public SelectableInfo info;
    public boolean isStartHandle;
    public Selection previousSelection;

    public final CrossStatus getCrossStatus() {
        SelectableInfo selectableInfo = this.info;
        int i = selectableInfo.rawStartHandleOffset;
        int i2 = selectableInfo.rawEndHandleOffset;
        return i < i2 ? CrossStatus.NOT_CROSSED : i > i2 ? CrossStatus.CROSSED : CrossStatus.COLLAPSED;
    }

    public final String toString() {
        return "SingleSelectionLayout(isStartHandle=" + this.isStartHandle + ", crossed=" + getCrossStatus() + ", info=\n\t" + this.info + ')';
    }
}
