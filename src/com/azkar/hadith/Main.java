package com.azkar.hadith;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main extends Activity
        implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private RecyclerView recyclerView;
    private AzkarAdapter adapter;
    private List<AzkarItem> allItems = new ArrayList<>();
    private List<AzkarItem> filteredItems = new ArrayList<>();
    private SearchView searchView;

    // بيانات الأذكار
    private static final String[][] AZKAR_DATA = {
            {"أذكار الصباح", "اللهم أصبحنا وأصبح الملك لك، والحمد لك، لا إله إلا أنت وحدك لا شريك لك، لك الملك ولك الحمد وأنت على كل شيء قدير.", "صباح"},
            {"أذكار الصباح", "اللهم بك أصبحنا وبك أمسينا وبك نحيا وبك نموت وإليك المصير.", "صباح"},
            {"أذكار الصباح", "أصبحنا على فطرة الإسلام وعلى كلمة الإخلاص وعلى دين نبينا محمد وعلى ملة أبينا إبراهيم حنيفًا مسلمًا وما كان من المشركين.", "صباح"},
            {"أذكار المساء", "اللهم أمسينا وأمسى الملك لك، والحمد لك، لا إله إلا أنت وحدك لا شريك لك، لك الملك ولك الحمد وأنت على كل شيء قدير.", "مساء"},
            {"أذكار المساء", "اللهم بك أمسينا وبك أصبحنا وبك نحيا وبك نموت وإليك المصير.", "مساء"},
            {"أذكار المساء", "أمسينا على فطرة الإسلام وعلى كلمة الإخلاص وعلى دين نبينا محمد وعلى ملة أبينا إبراهيم حنيفًا مسلمًا وما كان من المشركين.", "مساء"},
            {"أذكار النوم", "باسمك اللهم أموت وأحيا.", "نوم"},
            {"أذكار النوم", "اللهم قني عذابك يوم تبعث عبادك.", "نوم"},
            {"أذكار النوم", "اللهم باسمك أموت وأحيا.", "نوم"},
            {"أذكار الصلاة", "سبحانك اللهم وبحمدك وتبارك اسمك وتعالى جدك ولا إله غيرك.", "صلاة"},
            {"أذكار الصلاة", "اللهم اغفر لي ما قدمت وما أخرت وما أسررت وما أعلنت وما أنت أعلم به مني أنت المقدم وأنت المؤخر ولا إله إلا أنت.", "صلاة"},
            {"أذكار الصلاة", "اللهم رب هذه الدعوة التامة والصلاة القائمة، آت محمدًا الوسيلة والفضيلة، وابعثه مقامًا محمودًا الذي وعدته.", "صلاة"},
            {"أذكار اليوم", "لا إله إلا الله وحده لا شريك له، له الملك وله الحمد وهو على كل شيء قدير.", "يوم"},
            {"أذكار اليوم", "سبحان الله والحمد لله ولا إله إلا الله والله أكبر ولا حول ولا قوة إلا بالله.", "يوم"},
            {"أذكار اليوم", "اللهم إني أسألك العافية في الدنيا والآخرة.", "يوم"},
    };

    // بيانات الأحاديث النبوية
    private static final String[][] HADITH_DATA = {
            {"الأحاديث", "عن أبي هريرة رضي الله عنه قال: قال رسول الله صلى الله عليه وسلم: «من قال حين يصبح وحين يمسي: بسم الله الذي لا يضر مع اسمه شيء في الأرض ولا في السماء وهو السميع العليم ثلاث مرات، لم يصبه بلاء».", "صحيح الترمذي"},
            {"الأحاديث", "عن عبد الله بن مسعود رضي الله عنه قال: قال رسول الله صلى الله عليه وسلم: «لا حسد إلا في اثنتين: رجل آتاه الله القرآن فهو يقوم به آناء الليل وأطراف النهار، ورجل آتاه الله مالًا فهو يهلكه في الحق».", "متفق عليه"},
            {"الأحاديث", "عن أبي هريرة رضي الله عنه عن النبي صلى الله عليه وسلم قال: «من صلى علىّ صلاة واحدة صلى الله عليه بها عشرًا».", "مسلم"},
            {"الأحاديث", "عن أبي هريرة رضي الله عنه قال: قال رسول الله صلى الله عليه وسلم: «من قال سبحان الله وبحمده في يوم مائة مرة، حطت خطاياه وإن كانت مثل زبد البحر».", "متفق عليه"},
            {"الأحاديث", "عن أبي هريرة رضي الله عنه قال: قال رسول الله صلى الله عليه وسلم: «المؤمن القوي خير وأحب إلى الله من المؤمن الضعيف، وفي كل خير، احرص على ما ينفعك واستعن بالله ولا تعجز».", "مسلم"},
            {"الأحاديث", "عن أنس بن مالك رضي الله عنه عن النبي صلى الله عليه وسلم قال: «لا يؤمن أحدكم حتى يحب لأخيه ما يحب لنفسه».", "متفق عليه"},
            {"الأحاديث", "عن أبي هريرة رضي الله عنه قال: قال رسول الله صلى الله عليه وسلم: «من غش فليس منا».", "مسلم"},
            {"الأحاديث", "عن عبد الله بن عمر رضي الله عنهما عن النبي صلى الله عليه وسلم قال: «المسلم أخو المسلم لا يظلمه ولا يسلمه».", "متفق عليه"},
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AzkarAdapter(this, filteredItems);
        recyclerView.setAdapter(adapter);

        loadData("جميع الأذكار");

        // إعداد البحث
        searchView = findViewById(R.id.search_view);
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterData(newText);
                return true;
            }
        });
    }

    private void loadData(String category) {
        allItems.clear();
        filteredItems.clear();

        if ("جميع الأذكار".equals(category)) {
            for (String[] item : AZKAR_DATA) {
                allItems.add(new AzkarItem(item[0], item[1], item[2]));
            }
        } else if ("الأحاديث النبوية".equals(category)) {
            for (String[] item : HADITH_DATA) {
                allItems.add(new AzkarItem(item[0], item[1], item[2]));
            }
        } else {
            for (String[] item : AZKAR_DATA) {
                if (item[2].equals(category)) {
                    allItems.add(new AzkarItem(item[0], item[1], item[2]));
                }
            }
        }

        filteredItems.addAll(allItems);
        adapter.setItems(filteredItems);
    }

    private void filterData(String query) {
        filteredItems.clear();
        if (query.isEmpty()) {
            filteredItems.addAll(allItems);
        } else {
            for (AzkarItem item : allItems) {
                if (item.getTitle().contains(query) ||
                        item.getContent().contains(query)) {
                    filteredItems.add(item);
                }
            }
        }
        adapter.setItems(filteredItems);
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.nav_all) {
            loadData("جميع الأذكار");
        } else if (id == R.id.nav_morning) {
            loadData("صباح");
        } else if (id == R.id.nav_evening) {
            loadData("مساء");
        } else if (id == R.id.nav_sleep) {
            loadData("نوم");
        } else if (id == R.id.nav_prayer) {
            loadData("صلاة");
        } else if (id == R.id.nav_daily) {
            loadData("يوم");
        } else if (id == R.id.nav_hadith) {
            loadData("الأحاديث النبوية");
        } else if (id == R.id.nav_about) {
            Toast.makeText(this, "تطبيق أذكار وأحاديث نبوية\nالإصدار 1.0", Toast.LENGTH_SHORT).show();
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    // نموذج البيانات
    public static class AzkarItem {
        private String title;
        private String content;
        private String category;

        public AzkarItem(String title, String content, String category) {
            this.title = title;
            this.content = content;
            this.category = category;
        }

        public String getTitle() { return title; }
        public String getContent() { return content; }
        public String getCategory() { return category; }
    }
}