package com.android.systemui.bluetooth.qsdialog;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.time.SystemClock;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothDetailsContentManager {
    public ActivityStarter activityStarter;
    public Button audioSharingButton;
    public CompoundButton autoOnToggle;
    public TextView autoOnToggleInfoTextView;
    public View autoOnToggleLayout;
    public CompoundButton bluetoothToggle;
    public int cachedContentHeight;
    public View contentView;
    public CoroutineScope coroutineScope;
    public Adapter deviceItemAdapter;
    public RecyclerView deviceListView;
    public DialogTransitionAnimator dialogTransitionAnimator;
    public Button doneButton;
    public Function0 doneButtonCallback;
    public Drawable entryBackgroundActive;
    public Drawable entryBackgroundActiveEnd;
    public Drawable entryBackgroundActiveMiddle;
    public Drawable entryBackgroundActiveStart;
    public Drawable entryBackgroundInactive;
    public Drawable entryBackgroundInactiveEnd;
    public Drawable entryBackgroundInactiveMiddle;
    public Drawable entryBackgroundInactiveStart;
    public BluetoothDetailsContentViewModel.UiProperties initialUiProperties;
    public boolean isInDialog;
    public int lastConnectedDeviceIndex;
    public int lastItemRow;
    public long lastUiUpdateMs;
    public BluetoothTileDialogLogger logger;
    public CoroutineDispatcher mainDispatcher;
    public StateFlowImpl mutableBluetoothAutoOnToggle;
    public StateFlowImpl mutableBluetoothStateToggle;
    public StateFlowImpl mutableContentHeight;
    public StateFlowImpl mutableDeviceItemClick;
    public View pairNewDeviceButton;
    public ProgressBar progressBarAnimation;
    public View progressBarBackground;
    public View scrollViewContent;
    public View seeAllButton;
    public boolean showSeeAll;
    public TextView subtitleTextView;
    public SystemClock systemClock;
    public UiEventLogger uiEventLogger;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Adapter extends RecyclerView.Adapter {
        public final AsyncListDiffer asyncListDiffer;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class DeviceItemViewHolder extends RecyclerView.ViewHolder {
            public final ImageView actionIcon;
            public final View actionIconView;
            public final View container;
            public final View divider;
            public final ImageView iconView;
            public final TextView nameView;
            public final TextView summaryView;

            public DeviceItemViewHolder(View view) {
                super(view);
                this.container = view.requireViewById(R.id.bluetooth_device_row);
                this.nameView = (TextView) view.requireViewById(R.id.bluetooth_device_name);
                this.summaryView = (TextView) view.requireViewById(R.id.bluetooth_device_summary);
                this.iconView = (ImageView) view.requireViewById(R.id.bluetooth_device_icon);
                this.actionIcon = (ImageView) view.requireViewById(R.id.gear_icon_image);
                this.actionIconView = view.requireViewById(R.id.gear_icon);
                this.divider = view.requireViewById(R.id.divider);
            }
        }

        public Adapter() {
            BluetoothDetailsContentManager$Adapter$diffUtilCallback$1 bluetoothDetailsContentManager$Adapter$diffUtilCallback$1 = new BluetoothDetailsContentManager$Adapter$diffUtilCallback$1();
            AdapterListUpdateCallback adapterListUpdateCallback = new AdapterListUpdateCallback(this);
            synchronized (AsyncDifferConfig.Builder.sExecutorLock) {
                try {
                    if (AsyncDifferConfig.Builder.sDiffExecutor == null) {
                        AsyncDifferConfig.Builder.sDiffExecutor = Executors.newFixedThreadPool(2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Executor executor = AsyncDifferConfig.Builder.sDiffExecutor;
            AsyncDifferConfig asyncDifferConfig = new AsyncDifferConfig();
            asyncDifferConfig.mBackgroundThreadExecutor = executor;
            asyncDifferConfig.mDiffCallback = bluetoothDetailsContentManager$Adapter$diffUtilCallback$1;
            VarHandle.storeStoreFence();
            AsyncListDiffer asyncListDiffer = new AsyncListDiffer();
            asyncListDiffer.mListeners = new CopyOnWriteArrayList();
            asyncListDiffer.mReadOnlyList = Collections.EMPTY_LIST;
            asyncListDiffer.mUpdateCallback = adapterListUpdateCallback;
            asyncListDiffer.mConfig = asyncDifferConfig;
            asyncListDiffer.mMainThreadExecutor = AsyncListDiffer.sMainThreadExecutor;
            VarHandle.storeStoreFence();
            this.asyncListDiffer = asyncListDiffer;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.asyncListDiffer.mReadOnlyList.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            int color;
            DeviceItemViewHolder deviceItemViewHolder = (DeviceItemViewHolder) viewHolder;
            DeviceItem deviceItem = (DeviceItem) this.asyncListDiffer.mReadOnlyList.get(i);
            deviceItem.getClass();
            BluetoothDetailsContentManager bluetoothDetailsContentManager = BluetoothDetailsContentManager.this;
            int i2 = 0;
            int i3 = 1;
            boolean z = deviceItem.type == DeviceItemType.CONNECTED_BLUETOOTH_DEVICE;
            String str = deviceItem.deviceName;
            boolean z2 = deviceItem.isActive;
            View view = deviceItemViewHolder.container;
            boolean z3 = bluetoothDetailsContentManager.isInDialog;
            view.setEnabled(deviceItem.isEnabled);
            view.setBackground(view.getContext().getDrawable(deviceItem.background.intValue()));
            BluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2 bluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2 = new BluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2(i3);
            bluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2.this$0 = bluetoothDetailsContentManager;
            bluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2.$item = deviceItem;
            VarHandle.storeStoreFence();
            view.setOnClickListener(bluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2);
            int i4 = android.R.color.materialColorOnTertiaryFixed;
            if (z3) {
                Context context = view.getContext();
                if (z2) {
                    i4 = 17171121;
                }
                color = context.getColor(i4);
            } else {
                Context context2 = view.getContext();
                if (z) {
                    i4 = 17171121;
                }
                color = context2.getColor(i4);
            }
            ImageView imageView = deviceItemViewHolder.iconView;
            Pair pair = deviceItem.iconWithDescription;
            imageView.setImageDrawable((Drawable) pair.getFirst());
            imageView.setContentDescription((CharSequence) pair.getSecond());
            deviceItemViewHolder.actionIcon.setImageResource(deviceItem.actionIconRes);
            Drawable drawable = deviceItemViewHolder.actionIcon.getDrawable();
            if (drawable != null) {
                drawable.setTint(color);
            }
            deviceItemViewHolder.actionIconView.setContentDescription(view.getResources().getString(deviceItem.actionIconAccessibilityLabelRes, str));
            deviceItemViewHolder.divider.setBackgroundColor(color);
            if (z3) {
                TextView textView = deviceItemViewHolder.nameView;
                int i5 = R.style.TextAppearance_BluetoothTileDialog;
                textView.setTextAppearance(z2 ? 2132018317 : 2132018316);
                TextView textView2 = deviceItemViewHolder.summaryView;
                if (z2) {
                    i5 = 2132018317;
                }
                textView2.setTextAppearance(i5);
            } else {
                deviceItemViewHolder.nameView.setTextAppearance(z ? R.style.TextAppearance_TileDetailsEntryTitle_Active : R.style.TextAppearance_TileDetailsEntryTitle);
                deviceItemViewHolder.summaryView.setTextAppearance(z ? R.style.TextAppearance_TileDetailsEntrySubTitle_Active : R.style.TextAppearance_TileDetailsEntrySubTitle);
            }
            view.setAccessibilityDelegate(new BluetoothDetailsContentManager$bind$4$2(i3, deviceItem));
            deviceItemViewHolder.nameView.setText(str);
            deviceItemViewHolder.summaryView.setText(deviceItem.connectionSummary);
            deviceItemViewHolder.summaryView.setSelected(true);
            View view2 = deviceItemViewHolder.actionIconView;
            BluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2 bluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$22 = new BluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2(i2);
            bluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$22.this$0 = bluetoothDetailsContentManager;
            bluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$22.$item = deviceItem;
            VarHandle.storeStoreFence();
            view2.setOnClickListener(bluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$22);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(int i, ViewGroup viewGroup) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.bluetooth_device_item, viewGroup, false);
            viewInflate.getClass();
            return new DeviceItemViewHolder(viewInflate);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ BluetoothDetailsContentManager this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.doneButtonCallback.invoke();
                    break;
                case 1:
                    BluetoothDetailsContentManager bluetoothDetailsContentManager = this.this$0;
                    view.getClass();
                    bluetoothDetailsContentManager.uiEventLogger.log(BluetoothTileDialogUiEvent.SEE_ALL_CLICKED);
                    bluetoothDetailsContentManager.startSettingsActivity(new Intent("com.android.settings.PREVIOUSLY_CONNECTED_DEVICE"), view);
                    break;
                case 2:
                    BluetoothDetailsContentManager bluetoothDetailsContentManager2 = this.this$0;
                    view.getClass();
                    bluetoothDetailsContentManager2.uiEventLogger.log(BluetoothTileDialogUiEvent.PAIR_NEW_DEVICE_CLICKED);
                    bluetoothDetailsContentManager2.startSettingsActivity(new Intent("android.settings.BLUETOOTH_PAIRING_SETTINGS"), view);
                    break;
                default:
                    BluetoothDetailsContentManager bluetoothDetailsContentManager3 = this.this$0;
                    view.getClass();
                    bluetoothDetailsContentManager3.uiEventLogger.log(BluetoothTileDialogUiEvent.BLUETOOTH_AUDIO_SHARING_BUTTON_CLICKED);
                    Intent intent = new Intent("com.android.settings.BLUETOOTH_AUDIO_SHARING_SETTINGS");
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("START_LE_AUDIO_SHARING", true);
                    intent.putExtra(":settings:show_fragment_args", bundle);
                    bluetoothDetailsContentManager3.startSettingsActivity(intent, view);
                    break;
            }
        }
    }

    public final void bind(View view, SystemUIDialog systemUIDialog, CoroutineScope coroutineScope, BluetoothDetailsContentViewModel.DetailsUIState detailsUIState) {
        BluetoothDetailsContentViewModel.UiProperties uiProperties = this.initialUiProperties;
        this.contentView = view;
        this.coroutineScope = coroutineScope;
        this.bluetoothToggle = (CompoundButton) view.requireViewById(R.id.bluetooth_toggle);
        this.seeAllButton = view.requireViewById(R.id.see_all_button);
        this.pairNewDeviceButton = view.requireViewById(R.id.pair_new_device_button);
        this.deviceListView = (RecyclerView) view.requireViewById(R.id.device_list);
        this.autoOnToggle = (CompoundButton) view.requireViewById(R.id.bluetooth_auto_on_toggle);
        this.autoOnToggleLayout = view.requireViewById(R.id.bluetooth_auto_on_toggle_layout);
        this.autoOnToggleInfoTextView = (TextView) view.requireViewById(R.id.bluetooth_auto_on_toggle_info_text);
        this.audioSharingButton = (Button) view.requireViewById(R.id.audio_sharing_button);
        this.progressBarAnimation = (ProgressBar) view.requireViewById(R.id.bluetooth_tile_dialog_progress_animation);
        this.scrollViewContent = view.requireViewById(R.id.scroll_view);
        boolean z = this.isInDialog;
        if (z) {
            this.progressBarBackground = view.requireViewById(R.id.bluetooth_tile_dialog_progress_background);
            this.subtitleTextView = (TextView) view.requireViewById(R.id.bluetooth_tile_dialog_subtitle);
            this.doneButton = (Button) view.requireViewById(R.id.done_button);
        } else {
            this.entryBackgroundActive = view.getContext().getDrawable(R.drawable.settingslib_entry_bg_on);
            this.entryBackgroundActiveStart = view.getContext().getDrawable(R.drawable.settingslib_entry_bg_on_start);
            this.entryBackgroundActiveEnd = view.getContext().getDrawable(R.drawable.settingslib_entry_bg_on_end);
            this.entryBackgroundActiveMiddle = view.getContext().getDrawable(R.drawable.settingslib_entry_bg_on_middle);
            this.entryBackgroundInactive = view.getContext().getDrawable(R.drawable.settingslib_entry_bg_off);
            this.entryBackgroundInactiveStart = view.getContext().getDrawable(R.drawable.settingslib_entry_bg_off_start);
            this.entryBackgroundInactiveEnd = view.getContext().getDrawable(R.drawable.settingslib_entry_bg_off_end);
            this.entryBackgroundInactiveMiddle = view.getContext().getDrawable(R.drawable.settingslib_entry_bg_off_middle);
        }
        CompoundButton compoundButton = this.bluetoothToggle;
        if (compoundButton == null) {
            compoundButton = null;
        }
        int i = 0;
        BluetoothDetailsContentManager$setupToggle$1 bluetoothDetailsContentManager$setupToggle$1 = new BluetoothDetailsContentManager$setupToggle$1(i);
        bluetoothDetailsContentManager$setupToggle$1.this$0 = this;
        VarHandle.storeStoreFence();
        compoundButton.setOnCheckedChangeListener(bluetoothDetailsContentManager$setupToggle$1);
        View view2 = this.autoOnToggleLayout;
        if (view2 == null) {
            view2 = null;
        }
        view2.setVisibility(uiProperties.autoOnToggleVisibility);
        CompoundButton compoundButton2 = this.autoOnToggle;
        if (compoundButton2 == null) {
            compoundButton2 = null;
        }
        int i2 = 1;
        BluetoothDetailsContentManager$setupToggle$1 bluetoothDetailsContentManager$setupToggle$12 = new BluetoothDetailsContentManager$setupToggle$1(i2);
        bluetoothDetailsContentManager$setupToggle$12.this$0 = this;
        VarHandle.storeStoreFence();
        compoundButton2.setOnCheckedChangeListener(bluetoothDetailsContentManager$setupToggle$12);
        RecyclerView recyclerView = this.deviceListView;
        if (recyclerView == null) {
            recyclerView = null;
        }
        View view3 = this.contentView;
        if (view3 == null) {
            view3 = null;
        }
        view3.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        recyclerView.setAdapter(this.deviceItemAdapter);
        if (!z) {
            RecyclerView recyclerView2 = this.deviceListView;
            if (recyclerView2 == null) {
                recyclerView2 = null;
            }
            BluetoothDetailsContentManager$setupRecyclerView$2 bluetoothDetailsContentManager$setupRecyclerView$2 = new BluetoothDetailsContentManager$setupRecyclerView$2();
            bluetoothDetailsContentManager$setupRecyclerView$2.this$0 = this;
            VarHandle.storeStoreFence();
            recyclerView2.addItemDecoration(bluetoothDetailsContentManager$setupRecyclerView$2);
        }
        Button button = this.doneButton;
        if (button != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            button.setOnClickListener(anonymousClass1);
        }
        TextView textView = this.subtitleTextView;
        if (textView != null) {
            textView.setText(view.getContext().getString(uiProperties.subTitleResId));
        }
        View view4 = this.seeAllButton;
        if (view4 == null) {
            view4 = null;
        }
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(i2);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        view4.setOnClickListener(anonymousClass12);
        View view5 = this.pairNewDeviceButton;
        if (view5 == null) {
            view5 = null;
        }
        AnonymousClass1 anonymousClass13 = new AnonymousClass1(2);
        anonymousClass13.this$0 = this;
        VarHandle.storeStoreFence();
        view5.setOnClickListener(anonymousClass13);
        Button button2 = this.audioSharingButton;
        if (button2 == null) {
            button2 = null;
        }
        AnonymousClass1 anonymousClass14 = new AnonymousClass1(3);
        anonymousClass14.this$0 = this;
        VarHandle.storeStoreFence();
        button2.setOnClickListener(anonymousClass14);
        button2.setAccessibilityDelegate(new BluetoothDetailsContentManager$bind$4$2(i, view));
        if (z) {
            View view6 = this.scrollViewContent;
            if (view6 == null) {
                view6 = null;
            }
            view6.setMinimumHeight(view6.getResources().getDimensionPixelSize(uiProperties.scrollViewMinHeightResId));
            view6.getLayoutParams().height = Math.max(this.cachedContentHeight, view6.getMinimumHeight());
        }
        CoroutineScope coroutineScope2 = this.coroutineScope;
        if (coroutineScope2 == null) {
            coroutineScope2 = null;
        }
        BuildersKt.launch$default(coroutineScope2, null, null, new BluetoothDetailsContentManager$updateDetailsUI$1(detailsUIState, this, systemUIDialog, null), 3);
    }

    public final void startSettingsActivity(Intent intent, View view) {
        CoroutineScope coroutineScope = this.coroutineScope;
        if (coroutineScope == null) {
            coroutineScope = null;
        }
        if (CoroutineScopeKt.isActive(coroutineScope)) {
            intent.setFlags(335544320);
            DialogTransitionAnimator.AnonymousClass1 anonymousClass1CreateActivityTransitionController$default = DialogTransitionAnimator.createActivityTransitionController$default(this.dialogTransitionAnimator, view);
            if (anonymousClass1CreateActivityTransitionController$default == null) {
                CoroutineScope coroutineScope2 = this.coroutineScope;
                if (coroutineScope2 == null) {
                    coroutineScope2 = null;
                }
                CoroutineScopeKt.cancel(coroutineScope2, null);
            }
            this.activityStarter.postStartActivityDismissingKeyguard(intent, 0, anonymousClass1CreateActivityTransitionController$default);
        }
    }

    public static /* synthetic */ void getBluetoothAutoOnToggle$annotations() {
    }

    public static /* synthetic */ void getBluetoothStateToggle$annotations() {
    }

    public static /* synthetic */ void getContentHeight$annotations() {
    }

    public static /* synthetic */ void getDeviceItemClick$annotations() {
    }
}
