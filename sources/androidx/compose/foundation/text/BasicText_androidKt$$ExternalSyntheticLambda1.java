package androidx.compose.foundation.text;

import android.os.Trace;
import androidx.compose.runtime.snapshots.MutableSnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BasicText_androidKt$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ TextStyle f$0;
    public /* synthetic */ LayoutDirection f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ Density f$3;
    public /* synthetic */ FontFamilyResolverImpl f$4;

    @Override // java.lang.Runnable
    public final void run() {
        MutableSnapshot mutableSnapshotTakeNestedMutableSnapshot;
        TextStyle textStyle = this.f$0;
        LayoutDirection layoutDirection = this.f$1;
        String str = this.f$2;
        Density density = this.f$3;
        FontFamilyResolverImpl fontFamilyResolverImpl = this.f$4;
        Trace.beginSection("BackgroundTextMeasurement");
        try {
            Snapshot snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
            MutableSnapshot mutableSnapshot = snapshotCurrentSnapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshotCurrentSnapshot : null;
            if (mutableSnapshot == null || (mutableSnapshotTakeNestedMutableSnapshot = mutableSnapshot.takeNestedMutableSnapshot(null, null)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                Snapshot snapshotMakeCurrent = mutableSnapshotTakeNestedMutableSnapshot.makeCurrent();
                try {
                    TextStyle textStyleResolveDefaults = TextStyleKt.resolveDefaults(textStyle, layoutDirection);
                    EmptyList emptyList = EmptyList.INSTANCE;
                    new AndroidParagraphIntrinsics(str, textStyleResolveDefaults, emptyList, emptyList, fontFamilyResolverImpl, density).getMaxIntrinsicWidth();
                    mutableSnapshotTakeNestedMutableSnapshot.apply().check();
                    Trace.endSection();
                } finally {
                    Snapshot.restoreCurrent(snapshotMakeCurrent);
                }
            } finally {
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
