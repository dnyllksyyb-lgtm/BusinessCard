package com.example.businesscard;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final int[] AVATARS = {
            R.drawable.ic_avatar_1,
            R.drawable.ic_avatar_2,
            R.drawable.ic_avatar_3,
            R.drawable.ic_avatar_4
    };

    private View mainRoot;
    private ImageView avatarImage;
    private EditText nameInput;
    private EditText roleInput;
    private RadioGroup styleGroup;
    private Switch darkSwitch;
    private TextView fullNameLabel;
    private TextView roleLabel;
    private TextView radioLabel;
    private TextView darkLabel;

    private int avatarIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainRoot = findViewById(R.id.mainRoot);
        avatarImage = findViewById(R.id.avatarImage);
        nameInput = findViewById(R.id.nameInput);
        roleInput = findViewById(R.id.roleInput);
        styleGroup = findViewById(R.id.styleGroup);
        darkSwitch = findViewById(R.id.darkSwitch);
        fullNameLabel = findViewById(R.id.fullNameLabel);
        roleLabel = findViewById(R.id.roleLabel);
        radioLabel = findViewById(R.id.radioLabel);
        darkLabel = findViewById(R.id.darkLabel);

        ImageButton prevButton = findViewById(R.id.prevAvatar);
        ImageButton nextButton = findViewById(R.id.nextAvatar);
        avatarImage.setImageResource(AVATARS[avatarIndex]);

        prevButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                avatarIndex = (avatarIndex + AVATARS.length - 1) % AVATARS.length;
                avatarImage.setImageResource(AVATARS[avatarIndex]);
            }
        });

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                avatarIndex = (avatarIndex + 1) % AVATARS.length;
                avatarImage.setImageResource(AVATARS[avatarIndex]);
            }
        });

        darkSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> applyDarkMode(isChecked));

        findViewById(R.id.createButton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openPreview();
            }
        });
    }

    private void applyDarkMode(boolean dark) {
        mainRoot.setBackgroundColor(getColor(dark ? R.color.screen_dark : R.color.screen_light));

        int fieldBackground = dark ? R.drawable.bg_field_dark : R.drawable.bg_field;
        nameInput.setBackgroundResource(fieldBackground);
        roleInput.setBackgroundResource(fieldBackground);

        int valueColor = dark ? Color.WHITE : getColor(R.color.text_primary);
        int labelColor = dark ? Color.parseColor("#FFB0BCC8") : getColor(R.color.text_secondary);

        nameInput.setTextColor(valueColor);
        nameInput.setHintTextColor(labelColor);
        roleInput.setTextColor(valueColor);
        roleInput.setHintTextColor(labelColor);

        fullNameLabel.setTextColor(labelColor);
        roleLabel.setTextColor(labelColor);
        radioLabel.setTextColor(labelColor);
        darkLabel.setTextColor(valueColor);

        for (int i = 0; i < styleGroup.getChildCount(); i++) {
            ((RadioButton) styleGroup.getChildAt(i)).setTextColor(valueColor);
        }
    }

    private void openPreview() {
        String name = nameInput.getText().toString().trim();
        String role = roleInput.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, R.string.enter_name, Toast.LENGTH_SHORT).show();
            nameInput.requestFocus();
            return;
        }
        if (role.isEmpty()) {
            role = getString(R.string.default_role);
        }

        int style = PreviewActivity.STYLE_MODERN;
        int checked = styleGroup.getCheckedRadioButtonId();
        if (checked == R.id.styleClassic) {
            style = PreviewActivity.STYLE_CLASSIC;
        } else if (checked == R.id.styleColorful) {
            style = PreviewActivity.STYLE_COLORFUL;
        }

        Intent intent = new Intent(this, PreviewActivity.class);
        intent.putExtra(PreviewActivity.EXTRA_NAME, name);
        intent.putExtra(PreviewActivity.EXTRA_ROLE, role);
        intent.putExtra(PreviewActivity.EXTRA_STYLE, style);
        intent.putExtra(PreviewActivity.EXTRA_AVATAR, avatarIndex);
        intent.putExtra(PreviewActivity.EXTRA_DARK, darkSwitch.isChecked());
        startActivity(intent);
    }
}
