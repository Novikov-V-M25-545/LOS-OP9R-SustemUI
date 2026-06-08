package com.android.systemui.people;

import android.app.people.ConversationStatus;
import android.app.people.PeopleSpaceTile;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.IconDrawableFactory;
import android.util.Log;
import android.util.Pair;
import android.util.SizeF;
import android.view.ContextThemeWrapper;
import android.view.animation.Interpolator;
import android.widget.RemoteViews;
import android.widget.TextView;
import androidx.core.graphics.drawable.RoundedBitmapDrawable21;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import androidx.core.math.MathUtils;
import com.android.launcher3.icons.FastBitmapDrawable;
import com.android.settingslib.Utils;
import com.android.systemui.people.widget.PeopleTileKey;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PeopleTileViewHelper {
    public int mAppWidgetId;
    public Context mContext;
    public float mDensity;
    public int mHeight;
    public NumberFormat mIntegerFormat;
    public boolean mIsLeftToRight;
    public PeopleTileKey mKey;
    public int mLayoutSize;
    public Locale mLocale;
    public int mMediumVerticalPadding;
    public PeopleSpaceTile mTile;
    public int mWidth;
    public static final Pattern DOUBLE_EXCLAMATION_PATTERN = Pattern.compile("[!][!]+");
    public static final Pattern DOUBLE_QUESTION_PATTERN = Pattern.compile("[?][?]+");
    public static final Pattern ANY_DOUBLE_MARK_PATTERN = Pattern.compile("[!?][!?]+");
    public static final Pattern MIXED_MARK_PATTERN = Pattern.compile("![?].*|.*[?]!");

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RemoteViewsAndSizes {
        public int mAvatarSize;
        public RemoteViews mRemoteViews;
    }

    public static RemoteViews createRemoteViews(Context context, PeopleSpaceTile peopleSpaceTile, int i, Bundle bundle, PeopleTileKey peopleTileKey) {
        float f = context.getResources().getDisplayMetrics().density;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("appWidgetSizes");
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            int dimension = (int) (context.getResources().getDimension(R.dimen.default_width) / f);
            int dimension2 = (int) (context.getResources().getDimension(R.dimen.default_height) / f);
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(new SizeF(bundle.getInt("appWidgetMinWidth", dimension), bundle.getInt("appWidgetMaxHeight", dimension2)));
            arrayList.add(new SizeF(bundle.getInt("appWidgetMaxWidth", dimension), bundle.getInt("appWidgetMinHeight", dimension2)));
            parcelableArrayList = arrayList;
        }
        Stream streamDistinct = parcelableArrayList.stream().distinct();
        Function functionIdentity = Function.identity();
        PeopleTileViewHelper$$ExternalSyntheticLambda0 peopleTileViewHelper$$ExternalSyntheticLambda0 = new PeopleTileViewHelper$$ExternalSyntheticLambda0();
        peopleTileViewHelper$$ExternalSyntheticLambda0.f$0 = context;
        peopleTileViewHelper$$ExternalSyntheticLambda0.f$1 = peopleSpaceTile;
        peopleTileViewHelper$$ExternalSyntheticLambda0.f$2 = i;
        peopleTileViewHelper$$ExternalSyntheticLambda0.f$3 = peopleTileKey;
        VarHandle.storeStoreFence();
        return new RemoteViews((Map<SizeF, RemoteViews>) streamDistinct.collect(Collectors.toMap(functionIdentity, peopleTileViewHelper$$ExternalSyntheticLambda0)));
    }

    public static Bitmap getPersonIconBitmap(Context context, int i, boolean z, Icon icon, String str, int i2, boolean z2, boolean z3) {
        Drawable defaultActivityIcon;
        if (icon == null) {
            Drawable drawableMutate = context.getDrawable(R.drawable.ic_avatar_with_badge).mutate();
            Interpolator interpolator = FastBitmapDrawable.ACCEL;
            drawableMutate.setColorFilter(FastBitmapDrawable.Companion.getDisabledColorFilter(1.0f));
            return PeopleSpaceUtils.convertDrawableToBitmap(drawableMutate);
        }
        PackageManager packageManager = context.getPackageManager();
        IconDrawableFactory.newInstance(context, false);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, android.R.style.Theme.DeviceDefault.DayNight);
        float f = i;
        int i3 = (int) (contextThemeWrapper.getResources().getDisplayMetrics().density * f);
        float f2 = contextThemeWrapper.getResources().getDisplayMetrics().density;
        float f3 = f * f2;
        int color = contextThemeWrapper.getColor(R.color.important_conversation);
        int defaultColor = Utils.getColorAttr(android.R.^attr-private.colorAccentPrimaryVariant, contextThemeWrapper).getDefaultColor();
        RoundedBitmapDrawable21 roundedBitmapDrawable21Create = RoundedBitmapDrawableFactory.create(context.getResources(), icon.getBitmap());
        try {
            defaultActivityIcon = Utils.getBadgedIcon(contextThemeWrapper, packageManager.getApplicationInfoAsUser(str, 128, i2));
        } catch (PackageManager.NameNotFoundException unused) {
            defaultActivityIcon = packageManager.getDefaultActivityIcon();
        }
        PeopleStoryIconFactory$PeopleStoryIconDrawable peopleStoryIconFactory$PeopleStoryIconDrawable = new PeopleStoryIconFactory$PeopleStoryIconDrawable();
        roundedBitmapDrawable21Create.mIsCircular = true;
        roundedBitmapDrawable21Create.mApplyGravity = true;
        roundedBitmapDrawable21Create.mCornerRadius = Math.min(roundedBitmapDrawable21Create.mBitmapHeight, roundedBitmapDrawable21Create.mBitmapWidth) / 2;
        roundedBitmapDrawable21Create.mPaint.setShader(roundedBitmapDrawable21Create.mBitmapShader);
        roundedBitmapDrawable21Create.invalidateSelf();
        peopleStoryIconFactory$PeopleStoryIconDrawable.mAvatar = roundedBitmapDrawable21Create;
        peopleStoryIconFactory$PeopleStoryIconDrawable.mBadgeIcon = defaultActivityIcon;
        peopleStoryIconFactory$PeopleStoryIconDrawable.mIconSize = i3;
        peopleStoryIconFactory$PeopleStoryIconDrawable.mShowImportantRing = z2;
        Paint paint = new Paint();
        peopleStoryIconFactory$PeopleStoryIconDrawable.mPriorityRingPaint = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(color);
        peopleStoryIconFactory$PeopleStoryIconDrawable.mShowStoryRing = z;
        Paint paint2 = new Paint();
        peopleStoryIconFactory$PeopleStoryIconDrawable.mStoryPaint = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(defaultColor);
        peopleStoryIconFactory$PeopleStoryIconDrawable.mFullIconSize = f3;
        peopleStoryIconFactory$PeopleStoryIconDrawable.mDensity = f2;
        if (z3) {
            Interpolator interpolator2 = FastBitmapDrawable.ACCEL;
            peopleStoryIconFactory$PeopleStoryIconDrawable.setColorFilter(FastBitmapDrawable.Companion.getDisabledColorFilter(1.0f));
        }
        return PeopleSpaceUtils.convertDrawableToBitmap(peopleStoryIconFactory$PeopleStoryIconDrawable);
    }

    public static boolean isDndBlockingTileData(PeopleSpaceTile peopleSpaceTile) {
        if (peopleSpaceTile == null) {
            return false;
        }
        int notificationPolicyState = peopleSpaceTile.getNotificationPolicyState();
        if ((notificationPolicyState & 1) != 0) {
            return false;
        }
        if ((notificationPolicyState & 4) != 0 && peopleSpaceTile.isImportantConversation()) {
            return false;
        }
        if ((notificationPolicyState & 8) != 0 && peopleSpaceTile.getContactAffinity() == 1.0f) {
            return false;
        }
        if ((notificationPolicyState & 16) == 0 || !(peopleSpaceTile.getContactAffinity() == 0.5f || peopleSpaceTile.getContactAffinity() == 1.0f)) {
            return !peopleSpaceTile.canBypassDnd();
        }
        return false;
    }

    public static void setEmojiBackground(RemoteViews remoteViews, CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            remoteViews.setViewVisibility(R.id.emojis, 8);
            return;
        }
        remoteViews.setTextViewText(R.id.emoji1, charSequence);
        remoteViews.setTextViewText(R.id.emoji2, charSequence);
        remoteViews.setTextViewText(R.id.emoji3, charSequence);
        remoteViews.setViewVisibility(R.id.emojis, 0);
    }

    public static void setPunctuationBackground(RemoteViews remoteViews, CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            remoteViews.setViewVisibility(R.id.punctuations, 8);
            return;
        }
        remoteViews.setTextViewText(R.id.punctuation1, charSequence);
        remoteViews.setTextViewText(R.id.punctuation2, charSequence);
        remoteViews.setTextViewText(R.id.punctuation3, charSequence);
        remoteViews.setTextViewText(R.id.punctuation4, charSequence);
        remoteViews.setTextViewText(R.id.punctuation5, charSequence);
        remoteViews.setTextViewText(R.id.punctuation6, charSequence);
        remoteViews.setViewVisibility(R.id.punctuations, 0);
    }

    public final RemoteViewsAndSizes createDndRemoteViews() {
        int i;
        StaticLayout staticLayoutBuild;
        int maxAvatarSize;
        TextView textView;
        int i2 = this.mWidth;
        int i3 = this.mHeight;
        float f = this.mDensity;
        String packageName = this.mContext.getPackageName();
        int i4 = this.mLayoutSize;
        RemoteViews remoteViews = new RemoteViews(packageName, i4 != 1 ? i4 != 2 ? i3 >= getSizeInDp(R.dimen.required_height_for_medium) ? R.layout.people_tile_small : R.layout.people_tile_small_horizontal : R.layout.people_tile_with_suppression_detail_content_vertical : R.layout.people_tile_with_suppression_detail_content_horizontal);
        int sizeInDp = getSizeInDp(R.dimen.avatar_size_for_medium_empty);
        int sizeInDp2 = getSizeInDp(R.dimen.max_people_avatar_size);
        String string = this.mContext.getString(R.string.paused_by_dnd);
        remoteViews.setTextViewText(R.id.text_content, string);
        int i5 = i4 == 2 ? R.dimen.content_text_size_for_large : R.dimen.content_text_size_for_medium;
        remoteViews.setTextViewTextSize(R.id.text_content, 0, this.mContext.getResources().getDimension(i5));
        int lineHeightFromResource = getLineHeightFromResource(i5);
        if (i4 == 1) {
            remoteViews.setInt(R.id.text_content, "setMaxLines", (i3 - 16) / lineHeightFromResource);
        } else {
            int i6 = (int) (16 * f);
            int i7 = (int) (14 * f);
            int sizeInDp3 = getSizeInDp(i4 == 0 ? R.dimen.regular_predefined_icon : R.dimen.largest_predefined_icon);
            int i8 = (i3 - 32) - sizeInDp3;
            int i9 = i2 - 32;
            int sizeInDp4 = getSizeInDp(R.dimen.padding_between_suppressed_layout_items) * 2;
            int i10 = (i8 - sizeInDp) - sizeInDp4;
            try {
                textView = new TextView(this.mContext);
                textView.setTextSize(0, this.mContext.getResources().getDimension(i5));
                textView.setTextAppearance(android.R.style.TextAppearance.DeviceDefault);
                i = i6;
            } catch (Exception e) {
                e = e;
                i = i6;
            }
            try {
                staticLayoutBuild = StaticLayout.Builder.obtain(string, 0, string.length(), textView.getPaint(), (int) (i9 * f)).setBreakStrategy(0).build();
            } catch (Exception e2) {
                e = e2;
                Log.e("PeopleTileView", "Could not create static layout: " + e);
                staticLayoutBuild = null;
            }
            int height = staticLayoutBuild == null ? Integer.MAX_VALUE : (int) (staticLayoutBuild.getHeight() / f);
            if (height > i10 || i4 != 2) {
                if (i4 != 0) {
                    remoteViews = new RemoteViews(this.mContext.getPackageName(), R.layout.people_tile_small);
                }
                maxAvatarSize = getMaxAvatarSize(remoteViews);
                remoteViews.setViewVisibility(R.id.messages_count, 8);
                remoteViews.setViewVisibility(R.id.name, 8);
                remoteViews.setContentDescription(R.id.predefined_icon, string);
            } else {
                remoteViews.setViewVisibility(R.id.text_content, 0);
                remoteViews.setInt(R.id.text_content, "setMaxLines", i10 / lineHeightFromResource);
                remoteViews.setContentDescription(R.id.predefined_icon, null);
                maxAvatarSize = MathUtils.clamp(Math.min(i9, (i8 - height) - sizeInDp4), (int) (10.0f * f), sizeInDp2);
                remoteViews.setViewPadding(android.R.id.background, i, i7, i, i);
                float f2 = sizeInDp3;
                remoteViews.setViewLayoutWidth(R.id.predefined_icon, f2, 1);
                remoteViews.setViewLayoutHeight(R.id.predefined_icon, f2, 1);
            }
            sizeInDp = maxAvatarSize;
            remoteViews.setViewVisibility(R.id.predefined_icon, 0);
            remoteViews.setImageViewResource(R.id.predefined_icon, R.drawable.ic_qs_dnd_on);
        }
        RemoteViewsAndSizes remoteViewsAndSizes = new RemoteViewsAndSizes();
        remoteViewsAndSizes.mRemoteViews = remoteViews;
        remoteViewsAndSizes.mAvatarSize = sizeInDp;
        VarHandle.storeStoreFence();
        return remoteViewsAndSizes;
    }

    public final RemoteViews createStatusRemoteViews(ConversationStatus conversationStatus) {
        int i;
        int i2 = this.mLayoutSize;
        RemoteViews remoteViews = new RemoteViews(this.mContext.getPackageName(), i2 != 1 ? i2 != 2 ? this.mHeight >= getSizeInDp(R.dimen.required_height_for_medium) ? R.layout.people_tile_small : R.layout.people_tile_small_horizontal : R.layout.people_tile_large_with_status_content : R.layout.people_tile_medium_with_content);
        setViewForContentLayout(remoteViews);
        CharSequence description = conversationStatus.getDescription();
        CharSequence string = "";
        if (TextUtils.isEmpty(description)) {
            switch (conversationStatus.getActivity()) {
                case 1:
                    description = this.mContext.getString(R.string.birthday_status);
                    break;
                case 2:
                    description = this.mContext.getString(R.string.anniversary_status);
                    break;
                case 3:
                    description = this.mContext.getString(R.string.new_story_status);
                    break;
                case 4:
                    description = this.mContext.getString(R.string.audio_status);
                    break;
                case 5:
                    description = this.mContext.getString(R.string.video_status);
                    break;
                case 6:
                    description = this.mContext.getString(R.string.game_status);
                    break;
                case 7:
                    description = this.mContext.getString(R.string.location_status);
                    break;
                case 8:
                    description = this.mContext.getString(R.string.upcoming_birthday_status);
                    break;
                default:
                    description = "";
                    break;
            }
        }
        setPredefinedIconVisible(remoteViews);
        int i3 = R.id.text_content;
        remoteViews.setTextViewText(R.id.text_content, description);
        if (conversationStatus.getActivity() == 1 || conversationStatus.getActivity() == 8) {
            Pattern pattern = EmojiHelper.EMOJI_PATTERN;
            setEmojiBackground(remoteViews, "🎂");
        }
        Icon icon = conversationStatus.getIcon();
        if (icon != null) {
            remoteViews.setViewVisibility(R.id.scrim_layout, 0);
            remoteViews.setImageViewIcon(R.id.status_icon, icon);
            if (i2 == 2) {
                remoteViews.setInt(R.id.content, "setGravity", 80);
                remoteViews.setViewVisibility(R.id.name, 8);
                remoteViews.setColorAttr(R.id.text_content, "setTextColor", android.R.attr.textColorPrimary);
            } else if (i2 == 1) {
                remoteViews.setViewVisibility(R.id.text_content, 8);
                remoteViews.setTextViewText(R.id.name, description);
            }
        } else {
            remoteViews.setColorAttr(R.id.text_content, "setTextColor", android.R.attr.textColorSecondary);
            setMaxLines(remoteViews, false);
        }
        setAvailabilityDotPadding(remoteViews, R.dimen.availability_dot_status_padding);
        switch (conversationStatus.getActivity()) {
            case 1:
                i = R.drawable.ic_cake;
                break;
            case 2:
                i = R.drawable.ic_celebration;
                break;
            case 3:
                i = R.drawable.ic_pages;
                break;
            case 4:
                i = R.drawable.ic_music_note;
                break;
            case 5:
                i = R.drawable.ic_video;
                break;
            case 6:
                i = R.drawable.ic_play_games;
                break;
            case 7:
                i = R.drawable.ic_location;
                break;
            case 8:
                i = R.drawable.ic_gift;
                break;
            default:
                i = R.drawable.ic_person;
                break;
        }
        remoteViews.setImageViewResource(R.id.predefined_icon, i);
        CharSequence userName = this.mTile.getUserName();
        if (TextUtils.isEmpty(conversationStatus.getDescription())) {
            switch (conversationStatus.getActivity()) {
                case 1:
                    string = this.mContext.getString(R.string.birthday_status_content_description, userName);
                    break;
                case 2:
                    string = this.mContext.getString(R.string.anniversary_status_content_description, userName);
                    break;
                case 3:
                    string = this.mContext.getString(R.string.new_story_status_content_description, userName);
                    break;
                case 4:
                    string = this.mContext.getString(R.string.audio_status);
                    break;
                case 5:
                    string = this.mContext.getString(R.string.video_status);
                    break;
                case 6:
                    string = this.mContext.getString(R.string.game_status);
                    break;
                case 7:
                    string = this.mContext.getString(R.string.location_status_content_description, userName);
                    break;
                case 8:
                    string = this.mContext.getString(R.string.upcoming_birthday_status_content_description, userName);
                    break;
            }
        } else {
            string = conversationStatus.getDescription();
        }
        String string2 = this.mContext.getString(R.string.new_status_content_description, this.mTile.getUserName(), string);
        if (i2 == 0) {
            remoteViews.setContentDescription(R.id.predefined_icon, string2);
            return remoteViews;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                return remoteViews;
            }
            remoteViews.setContentDescription(R.id.text_content, string2);
            return remoteViews;
        }
        if (icon != null) {
            i3 = R.id.name;
        }
        remoteViews.setContentDescription(i3, string2);
        return remoteViews;
    }

    public CharSequence getDoubleEmoji(CharSequence charSequence) {
        Matcher matcher = EmojiHelper.EMOJI_PATTERN.matcher(charSequence);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        while (matcher.find()) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            arrayList.add(new Pair(Integer.valueOf(iStart), Integer.valueOf(iEnd)));
            arrayList2.add(charSequence.subSequence(iStart, iEnd));
        }
        if (arrayList.size() < 2) {
            return null;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            int i2 = i - 1;
            if (Objects.equals(((Pair) arrayList.get(i)).first, ((Pair) arrayList.get(i2)).second) && Objects.equals(arrayList2.get(i), arrayList2.get(i2))) {
                return (CharSequence) arrayList2.get(i);
            }
        }
        return null;
    }

    public CharSequence getDoublePunctuation(CharSequence charSequence) {
        if (!ANY_DOUBLE_MARK_PATTERN.matcher(charSequence).find()) {
            return null;
        }
        if (MIXED_MARK_PATTERN.matcher(charSequence).find()) {
            return "!?";
        }
        Matcher matcher = DOUBLE_QUESTION_PATTERN.matcher(charSequence);
        if (!matcher.find()) {
            return "!";
        }
        Matcher matcher2 = DOUBLE_EXCLAMATION_PATTERN.matcher(charSequence);
        return (matcher2.find() && matcher.start() >= matcher2.start()) ? "!" : "?";
    }

    public final int getLineHeightFromResource(int i) {
        try {
            TextView textView = new TextView(this.mContext);
            textView.setTextSize(0, this.mContext.getResources().getDimension(i));
            textView.setTextAppearance(android.R.style.TextAppearance.DeviceDefault);
            return (int) (textView.getLineHeight() / this.mDensity);
        } catch (Exception e) {
            Log.e("PeopleTileView", "Could not create text view: " + e);
            return this.getSizeInDp(R.dimen.content_text_size_for_medium);
        }
    }

    public final int getMaxAvatarSize(RemoteViews remoteViews) {
        int i = this.mWidth;
        int i2 = this.mHeight;
        int layoutId = remoteViews.getLayoutId();
        int sizeInDp = getSizeInDp(R.dimen.avatar_size_for_medium);
        if (layoutId == R.layout.people_tile_medium_empty) {
            return getSizeInDp(R.dimen.max_people_avatar_size_for_large_content);
        }
        if (layoutId == R.layout.people_tile_medium_with_content) {
            return getSizeInDp(R.dimen.avatar_size_for_medium);
        }
        if (layoutId == R.layout.people_tile_small) {
            sizeInDp = Math.min(i2 - (Math.max(18, getLineHeightFromResource(R.dimen.name_text_size_for_small)) + 18), i - 8);
        }
        if (layoutId == R.layout.people_tile_small_horizontal) {
            sizeInDp = Math.min(i2 - 10, i - 16);
        }
        if (layoutId == R.layout.people_tile_large_with_notification_content) {
            return Math.min(i2 - ((getLineHeightFromResource(R.dimen.content_text_size_for_large) * 3) + 62), getSizeInDp(R.dimen.max_people_avatar_size_for_large_content));
        }
        if (layoutId == R.layout.people_tile_large_with_status_content) {
            return Math.min(i2 - ((getLineHeightFromResource(R.dimen.content_text_size_for_large) * 3) + 76), getSizeInDp(R.dimen.max_people_avatar_size_for_large_content));
        }
        if (layoutId == R.layout.people_tile_large_empty) {
            sizeInDp = Math.min(i2 - ((getLineHeightFromResource(R.dimen.content_text_size_for_large) + (getLineHeightFromResource(R.dimen.name_text_size_for_large) + 28)) + 42), i - 28);
        }
        if (isDndBlockingTileData(this.mTile) && this.mLayoutSize != 0) {
            sizeInDp = createDndRemoteViews().mAvatarSize;
        }
        return Math.min(sizeInDp, getSizeInDp(R.dimen.max_people_avatar_size));
    }

    public final int getSizeInDp(int i) {
        Context context = this.mContext;
        return (int) (context.getResources().getDimension(i) / this.mDensity);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(3:153|(1:158)(1:157)|159)(2:9|(1:11)(10:13|(7:15|(1:(2:18|(1:20)(1:21))(1:22))(1:23)|24|(1:26)(1:27)|28|(1:30)|31)(2:33|(10:35|(1:(3:38|(1:40)(1:41)|42)(1:43))(1:44)|45|(3:47|209|48)(9:52|(1:54)(1:55)|56|(1:58)(1:59)|60|(1:62)(1:63)|64|(1:66)|67)|68|(6:(4:71|(1:73)(1:74)|(1:76)(1:77)|78)|79|(1:81)(3:83|(1:85)|86)|82|87|(1:89))|90|(1:92)(1:94)|93|95)(5:96|(1:98)(1:99)|100|(1:102)(2:103|(1:105)(1:106))|(1:108)(2:109|(1:111)(11:112|(1:(2:115|(1:117)(1:118))(1:119))(1:120)|121|(1:123)|124|(1:126)|127|(1:129)(4:131|(0)(2:134|(1:136)(2:137|(1:139)(2:140|(1:142)(2:143|(1:145)(1:146)))))|147|(1:149)(2:150|(1:152)))|130|147|(0)(0)))))|32|160|211|161|(11:164|(1:171)(1:168)|172|(1:174)(1:175)|(1:177)(1:178)|(1:180)(1:181)|182|(4:184|(1:186)|189|(1:191)(1:192))(1:187)|188|189|(0)(0))(1:163)|195|(4:212|200|(1:202)|205)|208))|12|160|211|161|(0)(0)|195|(5:197|212|200|(0)|205)|208) */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x04aa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0543, code lost:
    
        android.util.Log.e("PeopleTileView", "Failed to set common fields: " + r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x046e A[Catch: Exception -> 0x04aa, TryCatch #1 {Exception -> 0x04aa, blocks: (B:161:0x0468, B:164:0x046e, B:166:0x0477, B:168:0x048c, B:172:0x04bd, B:182:0x04d4, B:184:0x04e4, B:189:0x04fc, B:191:0x0527, B:192:0x053e, B:171:0x04ad), top: B:211:0x0468 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0527 A[Catch: Exception -> 0x04aa, TryCatch #1 {Exception -> 0x04aa, blocks: (B:161:0x0468, B:164:0x046e, B:166:0x0477, B:168:0x048c, B:172:0x04bd, B:182:0x04d4, B:184:0x04e4, B:189:0x04fc, B:191:0x0527, B:192:0x053e, B:171:0x04ad), top: B:211:0x0468 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x053e A[Catch: Exception -> 0x04aa, TRY_LEAVE, TryCatch #1 {Exception -> 0x04aa, blocks: (B:161:0x0468, B:164:0x046e, B:166:0x0477, B:168:0x048c, B:172:0x04bd, B:182:0x04d4, B:184:0x04e4, B:189:0x04fc, B:191:0x0527, B:192:0x053e, B:171:0x04ad), top: B:211:0x0468 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x058e A[Catch: Exception -> 0x0598, TryCatch #2 {Exception -> 0x0598, blocks: (B:200:0x0561, B:202:0x058e, B:205:0x059a), top: B:212:0x0561 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.widget.RemoteViews getViews() {
        /*
            Method dump skipped, instruction units count: 1468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.people.PeopleTileViewHelper.getViews():android.widget.RemoteViews");
    }

    public final void setAvailabilityDotPadding(RemoteViews remoteViews, int i) {
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(i);
        int dimensionPixelSize2 = this.mContext.getResources().getDimensionPixelSize(R.dimen.medium_content_padding_above_name);
        boolean z = this.mIsLeftToRight;
        remoteViews.setViewPadding(R.id.medium_content, z ? dimensionPixelSize : 0, 0, z ? 0 : dimensionPixelSize, dimensionPixelSize2);
    }

    public final void setMaxLines(RemoteViews remoteViews, boolean z) {
        int lineHeightFromResource;
        int i;
        int sizeInDp;
        int i2 = this.mLayoutSize;
        if (i2 == 2) {
            lineHeightFromResource = getLineHeightFromResource(R.dimen.name_text_size_for_large_content);
            i = R.dimen.content_text_size_for_large;
        } else {
            lineHeightFromResource = getLineHeightFromResource(R.dimen.name_text_size_for_medium_content);
            i = R.dimen.content_text_size_for_medium;
        }
        boolean z2 = remoteViews.getLayoutId() == R.layout.people_tile_large_with_status_content;
        int i3 = this.mHeight;
        if (i2 == 1) {
            sizeInDp = i3 - ((this.mMediumVerticalPadding * 2) + (lineHeightFromResource + 12));
        } else if (i2 != 2) {
            sizeInDp = -1;
        } else {
            sizeInDp = i3 - ((getSizeInDp(R.dimen.max_people_avatar_size_for_large_content) + lineHeightFromResource) + (z2 ? 76 : 62));
        }
        int iMax = Math.max(2, Math.floorDiv(sizeInDp, getLineHeightFromResource(i)));
        if (z) {
            iMax--;
        }
        remoteViews.setInt(R.id.text_content, "setMaxLines", iMax);
    }

    public final void setPredefinedIconVisible(RemoteViews remoteViews) {
        remoteViews.setViewVisibility(R.id.predefined_icon, 0);
        if (this.mLayoutSize == 1) {
            int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.before_predefined_icon_padding);
            boolean z = this.mIsLeftToRight;
            remoteViews.setViewPadding(R.id.name, z ? 0 : dimensionPixelSize, 0, z ? dimensionPixelSize : 0, 0);
        }
    }

    public final RemoteViews setViewForContentLayout(RemoteViews remoteViews) {
        float f = this.mDensity;
        CharSequence doubleEmoji = getDoubleEmoji("");
        if (TextUtils.isEmpty(doubleEmoji)) {
            CharSequence doublePunctuation = getDoublePunctuation("");
            setEmojiBackground(remoteViews, null);
            setPunctuationBackground(remoteViews, doublePunctuation);
        } else {
            setEmojiBackground(remoteViews, doubleEmoji);
            setPunctuationBackground(remoteViews, null);
        }
        remoteViews.setContentDescription(R.id.predefined_icon, null);
        remoteViews.setContentDescription(R.id.text_content, null);
        remoteViews.setContentDescription(R.id.name, null);
        remoteViews.setContentDescription(R.id.image, null);
        remoteViews.setAccessibilityTraversalAfter(R.id.text_content, R.id.name);
        int i = this.mLayoutSize;
        if (i == 0) {
            remoteViews.setViewVisibility(R.id.predefined_icon, 0);
            remoteViews.setViewVisibility(R.id.name, 8);
        } else {
            remoteViews.setViewVisibility(R.id.predefined_icon, 8);
            remoteViews.setViewVisibility(R.id.name, 0);
            remoteViews.setViewVisibility(R.id.text_content, 0);
            remoteViews.setViewVisibility(R.id.subtext, 8);
            remoteViews.setViewVisibility(R.id.image, 8);
            remoteViews.setViewVisibility(R.id.scrim_layout, 8);
        }
        if (i == 1) {
            int iFloor = (int) Math.floor(16.0f * f);
            int iFloor2 = (int) Math.floor(this.mMediumVerticalPadding * f);
            remoteViews.setViewPadding(R.id.content, iFloor, iFloor2, iFloor, iFloor2);
            remoteViews.setViewPadding(R.id.name, 0, 0, 0, 0);
            if (this.mHeight > ((int) (this.mContext.getResources().getDimension(R.dimen.medium_height_for_max_name_text_size) / f))) {
                remoteViews.setTextViewTextSize(R.id.name, 0, (int) this.mContext.getResources().getDimension(R.dimen.max_name_text_size_for_medium));
            }
        }
        if (i == 2) {
            remoteViews.setViewPadding(R.id.name, 0, 0, 0, this.mContext.getResources().getDimensionPixelSize(R.dimen.below_name_text_padding));
            remoteViews.setInt(R.id.content, "setGravity", 48);
        }
        remoteViews.setViewLayoutHeightDimen(R.id.predefined_icon, R.dimen.regular_predefined_icon);
        remoteViews.setViewLayoutWidthDimen(R.id.predefined_icon, R.dimen.regular_predefined_icon);
        remoteViews.setViewVisibility(R.id.messages_count, 8);
        if (this.mTile.getUserName() != null) {
            remoteViews.setTextViewText(R.id.name, this.mTile.getUserName());
        }
        return remoteViews;
    }
}
