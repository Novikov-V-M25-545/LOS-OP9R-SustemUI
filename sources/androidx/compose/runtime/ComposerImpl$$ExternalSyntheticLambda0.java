package androidx.compose.runtime;

import androidx.collection.MutableIntObjectMap;
import androidx.compose.runtime.changelist.ChangeList;
import androidx.compose.runtime.changelist.ComposerChangeListWriter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComposerImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ComposerImpl f$0;
    public /* synthetic */ ChangeList f$1;
    public /* synthetic */ SlotReader f$2;
    public /* synthetic */ MovableContentStateReference f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ComposerImpl composerImpl = this.f$0;
        ChangeList changeList = this.f$1;
        SlotReader slotReader = this.f$2;
        MovableContentStateReference movableContentStateReference = this.f$3;
        ComposerChangeListWriter composerChangeListWriter = composerImpl.changeListWriter;
        ChangeList changeList2 = composerChangeListWriter.changeList;
        try {
            composerChangeListWriter.changeList = changeList;
            SlotReader slotReader2 = composerImpl.reader;
            int[] iArr = composerImpl.nodeCountOverrides;
            MutableIntObjectMap mutableIntObjectMap = composerImpl.providerUpdates;
            composerImpl.nodeCountOverrides = null;
            composerImpl.providerUpdates = null;
            try {
                composerImpl.reader = slotReader;
                boolean z = composerChangeListWriter.implicitRootStart;
                try {
                    composerChangeListWriter.implicitRootStart = false;
                    composerImpl.invokeMovableContentLambda(movableContentStateReference.content, movableContentStateReference.locals, movableContentStateReference.parameter, true);
                    composerChangeListWriter.changeList = changeList2;
                    return Unit.INSTANCE;
                } finally {
                    composerChangeListWriter.implicitRootStart = z;
                }
            } finally {
                composerImpl.reader = slotReader2;
                composerImpl.nodeCountOverrides = iArr;
                composerImpl.providerUpdates = mutableIntObjectMap;
            }
        } catch (Throwable th) {
            composerChangeListWriter.changeList = changeList2;
            throw th;
        }
    }
}
