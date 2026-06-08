package com.android.keyguard;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Trace;
import android.util.Log;
import android.view.Display;
import android.view.View;
import androidx.collection.ArraySet;
import androidx.lifecycle.Observer;
import androidx.slice.ArrayUtils;
import androidx.slice.Slice;
import androidx.slice.SliceViewManager;
import androidx.slice.widget.ListContent;
import androidx.slice.widget.RowContent;
import androidx.slice.widget.SliceLiveData;
import com.android.keyguard.KeyguardSliceView;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.KeyguardSliceProvider;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSliceViewController extends ViewController implements Dumpable {
    public ActivityStarter mActivityStarter;
    public Handler mBgHandler;
    public Map mClickActions;
    public ConfigurationController mConfigurationController;
    public AnonymousClass1 mConfigurationListener;
    public int mDisplayId;
    public DisplayTracker mDisplayTracker;
    public DumpManager mDumpManager;
    public Handler mHandler;
    public KeyguardInteractor mKeyguardInteractor;
    public Uri mKeyguardSliceUri;
    public SliceLiveData.SliceLiveDataImpl mLiveData;
    public AnonymousClass2 mObserver;
    public PowerInteractor mPowerInteractor;
    public Slice mSlice;

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardSliceViewController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ KeyguardSliceViewController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            ((KeyguardSliceView) this.this$0.mView).onDensityOrFontScaleChanged();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            KeyguardSliceView keyguardSliceView = (KeyguardSliceView) this.this$0.mView;
            for (int i = 0; i < keyguardSliceView.mRow.getChildCount(); i++) {
                View childAt = keyguardSliceView.mRow.getChildAt(i);
                if (childAt instanceof KeyguardSliceView.KeyguardSliceTextView) {
                    ((KeyguardSliceView.KeyguardSliceTextView) childAt).setTextAppearance(R.style.TextAppearance_Keyguard_Secondary);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardSliceViewController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Observer {
        public /* synthetic */ KeyguardSliceViewController this$0;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            Slice slice = (Slice) obj;
            KeyguardSliceViewController keyguardSliceViewController = this.this$0;
            keyguardSliceViewController.mSlice = slice;
            Trace.beginSection("KeyguardSliceViewController#showSlice");
            boolean z = false;
            if (slice == null) {
                KeyguardSliceView keyguardSliceView = (KeyguardSliceView) keyguardSliceViewController.mView;
                keyguardSliceView.mTitle.setVisibility(8);
                keyguardSliceView.mRow.setVisibility(8);
                keyguardSliceView.mHasHeader = false;
                Trace.endSection();
                return;
            }
            ListContent listContent = new ListContent(slice);
            RowContent rowContent = listContent.mHeaderContent;
            if (rowContent != null && !ArrayUtils.contains(rowContent.mSliceItem.mHints, "list_item")) {
                z = true;
            }
            List list = (List) listContent.mRowItems.stream().filter(new KeyguardSliceViewController$$ExternalSyntheticLambda4()).collect(Collectors.toList());
            KeyguardSliceView keyguardSliceView2 = (KeyguardSliceView) keyguardSliceViewController.mView;
            if (!z) {
                rowContent = null;
            }
            keyguardSliceViewController.mClickActions = keyguardSliceView2.showSlice(rowContent, list);
            Trace.endSection();
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("  mSlice: " + this.mSlice);
        printWriter.println("  mClickActions: " + this.mClickActions);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        setupUri();
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        View view = this.mView;
        ReadonlyStateFlow readonlyStateFlow = this.mKeyguardInteractor.dozeTimeTick;
        KeyguardSliceViewController$$ExternalSyntheticLambda1 keyguardSliceViewController$$ExternalSyntheticLambda1 = new KeyguardSliceViewController$$ExternalSyntheticLambda1(0);
        keyguardSliceViewController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(view, readonlyStateFlow, keyguardSliceViewController$$ExternalSyntheticLambda1, emptyCoroutineContext);
        View view2 = this.mView;
        StateFlow stateFlow = this.mPowerInteractor.screenPowerState;
        KeyguardSliceViewController$$ExternalSyntheticLambda1 keyguardSliceViewController$$ExternalSyntheticLambda12 = new KeyguardSliceViewController$$ExternalSyntheticLambda1(1);
        keyguardSliceViewController$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(view2, stateFlow, keyguardSliceViewController$$ExternalSyntheticLambda12, emptyCoroutineContext);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        SliceLiveData.SliceLiveDataImpl sliceLiveDataImpl;
        Display display = ((KeyguardSliceView) this.mView).getDisplay();
        if (display != null) {
            this.mDisplayId = display.getDisplayId();
        }
        int i = this.mDisplayId;
        this.mDisplayTracker.getClass();
        if (i == 0 && (sliceLiveDataImpl = this.mLiveData) != null) {
            sliceLiveDataImpl.observeForever(this.mObserver);
        }
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        this.mDumpManager.registerNormalDumpable("KeyguardSliceViewCtrl@" + Integer.toHexString(hashCode()), this);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        SliceLiveData.SliceLiveDataImpl sliceLiveDataImpl;
        int i = this.mDisplayId;
        this.mDisplayTracker.getClass();
        if (i == 0 && (sliceLiveDataImpl = this.mLiveData) != null) {
            sliceLiveDataImpl.removeObserver(this.mObserver);
        }
        this.mConfigurationController.removeCallback(this.mConfigurationListener);
        this.mDumpManager.unregisterDumpable("KeyguardSliceViewCtrl@" + Integer.toHexString(hashCode()));
    }

    public final void refresh() {
        Slice sliceBindSlice;
        Trace.beginSection("KeyguardSliceViewController#refresh");
        try {
            if ("content://com.android.systemui.keyguard/main".equals(this.mKeyguardSliceUri.toString())) {
                KeyguardSliceProvider keyguardSliceProvider = KeyguardSliceProvider.sInstance;
                if (keyguardSliceProvider != null) {
                    Handler handler = this.mBgHandler;
                    KeyguardSliceViewController$$ExternalSyntheticLambda0 keyguardSliceViewController$$ExternalSyntheticLambda0 = new KeyguardSliceViewController$$ExternalSyntheticLambda0(0);
                    keyguardSliceViewController$$ExternalSyntheticLambda0.f$0 = this;
                    keyguardSliceViewController$$ExternalSyntheticLambda0.f$1 = keyguardSliceProvider;
                    VarHandle.storeStoreFence();
                    handler.post(keyguardSliceViewController$$ExternalSyntheticLambda0);
                    return;
                }
                Log.w("KeyguardSliceViewCtrl", "Keyguard slice not bound yet?");
                sliceBindSlice = null;
            } else {
                sliceBindSlice = SliceViewManager.getInstance(((KeyguardSliceView) this.mView).getContext()).bindSlice(this.mKeyguardSliceUri);
            }
            this.mObserver.onChanged(sliceBindSlice);
        } finally {
            Trace.endSection();
        }
    }

    public final void setupUri() {
        boolean z;
        AnonymousClass2 anonymousClass2 = this.mObserver;
        SliceLiveData.SliceLiveDataImpl sliceLiveDataImpl = this.mLiveData;
        if (sliceLiveDataImpl == null || sliceLiveDataImpl.mActiveCount <= 0) {
            z = false;
        } else {
            sliceLiveDataImpl.removeObserver(anonymousClass2);
            z = true;
        }
        this.mKeyguardSliceUri = Uri.parse("content://com.android.systemui.keyguard/main");
        Context context = ((KeyguardSliceView) this.mView).getContext();
        Uri uri = this.mKeyguardSliceUri;
        ArraySet arraySet = SliceLiveData.SUPPORTED_SPECS;
        SliceLiveData.SliceLiveDataImpl sliceLiveDataImpl2 = new SliceLiveData.SliceLiveDataImpl(context.getApplicationContext(), uri, null);
        this.mLiveData = sliceLiveDataImpl2;
        if (z) {
            sliceLiveDataImpl2.observeForever(anonymousClass2);
        }
    }
}
