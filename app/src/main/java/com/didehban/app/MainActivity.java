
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
    private int bg = Color.rgb(17, 20, 35);
    private int card = Color.rgb(31, 36, 57);
    private int purple = Color.rgb(132, 92, 230);
    private int white = Color.WHITE;
    private int muted = Color.rgb(170, 178, 200);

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

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    private TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setPadding(8, 8, 8, 8);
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
        root.setBackgroundColor(bg);

        TextView header = text(title, 23, white);
        header.setPadding(16, 22, 16, 22);
        header.setBackground(shape(card, 20));

        root.addView(header,
            new LinearLayout.LayoutParams(-1, -2));

        setContentView(root);
    }

    private TextView button(String label, int color) {
        TextView b = text(label, 16, white);
        b.setBackground(shape(color, 18));
        b.setPadding(16, 16, 16, 16);
        return b;
    }

    private void showHome() {
        setup("دیدبان بازارهای مالی");

        ScrollView scroll = new ScrollView(this);
        LinearLayout content = column();
        content.setPadding(16, 12, 16, 20);

        TextView welcome = text(
            "نبض بازارهای مالی در یک نگاه",
            19, white
        );
        welcome.setPadding(10, 22, 10, 22);
        content.addView(welcome);

        TextView subtitle = text(
            "بازار موردنظر خود را انتخاب کنید",
            14, muted
        );
        content.addView(subtitle);

        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(2);
        grid.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        for (int i = 0; i < titles.length; i++) {
            final int index = i;

            LinearLayout item = column();
            item.setGravity(Gravity.CENTER);
            item.setPadding(8, 20, 8, 20);
            item.setBackground(shape(card, 20));

            TextView icon = text(symbols[i], 34, white);
            TextView name = text(titles[i], 15, white);

            TextView status = text(
                "مشاهده جزئیات",
                11, muted
            );

            item.addView(icon);
            item.addView(name);
            item.addView(status);

            GridLayout.LayoutParams params =
                new GridLayout.LayoutParams();

            params.width = 0;
            params.height = 190;
            params.columnSpec =
                GridLayout.spec(GridLayout.UNDEFINED, 1f);
            params.setMargins(6, 6, 6, 6);

            grid.addView(item, params);

            item.setOnClickListener(v -> showDetails(index));
        }

        content.addView(grid);

        TextView footer = text(
            "دیده‌بان | مدیریت هوشمند اطلاعات بازار",
            12, muted
        );
        footer.setPadding(8, 25, 8, 20);
        content.addView(footer);

        scroll.addView(content);
        root.addView(scroll,
            new LinearLayout.LayoutParams(-1, 0, 1));
    }

    private void showDetails(int index) {
        setup(titles[index]);

        ScrollView scroll = new ScrollView(this);
        LinearLayout content = column();
        content.setPadding(16, 18, 16, 18);

        TextView icon = text(symbols[index], 48, white);
        content.addView(icon);

        TextView name = text(titles[index], 23, white);
        name.setPadding(8, 15, 8, 15);
        content.addView(name);

        LinearLayout priceCard = column();
        priceCard.setPadding(12, 20, 12, 20);
        priceCard.setBackground(shape(card, 20));

        priceCard.addView(text(
            "قیمت فعلی",
            16, muted
        ));

        priceCard.addView(text(
            "هنوز اطلاعاتی دریافت نشده",
            19, white
        ));

        priceCard.addView(text(
            "تغییرات روزانه: --",
            15, muted
        ));

        content.addView(priceCard,
            new LinearLayout.LayoutParams(-1, -2));

        TextView chartTitle = text(
            "نمودار تغییرات قیمت",
            19, white
        );
        chartTitle.setPadding(8, 25, 8, 15);
        content.addView(chartTitle);

        LinearLayout chart = column();
        chart.setGravity(Gravity.CENTER);
        chart.setBackground(shape(card, 20));
        chart.setPadding(15, 35, 15, 35);

        chart.addView(text(
            "نمودار پس از اتصال اطلاعات بازار نمایش داده می‌شود",
            14, muted
        ));

        content.addView(chart,
            new LinearLayout.LayoutParams(-1, 170));

        TextView info = text(
            "اطلاعات تکمیلی",
            19, white
        );
        info.setPadding(8, 22, 8, 12);
        content.addView(info);

        content.addView(text(
            "منبع اطلاعات: در انتظار اتصال",
            14, muted
        ));

        content.addView(text(
            "آخرین به‌روزرسانی: --",
            14, muted
        ));

        TextView back = button("بازگشت به صفحه اصلی", purple);
        LinearLayout.LayoutParams bp =
            new LinearLayout.LayoutParams(-1, -2);
        bp.setMargins(0, 25, 0, 10);
        content.addView(back, bp);

        back.setOnClickListener(v -> showHome());

        scroll.addView(content);
        root.addView(scroll,
            new LinearLayout.LayoutParams(-1, 0, 1));
    }

    @Override
    public void onBackPressed() {
        showHome();
    }
}
