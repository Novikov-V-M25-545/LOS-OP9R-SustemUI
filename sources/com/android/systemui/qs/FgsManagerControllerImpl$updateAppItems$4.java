package com.android.systemui.qs;

import android.util.Log;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import com.android.systemui.qs.FgsManagerControllerImpl;
import com.android.systemui.qs.footer.data.repository.ForegroundServicesRepositoryImpl$hasNewChanges$1$dialogDismissedEvents$1$listener$1;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FgsManagerControllerImpl$updateAppItems$4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ FgsManagerControllerImpl$updateAppItems$4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                FgsManagerControllerImpl fgsManagerControllerImpl = (FgsManagerControllerImpl) this.this$0;
                FgsManagerControllerImpl.AppListAdapter appListAdapter = fgsManagerControllerImpl.appListAdapter;
                List listSortedWith = CollectionsKt.sortedWith(CollectionsKt.toList(fgsManagerControllerImpl.runningApps.values()), new FgsManagerControllerImpl$updateAppItems$4$run$$inlined$sortedByDescending$1());
                appListAdapter.getClass();
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef.element = appListAdapter.data;
                appListAdapter.data = listSortedWith;
                FgsManagerControllerImpl$AppListAdapter$setData$1 fgsManagerControllerImpl$AppListAdapter$setData$1 = new FgsManagerControllerImpl$AppListAdapter$setData$1();
                fgsManagerControllerImpl$AppListAdapter$setData$1.$oldData = ref$ObjectRef;
                fgsManagerControllerImpl$AppListAdapter$setData$1.$newData = listSortedWith;
                VarHandle.storeStoreFence();
                DiffUtil.calculateDiff(fgsManagerControllerImpl$AppListAdapter$setData$1).dispatchUpdatesTo(new AdapterListUpdateCallback(appListAdapter));
                break;
            case 1:
                ((FgsManagerControllerImpl) this.this$0).runningApps.clear();
                break;
            default:
                Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) ((ForegroundServicesRepositoryImpl$hasNewChanges$1$dialogDismissedEvents$1$listener$1) this.this$0).$$this$conflatedCallbackFlow)._channel.mo2676trySendJP2dKIU(Unit.INSTANCE);
                if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                    Log.e("ForegroundServicesRepositoryImpl", "Failed to send updated state - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                }
                break;
        }
    }
}
