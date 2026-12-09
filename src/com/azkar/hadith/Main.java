package com.azkar.hadith;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

public class Main extends Activity {

    // بيانات الأذكار
    private static final String[][] AZKAR_DATA = {
            {"أذكار الصباح", "اللهم أصبحنا وأصبح الملك لك، والحمد لك، لا إله إلا أنت وحدك لا شريك لك، لك الملك ولك الحمد وأنت على كل شيء قدير."},
            {"أذكار الصباح", "اللهم بك أصبحنا وبك أمسينا وبك نحيا وبك نموت وإليك المصير."},
            {"أذكار الصباح", "أصبحنا على فطرة الإسلام وعلى كلمة الإخلاص وعلى دين نبينا محمد وعلى ملة أبينا إبراهيم حنيفًا مسلمًا وما كان من المشركين."},
            {"أذكار المساء", "اللهم أمسينا وأمسى الملك لك، والحمد لك، لا إله إلا أنت وحدك لا شريك لك، لك الملك ولك الحمد وأنت على كل شيء قدير."},
            {"أذكار المساء", "اللهم بك أمسينا وبك أصبحنا وبك نحيا وبك نموت وإليك المصير."},
            {"أذكار المساء", "أمسينا على فطرة الإسلام وعلى كلمة الإخلاص وعلى دين نبينا محمد وعلى ملة أبينا إبراهيم حنيفًا مسلمًا وما كان من المشركين."},
            {"أذكار النوم", "باسمك اللهم أموت وأحيا."},
            {"أذكار النوم", "اللهم قني عذابك يوم تبعث عبادك."},
            {"أذكار النوم", "اللهم باسمك أموت وأحيا."},
            {"أذكار الصلاة", "سبحانك اللهم وبحمدك وتبارك اسمك وتعالى جدك ولا إله غيرك."},
            {"أذكار الصلاة", "اللهم اغفر لي ما قدمت وما أخرت وما أسررت وما أعلنت وما أنت أعلم به مني أنت المقدم وأنت المؤخر ولا إله إلا أنت."},
            {"أذكار الصلاة", "اللهم رب هذه الدعوة التامة والصلاة القائمة، آت محمدًا الوسيلة والفضيلة، وابعثه مقامًا محمودًا الذي وعدته."},
            {"أذكار اليوم", "لا إله إلا الله وحده لا شريك له، له الملك وله الحمد وهو على كل شيء قدير."},
            {"أذكار اليوم", "سبحان الله والحمد لله ولا إله إلا الله والله أكبر ولا حول ولا قوة إلا بالله."},
            {"أذكار اليوم", "اللهم إني أسألك العافية في الدنيا والآخرة."},
    };

    // بيانات الأحاديث النبوية
    private static final String[][] HADITH_DATA = {
            {"الأحاديث النبوية", "عن أبي هريرة رضي الله عنه قال: قال رسول الله صلى الله عليه وسلم: «من قال حين يصبح وحين يمسي: بسم الله الذي لا يضر مع اسمه شيء في الأرض ولا في السماء وهو السميع العليم ثلاث مرات، لم يصبه بلاء»."},
            {"الأحاديث النبوية", "عن عبد الله بن مسعود رضي الله عنه قال: قال رسول الله صلى الله عليه وسلم: «لا حسد إلا في اثنتين: رجل آتاه الله القرآن فهو يقوم به آناء الليل وأطراف النهار، ورجل آتاه الله مالًا فهو يهلكه في الحق»."},
            {"الأحاديث النبوية", "عن أبي هريرة رضي الله عنه عن النبي صلى الله عليه وسلم قال: «من صلى علىّ صلاة واحدة صلى الله عليه بها عشرًا»."},
            {"الأحاديث النبوية", "عن أبي هريرة رضي الله عنه قال: قال رسول الله صلى الله عليه وسلم: «من قال سبحان الله وبحمده في يوم مائة مرة، حطت خطاياه وإن كانت مثل زبد البحر»."},
            {"الأحاديث النبوية", "عن أبي هريرة رضي الله عنه قال: قال رسول الله صلى الله عليه وسلم: «المؤمن القوي خير وأحب إلى الله من المؤمن الضعيف، وفي كل خير، احرص على ما ينفعك واستعن بالله ولا تعجز»."},
            {"الأحاديث النبوية", "عن أنس بن مالك رضي الله عنه عن النبي صلى الله عليه وسلم قال: «لا يؤمن أحدكم حتى يحب لأخيه ما يحب لنفسه»."},
            {"الأحاديث النبوية", "عن أبي هريرة رضي الله عنه قال: قال رسول الله صلى الله عليه وسلم: «من غش فليس منا»."},
            {"الأحاديث النبوية", "عن عبد الله بن عمر رضي الله عنهما عن النبي صلى الله عليه وسلم قال: «المسلم أخو المسلم لا يظلمه ولا يسلمه»."},
    };

    private ListView listView;
    private TextView contentView;
    private boolean showingContent = false;
    private int currentIndex = -1;
    private String[][] currentData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.list_view);
        contentView = findViewById(R.id.content_view);

        // دمج جميع العناوين في قائمة واحدة
        String[] titles = new String[AZKAR_DATA.length + HADITH_DATA.length];
        for (int i = 0; i < AZKAR_DATA.length; i++) {
            titles[i] = AZKAR_DATA[i][0];
        }
        for (int i = 0; i < HADITH_DATA.length; i++) {
            titles[AZKAR_DATA.length + i] = HADITH_DATA[i][0];
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>
                (this, android.R.layout.simple_list_item_1, titles);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (position < AZKAR_DATA.length) {
                    currentData = AZKAR_DATA;
                    currentIndex = position;
                } else {
                    currentData = HADITH_DATA;
                    currentIndex = position - AZKAR_DATA.length;
                }
                showContent(currentIndex);
            }
        });
    }

    private void showContent(int index) {
        if (currentData == null || index < 0 || index >= currentData.length) return;

        String title = currentData[index][0];
        String content = currentData[index][1];

        contentView.setText(title + "\n\n" + content);
        contentView.setVisibility(View.VISIBLE);
        listView.setVisibility(View.GONE);

        showingContent = true;
    }

    @Override
    public void onBackPressed() {
        if (showingContent) {
            contentView.setVisibility(View.GONE);
            listView.setVisibility(View.VISIBLE);
            showingContent = false;
        } else {
            super.onBackPressed();
        }
    }
}