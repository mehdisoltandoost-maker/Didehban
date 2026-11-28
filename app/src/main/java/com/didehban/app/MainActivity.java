package com.didehban.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.GridLayout;

public class MainActivity extends Activity {

    private LinearLayout root;

    // رنگ‌بندی جدید دیدبان
    private final int BG = Color.rgb(244, 241, 249);
    private final int NAVY = Color.rgb(35, 39, 68);
    private final int WHITE = Color.WHITE;
    private final int DARK = Color.rgb(48, 51, 72);
    private final int MUTED = Color.rgb(120, 125, 148);
    private final int PURPLE = Color.rgb(125, 88, 190);

    private final int[] tileColors = {
        Color.rgb(248, 235, 211),
        Color.rgb(218, 239, 238),
        Color.rgb(234, 225, 248),
        Color.rgb(249, 226, 222),
        Color.rgb(220, 231, 249),
        Color.rgb(226, 235, 242)
    };

    private final int[] tileTextColors = {
        Color.rgb(145, 103, 39),
        Color.rgb(37, 119, 119),
        Color.rgb(112, 77, 165),
        Color.rgb(171, 83, 76),
        Color.rgb(62, 99, 157),
        Color.rgb(63, 103, 130)
    };

    private String[] titles = {
        "طلا و فلزات گران‌بها",
        "ارزهای مهم",
        "ارزهای دیجیتال",
        "نفت و انرژی",
        "شاخص‌های بورس جهانی",
        "بورس ایران"
    };

