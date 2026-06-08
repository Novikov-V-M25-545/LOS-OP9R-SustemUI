package com.android.systemui.statusbar.notification.promoted;

import android.R;
import android.app.Notification;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.NotificationHeaderView;
import android.view.NotificationTopLineView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Chronometer;
import android.widget.DateTimeView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.android.internal.widget.BigPictureNotificationImageView;
import com.android.internal.widget.CachingIconView;
import com.android.internal.widget.ImageFloatingTextView;
import com.android.internal.widget.NotificationExpandButton;
import com.android.internal.widget.NotificationProgressBar;
import com.android.internal.widget.NotificationProgressDrawable;
import com.android.internal.widget.NotificationProgressModel;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel$NotifIcon$AppIcon;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel$NotifIcon$SmallIcon;
import com.android.systemui.statusbar.notification.row.LazyImage;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AODPromotedNotificationViewUpdater {
    public final FrameLayout actionsContainer;
    public final ImageView alertedIcon;
    public final View alternateExpandTarget;
    public final TextView appNameDivider;
    public final TextView appNameText;
    public final BigPictureNotificationImageView bigPicture;
    public final ImageFloatingTextView bigText;
    public Chronometer chronometer;
    public ViewStub chronometerStub;
    public final View closeButton;
    public final CachingIconView conversationIcon;
    public final View conversationIconBadge;
    public final TextView conversationText;
    public final int defaultLargeIconSizePx;
    public final Typeface defaultTypeface;
    public final NotificationExpandButton expandButton;
    public final NotificationHeaderView header;
    public final TextView headerText;
    public final TextView headerTextDivider;
    public final TextView headerTextSecondary;
    public final TextView headerTextSecondaryDivider;
    public final CachingIconView icon;
    public final ImageView leftIcon;
    public final View mainColumn;
    public final int marginPx;
    public final NotificationProgressBar newProgressBar;
    public final CachingIconView notificationProgressEndIcon;
    public final CachingIconView notificationProgressStartIcon;
    public ProgressBar oldProgressBar;
    public ViewStub oldProgressBarStub;
    public final ImageView profileBadge;
    public final float progressStyleProgressAheadThickness;
    public final float progressStyleProgressThickness;
    public final ImageView rightIcon;
    public SmallIconSavedState smallIconSavedState;
    public final ImageFloatingTextView text;
    public final DateTimeView time;
    public final TextView timeDivider;
    public final TextView title;
    public final NotificationTopLineView topLine;
    public final TextView verificationDivider;
    public final ImageView verificationIcon;
    public final TextView verificationText;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SmallIconSavedState {
        public Drawable background;
        public Rect padding;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SmallIconSavedState)) {
                return false;
            }
            SmallIconSavedState smallIconSavedState = (SmallIconSavedState) obj;
            return Intrinsics.areEqual(this.background, smallIconSavedState.background) && Intrinsics.areEqual(this.padding, smallIconSavedState.padding);
        }

        public final int hashCode() {
            Drawable drawable = this.background;
            return this.padding.hashCode() + ((drawable == null ? 0 : drawable.hashCode()) * 31);
        }

        public final String toString() {
            return "SmallIconSavedState(background=" + this.background + ", padding=" + this.padding + ")";
        }
    }

    public AODPromotedNotificationViewUpdater(View view) {
        Typeface typefaceCreate;
        Drawable drawable;
        Drawable drawableMutate;
        this.alertedIcon = (ImageView) view.findViewById(R.id.aerr_wait);
        this.alternateExpandTarget = view.findViewById(R.id.allowNullAction);
        this.appNameDivider = (TextView) view.findViewById(R.id.animator);
        this.appNameText = (TextView) view.findViewById(R.id.anyRtl);
        this.bigPicture = view.findViewById(R.id.behind);
        this.bigText = view.findViewById(R.id.bevel);
        this.closeButton = view.findViewById(R.id.clip_vertical);
        this.conversationIconBadge = view.findViewById(R.id.conversation_header);
        this.conversationIcon = view.findViewById(R.id.conversation_face_pile_top);
        this.conversationText = (TextView) view.findViewById(R.id.title);
        this.expandButton = view.findViewById(R.id.expandChallengeHandle);
        this.headerText = (TextView) view.findViewById(R.id.hard_keyboard_section);
        this.headerTextDivider = (TextView) view.findViewById(R.id.hard_keyboard_switch);
        this.headerTextSecondary = (TextView) view.findViewById(R.id.hardware);
        this.headerTextSecondaryDivider = (TextView) view.findViewById(R.id.hdpi);
        this.icon = view.findViewById(R.id.icon);
        this.leftIcon = (ImageView) view.findViewById(R.id.layoutDirection);
        this.mainColumn = view.findViewById(R.id.notification_progress_end_icon);
        this.notificationProgressEndIcon = view.findViewById(R.id.off);
        this.notificationProgressStartIcon = view.findViewById(R.id.ok);
        this.profileBadge = (ImageView) view.findViewById(R.id.progress_percent);
        this.rightIcon = (ImageView) view.findViewById(R.id.rtl);
        this.text = view.findViewById(R.id.textCapCharacters);
        this.time = view.findViewById(R.id.timePickerLayout);
        this.timeDivider = (TextView) view.findViewById(R.id.time_layout);
        this.title = (TextView) view.findViewById(R.id.title);
        this.header = view.findViewById(R.id.notification_material_reply_text_3);
        this.topLine = view.findViewById(R.id.old_app_action);
        this.actionsContainer = (FrameLayout) view.findViewById(R.id.action_mode_bar);
        this.verificationDivider = (TextView) view.findViewById(R.id.verifier);
        this.verificationIcon = (ImageView) view.findViewById(R.id.vertical);
        this.verificationText = (TextView) view.findViewById(R.id.vertical_double_arrow);
        View viewFindViewById = view.findViewById(R.id.progress);
        this.oldProgressBarStub = viewFindViewById instanceof ViewStub ? (ViewStub) viewFindViewById : null;
        NotificationProgressBar notificationProgressBarFindViewById = view.findViewById(R.id.progress);
        this.newProgressBar = notificationProgressBarFindViewById instanceof NotificationProgressBar ? notificationProgressBarFindViewById : null;
        this.defaultLargeIconSizePx = view.getContext().getResources().getDimensionPixelSize(R.dimen.preference_breadcrumb_paddingLeft);
        view.getContext();
        try {
            typefaceCreate = Typeface.create("variable-body-medium", 0);
        } catch (Throwable unused) {
            Log.wtf("AODPromotedNotification", "Font is not found for Promoted Notifications");
            typefaceCreate = null;
        }
        this.defaultTypeface = typefaceCreate;
        this.marginPx = view.getContext().getResources().getDimensionPixelSize(R.dimen.notification_badge_size);
        this.progressStyleProgressThickness = view.getContext().getResources().getDimension(com.android.wm.shell.R.dimen.notification_aod_progress_style_progress_thickness);
        this.progressStyleProgressAheadThickness = view.getContext().getResources().getDimension(com.android.wm.shell.R.dimen.notification_aod_progress_style_ahead_progress_thickness);
        View viewFindViewById2 = view.findViewById(R.id.chooser_row);
        if (viewFindViewById2 instanceof ViewStub) {
            this.chronometerStub = (ViewStub) viewFindViewById2;
        } else if (viewFindViewById2 instanceof Chronometer) {
            this.chronometer = (Chronometer) viewFindViewById2;
        }
        View view2 = this.alternateExpandTarget;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        BigPictureNotificationImageView bigPictureNotificationImageView = this.bigPicture;
        if (bigPictureNotificationImageView != null) {
            bigPictureNotificationImageView.setVisibility(8);
        }
        View view3 = this.closeButton;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.conversationIconBadge;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        NotificationExpandButton notificationExpandButton = this.expandButton;
        if (notificationExpandButton != null) {
            notificationExpandButton.setVisibility(8);
        }
        ImageView imageView = this.leftIcon;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        CachingIconView cachingIconView = this.notificationProgressEndIcon;
        if (cachingIconView != null) {
            cachingIconView.setVisibility(8);
        }
        CachingIconView cachingIconView2 = this.notificationProgressStartIcon;
        if (cachingIconView2 != null) {
            cachingIconView2.setVisibility(8);
        }
        ImageView imageView2 = this.alertedIcon;
        if (imageView2 != null && (drawable = imageView2.getDrawable()) != null && (drawableMutate = drawable.mutate()) != null) {
            drawableMutate.setColorFilter(AodPromotedNotificationColor.SecondaryText.getColorInt(), PorterDuff.Mode.SRC_IN);
        }
        TextView textView = this.appNameDivider;
        AodPromotedNotificationColor aodPromotedNotificationColor = AodPromotedNotificationColor.SecondaryText;
        setTextViewColor(textView, aodPromotedNotificationColor);
        setTextViewColor(this.headerTextDivider, aodPromotedNotificationColor);
        setTextViewColor(this.headerTextSecondaryDivider, aodPromotedNotificationColor);
        setTextViewColor(this.timeDivider, aodPromotedNotificationColor);
        setTextViewColor(this.verificationDivider, aodPromotedNotificationColor);
        adjustTextViewFont(this.appNameDivider);
        adjustTextViewFont(this.appNameText);
        adjustTextViewFont(this.bigText);
        adjustTextViewFont(this.conversationText);
        adjustTextViewFont(this.headerText);
        adjustTextViewFont(this.headerTextDivider);
        adjustTextViewFont(this.headerTextSecondary);
        adjustTextViewFont(this.headerTextSecondaryDivider);
        adjustTextViewFont(this.text);
        adjustTextViewFont(this.title);
        adjustTextViewFont(this.verificationDivider);
        adjustTextViewFont(this.verificationText);
        adjustTextViewFont(this.time);
        adjustTextViewFont(this.timeDivider);
        View view5 = this.mainColumn;
        ViewGroup.LayoutParams layoutParams = view5 != null ? view5.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = Notification.Builder.getContentMarginTop(view.getContext(), R.dimen.notification_2025_min_height);
        }
    }

    public static void setTextViewColor(TextView textView, AodPromotedNotificationColor aodPromotedNotificationColor) {
        if (textView != null) {
            textView.setTextColor(aodPromotedNotificationColor.getColorInt());
        }
    }

    public static void updateText(ImageFloatingTextView imageFloatingTextView, PromotedNotificationContentModel promotedNotificationContentModel) {
        if (imageFloatingTextView != null) {
            LazyImage lazyImage = promotedNotificationContentModel.skeletonLargeIcon;
            imageFloatingTextView.setHasImage(!(lazyImage == null || lazyImage.getDrawable() == null));
        }
        if (imageFloatingTextView != null) {
            imageFloatingTextView.setNumIndentLines(promotedNotificationContentModel.title == null ? 1 : 0);
        }
        updateTextView$default(imageFloatingTextView, promotedNotificationContentModel.text);
    }

    public static void updateTextView(TextView textView, CharSequence charSequence, AodPromotedNotificationColor aodPromotedNotificationColor) {
        String string;
        if (textView == null) {
            return;
        }
        setTextViewColor(textView, aodPromotedNotificationColor);
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        textView.setText(string);
        textView.setVisibility((charSequence == null || charSequence.length() == 0) ? 8 : 0);
    }

    public static /* synthetic */ void updateTextView$default(TextView textView, CharSequence charSequence) {
        updateTextView(textView, charSequence, AodPromotedNotificationColor.SecondaryText);
    }

    public final void adjustTextViewFont(TextView textView) {
        if (textView != null) {
            textView.setTypeface(this.defaultTypeface, 0);
        }
    }

    public final void update(PromotedNotificationContentModel promotedNotificationContentModel, boolean z) {
        NotificationProgressModel notificationProgressModel;
        switch (promotedNotificationContentModel.style.ordinal()) {
            case 0:
                updateBase(promotedNotificationContentModel, false, this.text);
                break;
            case 1:
                updateBase(promotedNotificationContentModel, true, this.text);
                break;
            case 2:
                updateBase(promotedNotificationContentModel, false, this.text);
                break;
            case 3:
                updateBase(promotedNotificationContentModel, false, this.bigText);
                break;
            case 4:
                updateCallStyle(promotedNotificationContentModel, false);
                break;
            case 5:
                updateCallStyle(promotedNotificationContentModel, true);
                break;
            case 6:
                updateBase(promotedNotificationContentModel, false, this.text);
                NotificationProgressBar notificationProgressBar = this.newProgressBar;
                if (notificationProgressBar != null) {
                    NotificationProgressDrawable notificationProgressDrawableMutate = notificationProgressBar.getNotificationProgressDrawable().mutate();
                    NotificationProgressDrawable notificationProgressDrawable = notificationProgressDrawableMutate instanceof NotificationProgressDrawable ? notificationProgressDrawableMutate : null;
                    if (notificationProgressDrawable != null) {
                        notificationProgressDrawable.setSegmentHeight(this.progressStyleProgressThickness);
                    }
                    Drawable drawableMutate = notificationProgressBar.getNotificationProgressDrawable().mutate();
                    NotificationProgressDrawable notificationProgressDrawable2 = drawableMutate instanceof NotificationProgressDrawable ? (NotificationProgressDrawable) drawableMutate : null;
                    if (notificationProgressDrawable2 != null) {
                        notificationProgressDrawable2.setFadedSegmentHeight(this.progressStyleProgressAheadThickness);
                    }
                    NotificationProgressModel notificationProgressModel2 = promotedNotificationContentModel.newProgress;
                    if (notificationProgressModel2 == null || notificationProgressModel2.isIndeterminate()) {
                        notificationProgressBar.setVisibility(8);
                    } else {
                        NotificationProgressModel notificationProgressModel3 = promotedNotificationContentModel.newProgress;
                        if (notificationProgressModel3.isIndeterminate()) {
                            notificationProgressModel = new NotificationProgressModel(AodPromotedNotificationColor.SecondaryText.getColorInt());
                        } else {
                            Notification.ProgressStyle.Segment segment = new Notification.ProgressStyle.Segment(notificationProgressModel3.getProgressMax());
                            Notification.ProgressStyle.Segment segment2 = new Notification.ProgressStyle.Segment(segment.getLength());
                            segment2.setId(segment.getId());
                            segment2.setColor(AodPromotedNotificationColor.SecondaryText.getColorInt());
                            List listSingletonList = Collections.singletonList(segment2);
                            List<Notification.ProgressStyle.Point> points = notificationProgressModel3.getPoints();
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(points, 10));
                            for (Notification.ProgressStyle.Point point : points) {
                                point.getClass();
                                Notification.ProgressStyle.Point point2 = new Notification.ProgressStyle.Point(point.getPosition());
                                point2.setId(point.getId());
                                point2.setColor(AodPromotedNotificationColor.SecondaryText.getColorInt());
                                arrayList.add(point2);
                            }
                            notificationProgressModel = new NotificationProgressModel(listSingletonList, CollectionsKt.toList(arrayList), notificationProgressModel3.getProgress(), true, AodPromotedNotificationColor.SecondaryText.getColorInt());
                        }
                        notificationProgressBar.setProgressModel(notificationProgressModel.toBundle());
                        notificationProgressBar.setVisibility(0);
                    }
                }
                break;
            case 7:
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        ImageView imageView = this.alertedIcon;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateBase(com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel r12, boolean r13, com.android.internal.widget.ImageFloatingTextView r14) {
        /*
            Method dump skipped, instruction units count: 490
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.promoted.AODPromotedNotificationViewUpdater.updateBase(com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel, boolean, com.android.internal.widget.ImageFloatingTextView):void");
    }

    public final void updateCallStyle(PromotedNotificationContentModel promotedNotificationContentModel, boolean z) {
        TextView textView = this.appNameText;
        CharSequence charSequence = promotedNotificationContentModel.appName;
        if (charSequence == null || z) {
            charSequence = null;
        }
        updateTextView$default(textView, charSequence);
        updateTimeAndChronometer(promotedNotificationContentModel);
        updateProfileBadge(promotedNotificationContentModel);
        ImageView imageView = this.verificationIcon;
        LazyImage lazyImage = promotedNotificationContentModel.verificationIcon;
        Drawable drawable = lazyImage != null ? lazyImage.getDrawable() : null;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
            imageView.setVisibility(drawable != null ? 0 : 8);
        }
        updateTextView$default(this.verificationText, promotedNotificationContentModel.verificationText);
        boolean z2 = (promotedNotificationContentModel.appName == null || z) ? false : true;
        boolean z3 = promotedNotificationContentModel.time != null;
        boolean z4 = ((lazyImage == null || lazyImage.getDrawable() == null) && promotedNotificationContentModel.verificationText == null) ? false : true;
        boolean z5 = z2 || z3;
        boolean z6 = z2 && z3;
        boolean z7 = z5 && z4;
        TextView textView2 = this.appNameDivider;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.timeDivider;
        if (textView3 != null) {
            textView3.setVisibility(z6 ? 0 : 8);
        }
        TextView textView4 = this.verificationDivider;
        if (textView4 != null) {
            textView4.setVisibility(z7 ? 0 : 8);
        }
        updateNotifIcon(this.conversationIcon, promotedNotificationContentModel.skeletonNotifIcon, promotedNotificationContentModel.iconLevel);
        CachingIconView cachingIconView = this.conversationIcon;
        ViewGroup.LayoutParams layoutParams = cachingIconView != null ? cachingIconView.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = this.marginPx;
            CachingIconView cachingIconView2 = this.conversationIcon;
            if (cachingIconView2 != null) {
                cachingIconView2.setLayoutParams(marginLayoutParams);
            }
        }
        updateTextView(this.conversationText, promotedNotificationContentModel.title, AodPromotedNotificationColor.PrimaryText);
        updateText(this.text, promotedNotificationContentModel);
    }

    public final void updateNotifIcon(CachingIconView cachingIconView, PromotedNotificationContentModel.When when, int i) {
        if (cachingIconView == null) {
            return;
        }
        if (when instanceof PromotedNotificationContentModel$NotifIcon$SmallIcon) {
            SmallIconSavedState smallIconSavedState = this.smallIconSavedState;
            if (smallIconSavedState != null) {
                cachingIconView.setBackground(smallIconSavedState.background);
                Rect rect = smallIconSavedState.padding;
                cachingIconView.setPadding(rect.left, rect.top, rect.right, rect.bottom);
                this.smallIconSavedState = null;
            }
            Drawable drawable = ((PromotedNotificationContentModel$NotifIcon$SmallIcon) when).imageModel.getDrawable();
            cachingIconView.setImageDrawable(drawable);
            cachingIconView.setVisibility(drawable != null ? 0 : 8);
            cachingIconView.setImageLevel(i);
            cachingIconView.setBackgroundColor(AodPromotedNotificationColor.Background.getColorInt());
            cachingIconView.setOriginalIconColor(AodPromotedNotificationColor.PrimaryText.getColorInt());
            return;
        }
        if (!(when instanceof PromotedNotificationContentModel$NotifIcon$AppIcon)) {
            cachingIconView.setVisibility(8);
            return;
        }
        if (this.smallIconSavedState == null) {
            Drawable background = cachingIconView.getBackground();
            Rect rect2 = new Rect(cachingIconView.getPaddingLeft(), cachingIconView.getPaddingTop(), cachingIconView.getPaddingRight(), cachingIconView.getPaddingBottom());
            SmallIconSavedState smallIconSavedState2 = new SmallIconSavedState();
            smallIconSavedState2.background = background;
            smallIconSavedState2.padding = rect2;
            VarHandle.storeStoreFence();
            this.smallIconSavedState = smallIconSavedState2;
        }
        cachingIconView.setBackground((Drawable) null);
        cachingIconView.setPadding(0, 0, 0, 0);
        Drawable drawable2 = ((PromotedNotificationContentModel$NotifIcon$AppIcon) when).drawable;
        cachingIconView.setImageDrawable(drawable2);
        cachingIconView.setVisibility(drawable2 != null ? 0 : 8);
    }

    public final void updateProfileBadge(PromotedNotificationContentModel promotedNotificationContentModel) {
        Bitmap bitmap = promotedNotificationContentModel.profileBadgeBitmap;
        if (bitmap != null) {
            ImageView imageView = this.profileBadge;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
            ImageView imageView2 = this.profileBadge;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            ImageView imageView3 = this.profileBadge;
            if (imageView3 != null) {
                imageView3.setColorFilter(AodPromotedNotificationColor.PrimaryText.getColorInt(), PorterDuff.Mode.SRC_IN);
            }
        }
    }

    public final void updateTimeAndChronometer(PromotedNotificationContentModel promotedNotificationContentModel) {
        DateTimeView dateTimeView;
        DateTimeView dateTimeView2 = this.time;
        AodPromotedNotificationColor aodPromotedNotificationColor = AodPromotedNotificationColor.SecondaryText;
        setTextViewColor(dateTimeView2, aodPromotedNotificationColor);
        setTextViewColor(this.chronometer, aodPromotedNotificationColor);
        PromotedNotificationContentModel.When when = promotedNotificationContentModel.time;
        if ((when instanceof PromotedNotificationContentModel.When.Time) && (dateTimeView = this.time) != null) {
            dateTimeView.setTime(((PromotedNotificationContentModel.When.Time) when).currentTimeMillis);
        }
        boolean z = when instanceof PromotedNotificationContentModel.When.Chronometer;
        if (z) {
            if (this.chronometer == null) {
                ViewStub viewStub = this.chronometerStub;
                Chronometer chronometer = (Chronometer) (viewStub != null ? viewStub.inflate() : null);
                this.chronometer = chronometer;
                this.chronometerStub = null;
                if (chronometer != null) {
                    String fontFeatureSettings = chronometer.getFontFeatureSettings();
                    chronometer.setFontFeatureSettings((fontFeatureSettings != null ? fontFeatureSettings.concat(",") : "").concat("tnum"));
                }
            }
            Chronometer chronometer2 = this.chronometer;
            if (chronometer2 != null) {
                chronometer2.setBase(((PromotedNotificationContentModel.When.Chronometer) when).elapsedRealtimeMillis);
            }
            Chronometer chronometer3 = this.chronometer;
            if (chronometer3 != null) {
                chronometer3.setCountDown(((PromotedNotificationContentModel.When.Chronometer) when).isCountDown);
            }
            Chronometer chronometer4 = this.chronometer;
            if (chronometer4 != null) {
                chronometer4.setStarted(true);
            }
        } else {
            Chronometer chronometer5 = this.chronometer;
            if (chronometer5 != null) {
                chronometer5.stop();
            }
        }
        DateTimeView dateTimeView3 = this.time;
        if (dateTimeView3 != null) {
            dateTimeView3.setVisibility(when instanceof PromotedNotificationContentModel.When.Time ? 0 : 8);
        }
        Chronometer chronometer6 = this.chronometer;
        if (chronometer6 != null) {
            chronometer6.setVisibility(z ? 0 : 8);
        }
    }
}
