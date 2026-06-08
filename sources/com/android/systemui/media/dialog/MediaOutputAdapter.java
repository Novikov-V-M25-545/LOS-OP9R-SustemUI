package com.android.systemui.media.dialog;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.google.android.material.slider.Slider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputAdapter extends RecyclerView.Adapter {
    public static final boolean DEBUG = Log.isLoggable("MediaOutputAdapterBase", 3);
    public MediaSwitchingController mController;
    public int mCurrentActivePosition;
    public boolean mIsDragging;
    public List mMediaItemList;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ColorTheme {
        public final int containerRestrictedVolumeBackground;
        public final float contentAlpha;
        public final int iconColor;
        public final int sliderActiveColor;
        public final int sliderActiveIconColor;
        public final int sliderInactiveColor;
        public final int sliderInactiveIconColor;
        public final int statusIconColor;
        public final int subtitleColor;
        public final int titleColor;

        public ColorTheme(MediaOutputAdapter mediaOutputAdapter, boolean z, float f) {
            this.contentAlpha = f;
            MediaOutputColorScheme mediaOutputColorScheme = mediaOutputAdapter.mController.mMediaOutputColorScheme;
            this.titleColor = z ? mediaOutputColorScheme.getOnPrimary() : mediaOutputColorScheme.getOnSurface();
            this.subtitleColor = z ? mediaOutputColorScheme.getOnPrimary() : mediaOutputColorScheme.getOnSurfaceVariant();
            this.iconColor = z ? mediaOutputColorScheme.getOnPrimary() : mediaOutputColorScheme.getOnSurface();
            this.statusIconColor = z ? mediaOutputColorScheme.getOnPrimary() : mediaOutputColorScheme.getOnSurfaceVariant();
            this.sliderActiveColor = mediaOutputColorScheme.getPrimary();
            this.sliderActiveIconColor = mediaOutputColorScheme.getOnPrimary();
            this.sliderInactiveColor = mediaOutputColorScheme.getSecondaryContainer();
            this.sliderInactiveIconColor = mediaOutputColorScheme.getOnSurface();
            this.containerRestrictedVolumeBackground = mediaOutputColorScheme.getPrimary();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((CopyOnWriteArrayList) this.mMediaItemList).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        String id;
        int iHashCode;
        if (i >= ((CopyOnWriteArrayList) this.mMediaItemList).size()) {
            InvocationLightsView$$ExternalSyntheticOutline0.m(i, "Item position exceeds list size: ", "MediaOutputAdapter");
            return -1L;
        }
        MediaItem mediaItem = (MediaItem) ((CopyOnWriteArrayList) this.mMediaItemList).get(i);
        int i2 = mediaItem.mMediaItemType;
        if (i2 != 0) {
            if (i2 == 1) {
                iHashCode = mediaItem.mTitle.hashCode();
                return iHashCode;
            }
            if (i2 == 3) {
                return i2;
            }
            return -1L;
        }
        MediaDevice mediaDevice = (MediaDevice) mediaItem.mMediaDeviceOptional.orElse(null);
        if (mediaDevice != null && (id = mediaDevice.getId()) != null) {
            iHashCode = id.hashCode();
            return iHashCode;
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i < ((CopyOnWriteArrayList) this.mMediaItemList).size()) {
            return ((MediaItem) ((CopyOnWriteArrayList) this.mMediaItemList).get(i)).mMediaItemType;
        }
        ExifInterface$$ExternalSyntheticOutline0.m(i, "Incorrect position for item type: ", "MediaOutputAdapterBase");
        return 1;
    }

    public final boolean isCurrentlyConnected(MediaDevice mediaDevice) {
        String id = mediaDevice.getId();
        MediaSwitchingController mediaSwitchingController = this.mController;
        if (TextUtils.equals(id, mediaSwitchingController.mLocalMediaManager.getCurrentConnectedDevice().getId())) {
            return true;
        }
        return !mediaSwitchingController.hasGroupPlayback() && mediaDevice.isSelected();
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x030e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x033c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0391 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0231  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r25, int r26) {
        /*
            Method dump skipped, instruction units count: 1390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.dialog.MediaOutputAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(int i, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (i != 0) {
            if (i == 1) {
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.media_output_list_item_group_divider, viewGroup, false);
                viewInflate.getClass();
                context.getClass();
                return new MediaGroupDividerViewHolder(viewInflate, context);
            }
            if (i != 3) {
                throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Invalid view type: "));
            }
        }
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.media_output_list_item_device, viewGroup, false);
        viewInflate2.getClass();
        return new MediaDeviceViewHolder(viewInflate2, context);
    }

    public final void updateItems() {
        MediaSwitchingController mediaSwitchingController = this.mController;
        mediaSwitchingController.getClass();
        ArrayList arrayList = new ArrayList(mediaSwitchingController.mOutputMediaItemListProxy.getOutputMediaItemList());
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                break;
            }
            MediaItem mediaItem = (MediaItem) arrayList.get(i);
            if (mediaItem.mMediaItemType == 1) {
                arrayList.set(i, new MediaItem(null, mediaItem.mTitle, 1, false, false, true));
                break;
            }
            i++;
        }
        List list = mediaSwitchingController.mOutputMediaItemListProxy.getOutputMediaItemList().stream().filter(new MediaSwitchingController$$ExternalSyntheticLambda1(2)).toList();
        if (Boolean.TRUE.equals(mediaSwitchingController.mGroupSelectedItems) && mediaSwitchingController.hasGroupPlayback()) {
            arrayList.removeAll(list);
            if (mediaSwitchingController.mIsGroupListCollapsed) {
                arrayList.addFirst(new MediaItem(null, null, 3, false));
            } else {
                arrayList.addAll(0, list);
            }
            arrayList.addFirst(new MediaItem(null, mediaSwitchingController.mContext.getString(R.string.media_output_group_title_connected_speakers), 1, false, true, false));
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        ((CopyOnWriteArrayList) this.mMediaItemList).clear();
        ((CopyOnWriteArrayList) this.mMediaItemList).addAll(arrayList2);
        notifyDataSetChanged();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MediaDeviceViewHolder extends MediaOutputAdapterBase$MediaDeviceViewHolderBase {
        public static final /* synthetic */ int $r8$clinit = 0;
        public final float mActivePadding;
        public final Drawable mButtonRippleBackground;
        public final float mDisabledContentAlpha;
        public final View mDivider;
        public final Drawable mFixedVolumeContentBackground;
        public final ImageButton mGroupButton;
        public final float mInactivePadding;
        public final LinearLayout mItemLayout;
        public int mLatestUpdateVolume;
        public final ProgressBar mLoadingIndicator;
        public final LinearLayout mMainContent;
        public final ImageButton mOngoingSessionButton;
        public final Slider mSlider;
        public final ImageView mStatusIcon;
        public final TextView mSubTitleText;
        public final ImageView mTitleIcon;
        public final TextView mTitleText;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[MediaOutputAdapterBase$ConnectionState.values().length];
                try {
                    iArr[0] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public MediaDeviceViewHolder(View view, Context context) {
            super(MediaOutputAdapter.this, view, context);
            this.mMainContent = (LinearLayout) view.requireViewById(R.id.main_content);
            this.mItemLayout = (LinearLayout) view.requireViewById(R.id.item_layout);
            this.mTitleText = (TextView) view.requireViewById(R.id.title);
            this.mSubTitleText = (TextView) view.requireViewById(R.id.subtitle);
            this.mTitleIcon = (ImageView) view.requireViewById(R.id.title_icon);
            this.mLoadingIndicator = (ProgressBar) view.requireViewById(R.id.loading_indicator);
            this.mStatusIcon = (ImageView) view.requireViewById(R.id.status_icon);
            this.mGroupButton = (ImageButton) view.requireViewById(R.id.group_button);
            this.mDivider = view.requireViewById(R.id.divider);
            this.mOngoingSessionButton = (ImageButton) view.requireViewById(R.id.ongoing_session_button);
            this.mSlider = (Slider) view.requireViewById(R.id.volume_seekbar);
            this.mLatestUpdateVolume = -1;
            this.mInactivePadding = this.mContext.getResources().getDimension(R.dimen.media_output_item_content_vertical_margin);
            this.mActivePadding = this.mContext.getResources().getDimension(R.dimen.media_output_item_content_vertical_margin_active);
            this.mDisabledContentAlpha = this.mContext.getResources().getFloat(R.dimen.media_output_item_disabled_alpha);
            this.mButtonRippleBackground = AppCompatResources.getDrawable(R.drawable.media_output_dialog_item_button_ripple, this.mContext);
            this.mFixedVolumeContentBackground = AppCompatResources.getDrawable(R.drawable.media_output_dialog_item_fixed_volume_background, this.mContext);
        }

        public final void initSeekbar(Function1 function1, Function0 function0, Drawable drawable, boolean z, boolean z2, int i, int i2, ColorTheme colorTheme) {
            int i3 = colorTheme.sliderActiveColor;
            if (i2 == 0) {
                Log.e("MediaOutputAdapter", "Invalid maxVolume value");
                return;
            }
            Slider slider = this.mSlider;
            slider.setClickable(false);
            slider.setEnabled(z2);
            slider.valueFrom = 0.0f;
            slider.dirtyConfig = true;
            slider.postInvalidate();
            slider.valueTo = i2;
            slider.dirtyConfig = true;
            slider.postInvalidate();
            slider.setStepSize(1.0f);
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i3);
            if (!colorStateListValueOf.equals(slider.defaultThumbDrawable.drawableState.fillColor)) {
                slider.defaultThumbDrawable.setFillColor(colorStateListValueOf);
                slider.invalidate();
            }
            ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(i3);
            if (!colorStateListValueOf2.equals(slider.trackColorActive)) {
                slider.trackColorActive = colorStateListValueOf2;
                slider.activeTrackPaint.setColor(slider.getColorForState(colorStateListValueOf2));
                slider.invalidate();
            }
            ColorStateList colorStateListValueOf3 = ColorStateList.valueOf(colorTheme.sliderInactiveColor);
            if (!colorStateListValueOf3.equals(slider.trackColorInactive)) {
                slider.trackColorInactive = colorStateListValueOf3;
                slider.inactiveTrackPaint.setColor(slider.getColorForState(colorStateListValueOf3));
                slider.invalidate();
            }
            ColorStateList colorStateListValueOf4 = ColorStateList.valueOf(colorTheme.sliderActiveIconColor);
            if (colorStateListValueOf4 != slider.trackIconActiveColor) {
                slider.trackIconActiveColor = colorStateListValueOf4;
                slider.updateTrackIconActiveStart();
                slider.updateTrackIconActiveEnd();
                slider.invalidate();
            }
            ColorStateList colorStateListValueOf5 = ColorStateList.valueOf(colorTheme.sliderInactiveIconColor);
            if (colorStateListValueOf5 != slider.trackIconInactiveColor) {
                slider.trackIconInactiveColor = colorStateListValueOf5;
                slider.updateTrackIconInactiveStart();
                slider.updateTrackIconInactiveEnd();
                slider.invalidate();
            }
            Drawable drawable2 = AppCompatResources.getDrawable(z ? R.drawable.ic_mic_off : R.drawable.media_output_icon_volume_off, this.mContext);
            if (i == this.mLatestUpdateVolume) {
                this.mLatestUpdateVolume = -1;
            }
            MediaOutputAdapter mediaOutputAdapter = MediaOutputAdapter.this;
            if (!mediaOutputAdapter.mIsDragging && this.mLatestUpdateVolume == -1) {
                slider.setValue(i);
                Drawable drawable3 = i == 0 ? drawable2 : drawable;
                if (drawable3 != slider.trackIconInactiveEnd) {
                    slider.trackIconInactiveEnd = drawable3;
                    slider.trackIconInactiveEndMutated = false;
                    slider.updateTrackIconInactiveEnd();
                    slider.invalidate();
                }
                Drawable drawable4 = i == ((int) slider.valueTo) ? drawable : null;
                if (drawable4 != slider.trackIconActiveEnd) {
                    slider.trackIconActiveEnd = drawable4;
                    slider.trackIconActiveEndMutated = false;
                    slider.updateTrackIconActiveEnd();
                    slider.invalidate();
                }
                slider.setStateDescription(this.mContext.getString(R.string.media_output_dialog_volume_percentage, Integer.valueOf((int) ((slider.getValue() * 100) / slider.valueTo))));
            }
            slider.changeListeners.clear();
            MediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2 mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2 = new MediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2();
            mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2.this$0 = this;
            mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2.$deviceDrawable = drawable;
            mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2.$muteDrawable = drawable2;
            mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2.$currentVolume = i;
            mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2.$volumeChangeCallback = function1;
            VarHandle.storeStoreFence();
            slider.changeListeners.add(mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2);
            slider.touchListeners.clear();
            MediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$3 mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$3 = new MediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$3();
            mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$3.this$0 = mediaOutputAdapter;
            mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$3.$settleCallback = function0;
            VarHandle.storeStoreFence();
            slider.touchListeners.add(mediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$3);
        }

        public final void resetViewState() {
            this.mItemLayout.setVisibility(0);
            this.mGroupButton.setVisibility(8);
            this.mOngoingSessionButton.setVisibility(8);
            this.mStatusIcon.setVisibility(8);
            this.mLoadingIndicator.setVisibility(8);
            this.mDivider.setVisibility(8);
            this.mSubTitleText.setVisibility(8);
            this.mMainContent.setOnClickListener(null);
            this.mMainContent.setClickable(false);
        }

        public final void updateLayoutForSlider(boolean z) {
            int i = (int) (z ? this.mActivePadding : this.mInactivePadding);
            this.mMainContent.setPadding(0, i, 0, i);
            int i2 = z ? 0 : 8;
            Slider slider = this.mSlider;
            slider.setVisibility(i2);
            slider.setAlpha(z ? 1.0f : 0.0f);
        }

        public final void updateTitle(CharSequence charSequence, MediaOutputAdapterBase$ConnectionState mediaOutputAdapterBase$ConnectionState, ColorTheme colorTheme) {
            this.mTitleText.setText(charSequence);
            this.mTitleText.setTypeface(Typeface.create(mediaOutputAdapterBase$ConnectionState == MediaOutputAdapterBase$ConnectionState.CONNECTED ? "variable-title-medium-emphasized" : "variable-title-small", 0));
            this.mTitleText.setTextColor(colorTheme.titleColor);
            this.mTitleText.setAlpha(colorTheme.contentAlpha);
        }

        public static /* synthetic */ void getMDivider$annotations() {
        }

        public static /* synthetic */ void getMGroupButton$annotations() {
        }

        public static /* synthetic */ void getMItemLayout$annotations() {
        }

        public static /* synthetic */ void getMLoadingIndicator$annotations() {
        }

        public static /* synthetic */ void getMMainContent$annotations() {
        }

        public static /* synthetic */ void getMOngoingSessionButton$annotations() {
        }

        public static /* synthetic */ void getMSlider$annotations() {
        }

        public static /* synthetic */ void getMStatusIcon$annotations() {
        }

        public static /* synthetic */ void getMSubTitleText$annotations() {
        }

        public static /* synthetic */ void getMTitleIcon$annotations() {
        }

        public static /* synthetic */ void getMTitleText$annotations() {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MediaGroupDividerViewHolder extends RecyclerView.ViewHolder {
        public final Context mContext;
        public final ViewGroup mExpandButton;
        public final ImageView mExpandButtonIcon;
        public final ViewGroup mItemLayout;
        public final TextView mTitleText;
        public final View mTopSeparator;

        public MediaGroupDividerViewHolder(View view, Context context) {
            super(view);
            this.mContext = context;
            this.mItemLayout = (ViewGroup) view.requireViewById(R.id.item_layout);
            this.mTopSeparator = view.requireViewById(R.id.top_separator);
            this.mTitleText = (TextView) view.requireViewById(R.id.title);
            this.mExpandButton = (ViewGroup) view.requireViewById(R.id.expand_button);
            this.mExpandButtonIcon = (ImageView) view.requireViewById(R.id.expand_button_icon);
        }

        public static /* synthetic */ void getMExpandButton$annotations() {
        }
    }
}