    private String[] symbols = {
        "🥇", "💱", "₿", "🛢", "🌍", "📈"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    private int dp(float value) {
        return (int) (value *
            getResources().getDisplayMetrics().density + 0.5f);
    }

    private GradientDrawable shape(
        int color,
        int radius,
        int strokeColor
    ) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));

        if (strokeColor != Color.TRANSPARENT) {
            d.setStroke(dp(1), strokeColor);
        }

        return d;
    }

    private TextView text(
        String value,
        int size,
        int color
    ) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setPadding(dp(8), dp(8), dp(8), dp(8));
        return t;
    }

    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        return l;
    }

    private void setup(String title) {

        root = column();
        root.setBackgroundColor(BG);

        TextView header = text(title, 23, WHITE);
        header.setPadding(dp(16), dp(24), dp(16), dp(24));
        header.setBackground(
            shape(NAVY, 22, Color.TRANSPARENT)
        );

        LinearLayout.LayoutParams hp =
            new LinearLayout.LayoutParams(
                -1, -2
            );

        hp.setMargins(dp(14), dp(14), dp(14), dp(5));

        root.addView(header, hp);

        setContentView(root);
    }

    private TextView button(String label, int color) {

        TextView b = text(label, 16, WHITE);

        b.setBackground(
            shape(color, 18, Color.TRANSPARENT)
        );

        b.setPadding(
            dp(16), dp(16), dp(16), dp(16)
        );

        return b;
    }

    private void showHome() {

        setup("دیدبان بازارهای مالی");

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);

        LinearLayout content = column();

        content.setPadding(
            dp(16), dp(12), dp(16), dp(20)
        );

        TextView welcome = text(
            "نبض بازارهای مالی در یک نگاه",
            20,
            NAVY
        );

        welcome.setPadding(
            dp(10), dp(22), dp(10), dp(12)
        );

        content.addView(welcome);

        TextView subtitle = text(
            "بازار موردنظر خود را انتخاب کنید",
            14,
            MUTED
        );

        subtitle.setPadding(
            dp(8), dp(4), dp(8), dp(16)
        );

        content.addView(subtitle);

        GridLayout grid = new GridLayout(this);

        grid.setColumnCount(2);
        grid.setLayoutDirection(
            View.LAYOUT_DIRECTION_RTL
        );

        for (int i = 0; i < titles.length; i++) {

            final int index = i;

            LinearLayout item = column();

            item.setGravity(Gravity.CENTER);
            item.setPadding(
                dp(8), dp(18), dp(8), dp(18)
            );

            item.setBackground(
                shape(
                    tileColors[i],
                    22,
                    Color.rgb(232, 228, 239)
                )
            );

            TextView icon = text(
                symbols[i],
                36,
                tileTextColors[i]
            );

            TextView name = text(
                titles[i],
                15,
                DARK
            );

            name.setPadding(
                dp(5), dp(8), dp(5), dp(8)
            );

            TextView status = text(
                "مشاهده جزئیات",
                11,
                tileTextColors[i]
            );

            item.addView(icon);
            item.addView(name);
            item.addView(status);

            GridLayout.LayoutParams params =
                new GridLayout.LayoutParams();

            params.width = 0;
            params.height = dp(190);

            params.columnSpec =
                GridLayout.spec(
                    GridLayout.UNDEFINED,
                    1f
                );

            params.setMargins(
                dp(6), dp(6), dp(6), dp(6)
            );

            grid.addView(item, params);

            item.setOnClickListener(
                v -> showDetails(index)
            );
        }

        content.addView(grid);

        TextView footer = text(
            "دیدبان | مدیریت هوشمند اطلاعات بازار",
            12,
            MUTED
        );

        footer.setPadding(
            dp(8), dp(25), dp(8), dp(20)
        );

        content.addView(footer);

        scroll.addView(content);

        root.addView(
            scroll,
            new LinearLayout.LayoutParams(
                -1, 0, 1
            )
        );
    }

    private void showDetails(int index) {

        setup(titles[index]);

        ScrollView scroll = new ScrollView(this);

        LinearLayout content = column();

        content.setPadding(
            dp(16), dp(18), dp(16), dp(18)
        );

        TextView icon = text(
            symbols[index],
            48,
            tileTextColors[index]
        );

        content.addView(icon);

        TextView name = text(
            titles[index],
            23,
            NAVY
        );

        name.setPadding(
            dp(8), dp(15), dp(8), dp(15)
        );

        content.addView(name);

        LinearLayout priceCard = column();

        priceCard.setPadding(
            dp(12), dp(20), dp(12), dp(20)
        );

        priceCard.setBackground(
            shape(
                WHITE,
                22,
                Color.rgb(232, 228, 239)
            )
        );

        priceCard.addView(text(
            "قیمت فعلی",
            16,
            MUTED
        ));

        priceCard.addView(text(
            "هنوز اطلاعاتی دریافت نشده",
            19,
            DARK
        ));

        priceCard.addView(text(
            "تغییرات روزانه: --",
            15,
            MUTED
        ));

        content.addView(
            priceCard,
            new LinearLayout.LayoutParams(
                -1, -2
            )
        );

        TextView chartTitle = text(
            "نمودار تغییرات قیمت",
            19,
            NAVY
        );

        chartTitle.setPadding(
            dp(8), dp(25), dp(8), dp(15)
        );

        content.addView(chartTitle);

        LinearLayout chart = column();

        chart.setGravity(Gravity.CENTER);

        chart.setBackground(
            shape(
                WHITE,
                22,
                Color.rgb(232, 228, 239)
            )
        );

        chart.setPadding(
            dp(15), dp(35), dp(15), dp(35)
        );

        chart.addView(text(
            "نمودار پس از اتصال اطلاعات بازار نمایش داده می‌شود",
            14,
            MUTED
        ));

        content.addView(
            chart,
            new LinearLayout.LayoutParams(
                -1, dp(170)
            )
        );

        TextView info = text(
            "اطلاعات تکمیلی",
            19,
            NAVY
        );

        info.setPadding(
            dp(8), dp(22), dp(8), dp(12)
        );

        content.addView(info);

        content.addView(text(
            "منبع اطلاعات: در انتظار اتصال",
            14,
            MUTED
        ));

        content.addView(text(
            "آخرین به‌روزرسانی: --",
            14,
            MUTED
        ));

        TextView back = button(
            "بازگشت به صفحه اصلی",
            PURPLE
        );

        LinearLayout.LayoutParams bp =
            new LinearLayout.LayoutParams(
                -1, -2
            );

        bp.setMargins(
            0, dp(25), 0, dp(10)
        );

        content.addView(back, bp);

        back.setOnClickListener(
            v -> showHome()
        );

        scroll.addView(content);

        root.addView(
            scroll,
            new LinearLayout.LayoutParams(
                -1, 0, 1
            )
        );
    }

    @Override
    public void onBackPressed() {
        showHome();
    }
}
