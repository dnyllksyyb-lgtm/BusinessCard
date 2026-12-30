package com.example.businesscard;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

public class PreviewActivity extends Activity {

    public static final String EXTRA_NAME = "extra_name";
    public static final String EXTRA_ROLE = "extra_role";
    public static final String EXTRA_STYLE = "extra_style";
    public static final String EXTRA_AVATAR = "extra_avatar";
    public static final String EXTRA_DARK = "extra_dark";

    public static final int STYLE_CLASSIC = 0;
    public static final int STYLE_MODERN = 1;
    public static final int STYLE_COLORFUL = 2;

    private static final int[] AVATARS = {
            R.drawable.ic_avatar_1,
            R.drawable.ic_avatar_2,
            R.drawable.ic_avatar_3,
            R.drawable.ic_avatar_4
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_preview);

        View previewRoot = findViewById(R.id.previewRoot);
        LinearLayout cardView = findViewById(R.id.cardView);
        ImageView cardAvatar = findViewById(R.id.cardAvatar);
        TextView cardName = findViewById(R.id.cardName);
        TextView cardRole = findViewById(R.id.cardRole);
        TextView statusLabel = findViewById(R.id.statusLabel);
        TextView activeBadge = findViewById(R.id.activeBadge);
        TextView editLabel = findViewById(R.id.editLabel);
        ImageButton backButton = findViewById(R.id.backButton);

        String name = getIntent().getStringExtra(EXTRA_NAME);
        String role = getIntent().getStringExtra(EXTRA_ROLE);
        int style = getIntent().getIntExtra(EXTRA_STYLE, STYLE_MODERN);
        int avatar = getIntent().getIntExtra(EXTRA_AVATAR, 0);
        boolean dark = getIntent().getBooleanExtra(EXTRA_DARK, false);

        if (name == null || name.isEmpty()) {
            name = getString(R.string.full_name);
        }
        if (role == null || role.isEmpty()) {
            role = getString(R.string.default_role);
        }
        if (avatar < 0 || avatar >= AVATARS.length) {
            avatar = 0;
        }

        cardAvatar.setImageResource(AVATARS[avatar]);
        cardName.setText(name);
        cardRole.setText(role);

        applyStyle(style, cardView, cardName, cardRole, statusLabel, activeBadge);

        previewRoot.setBackgroundColor(getColor(dark ? R.color.screen_dark : R.color.screen_light));
        editLabel.setTextColor(dark ? Color.WHITE : getColor(R.color.text_primary));

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        editLabel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void applyStyle(int style, LinearLayout cardView, TextView cardName, TextView cardRole,
                            TextView statusLabel, TextView activeBadge) {
        switch (style) {
            case STYLE_CLASSIC:
                cardView.setBackgroundResource(R.drawable.bg_card_classic);
                cardName.setTextColor(Color.parseColor("#FF1B1B1B"));
                cardName.setTypeface(Typeface.create("serif", Typeface.BOLD));
                cardName.setTextSize(28);
                cardRole.setTextColor(Color.parseColor("#FF5F6368"));
                cardRole.setTypeface(Typeface.create("serif", Typeface.NORMAL));
                statusLabel.setTextColor(Color.parseColor("#FF7A8794"));
                activeBadge.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FF2E7D32")));
                activeBadge.setTextColor(Color.WHITE);
                break;

            case STYLE_COLORFUL:
                cardView.setBackgroundResource(R.drawable.bg_card_colorful);
                cardName.setTextColor(Color.WHITE);
                cardName.setTypeface(Typeface.create("sans-serif-black", Typeface.NORMAL));
                cardName.setTextSize(31);
                cardRole.setTextColor(Color.parseColor("#FFFFF1E8"));
                cardRole.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
                statusLabel.setTextColor(Color.parseColor("#FFFFF1E8"));
                activeBadge.setBackgroundTintList(ColorStateList.valueOf(Color.WHITE));
                activeBadge.setTextColor(Color.parseColor("#FF7B4BFF"));
                break;

            case STYLE_MODERN:
            default:
                cardView.setBackgroundResource(R.drawable.bg_card_modern);
                cardName.setTextColor(Color.WHITE);
                cardName.setTypeface(Typeface.create("sans-serif-condensed", Typeface.BOLD_ITALIC));
                cardName.setTextSize(30);
                cardRole.setTextColor(Color.parseColor("#FFB9C4CF"));
                cardRole.setTypeface(Typeface.create("sans-serif", Typeface.NORMAL));
                statusLabel.setTextColor(Color.parseColor("#FF8A97A4"));
                activeBadge.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.badge_green)));
                activeBadge.setTextColor(Color.WHITE);
                break;
        }
    }
}
