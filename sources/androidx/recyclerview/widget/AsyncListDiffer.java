package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.DiffUtil;
import com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$Adapter$diffUtilCallback$1;
import com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$sam$java_lang_Runnable$0;
import com.android.systemui.bluetooth.qsdialog.DeviceItem;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AsyncListDiffer {
    public static final MainThreadExecutor sMainThreadExecutor;
    public AsyncDifferConfig mConfig;
    public List mList;
    public List mListeners;
    public Executor mMainThreadExecutor;
    public int mMaxScheduledGeneration;
    public List mReadOnlyList;
    public AdapterListUpdateCallback mUpdateCallback;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.AsyncListDiffer$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ AsyncListDiffer this$0;
        public /* synthetic */ BluetoothDetailsContentManager$sam$java_lang_Runnable$0 val$commitCallback;
        public /* synthetic */ List val$newList;
        public /* synthetic */ List val$oldList;
        public /* synthetic */ int val$runGeneration;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.AsyncListDiffer$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C00291 extends DiffUtil.Callback {
            public /* synthetic */ AnonymousClass1 this$1;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                AnonymousClass1 anonymousClass1 = this.this$1;
                Object obj = anonymousClass1.val$oldList.get(i);
                Object obj2 = anonymousClass1.val$newList.get(i2);
                if (obj == null || obj2 == null) {
                    if (obj == null && obj2 == null) {
                        return true;
                    }
                    throw new AssertionError();
                }
                anonymousClass1.this$0.mConfig.mDiffCallback.getClass();
                DeviceItem deviceItem = (DeviceItem) obj;
                DeviceItem deviceItem2 = (DeviceItem) obj2;
                if (deviceItem.type != deviceItem2.type || !Intrinsics.areEqual(deviceItem.cachedBluetoothDevice, deviceItem2.cachedBluetoothDevice) || !Intrinsics.areEqual(deviceItem.deviceName, deviceItem2.deviceName) || !Intrinsics.areEqual(deviceItem.connectionSummary, deviceItem2.connectionSummary)) {
                    return false;
                }
                Pair pair = deviceItem.iconWithDescription;
                String str = pair != null ? (String) pair.getSecond() : null;
                Pair pair2 = deviceItem2.iconWithDescription;
                return Intrinsics.areEqual(str, pair2 != null ? (String) pair2.getSecond() : null) && Intrinsics.areEqual(deviceItem.background, deviceItem2.background) && deviceItem.isEnabled == deviceItem2.isEnabled && Intrinsics.areEqual(deviceItem.actionAccessibilityLabel, deviceItem2.actionAccessibilityLabel) && deviceItem.actionIconAccessibilityLabelRes == deviceItem2.actionIconAccessibilityLabelRes;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                AnonymousClass1 anonymousClass1 = this.this$1;
                Object obj = anonymousClass1.val$oldList.get(i);
                Object obj2 = anonymousClass1.val$newList.get(i2);
                if (obj == null || obj2 == null) {
                    return obj == null && obj2 == null;
                }
                anonymousClass1.this$0.mConfig.mDiffCallback.getClass();
                return Intrinsics.areEqual(((DeviceItem) obj).cachedBluetoothDevice, ((DeviceItem) obj2).cachedBluetoothDevice);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final void getChangePayload(int i, int i2) {
                AnonymousClass1 anonymousClass1 = this.this$1;
                Object obj = anonymousClass1.val$oldList.get(i);
                Object obj2 = anonymousClass1.val$newList.get(i2);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                BluetoothDetailsContentManager$Adapter$diffUtilCallback$1 bluetoothDetailsContentManager$Adapter$diffUtilCallback$1 = anonymousClass1.this$0.mConfig.mDiffCallback;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.this$1.val$newList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.this$1.val$oldList.size();
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.AsyncListDiffer$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass2 implements Runnable {
            public /* synthetic */ AnonymousClass1 this$1;
            public /* synthetic */ DiffUtil.DiffResult val$result;

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass1 anonymousClass1 = this.this$1;
                AsyncListDiffer asyncListDiffer = anonymousClass1.this$0;
                if (asyncListDiffer.mMaxScheduledGeneration == anonymousClass1.val$runGeneration) {
                    List list = anonymousClass1.val$newList;
                    DiffUtil.DiffResult diffResult = this.val$result;
                    BluetoothDetailsContentManager$sam$java_lang_Runnable$0 bluetoothDetailsContentManager$sam$java_lang_Runnable$0 = anonymousClass1.val$commitCallback;
                    asyncListDiffer.mList = list;
                    asyncListDiffer.mReadOnlyList = Collections.unmodifiableList(list);
                    diffResult.dispatchUpdatesTo(asyncListDiffer.mUpdateCallback);
                    asyncListDiffer.onCurrentListChanged(bluetoothDetailsContentManager$sam$java_lang_Runnable$0);
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            C00291 c00291 = new C00291();
            c00291.this$1 = this;
            VarHandle.storeStoreFence();
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(c00291);
            Executor executor = this.this$0.mMainThreadExecutor;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$1 = this;
            anonymousClass2.val$result = diffResultCalculateDiff;
            VarHandle.storeStoreFence();
            executor.execute(anonymousClass2);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MainThreadExecutor implements Executor {
        public Handler mHandler;

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.mHandler.post(runnable);
        }
    }

    static {
        MainThreadExecutor mainThreadExecutor = new MainThreadExecutor();
        mainThreadExecutor.mHandler = new Handler(Looper.getMainLooper());
        VarHandle.storeStoreFence();
        sMainThreadExecutor = mainThreadExecutor;
    }

    public final void onCurrentListChanged(BluetoothDetailsContentManager$sam$java_lang_Runnable$0 bluetoothDetailsContentManager$sam$java_lang_Runnable$0) {
        Iterator it = ((CopyOnWriteArrayList) this.mListeners).iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        bluetoothDetailsContentManager$sam$java_lang_Runnable$0.run();
    }
}
